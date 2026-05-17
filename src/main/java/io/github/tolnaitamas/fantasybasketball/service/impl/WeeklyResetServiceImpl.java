package io.github.tolnaitamas.fantasybasketball.service.impl;

import io.github.tolnaitamas.fantasybasketball.dao.MatchupDAO;
import io.github.tolnaitamas.fantasybasketball.dao.TeamDAO;
import io.github.tolnaitamas.fantasybasketball.entity.Matchup;
import io.github.tolnaitamas.fantasybasketball.entity.Team;
import io.github.tolnaitamas.fantasybasketball.service.WeeklyResetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Scheduled service responsible for the weekly fantasy basketball rollover process.
 * This component evaluates pending matchups, calculates weekly winners and losers,
 * updates team standings (wins/losses), and rolls over weekly fantasy points into
 * the season-long total before resetting the weekly score to zero.
 */
@Service
public class WeeklyResetServiceImpl implements WeeklyResetService {

    private final TeamDAO teamDAO;
    private final MatchupDAO matchupDAO;

    /**
     * Constructor for instantiating the {@link WeeklyResetServiceImpl}.
     *
     * @param teamDAO    the data access object for team operations
     * @param matchupDAO the data access object for matchup operations
     */
    @Autowired
    public WeeklyResetServiceImpl(TeamDAO teamDAO, MatchupDAO matchupDAO) {
        this.teamDAO = teamDAO;
        this.matchupDAO = matchupDAO;
    }

    /**
     * Executes the weekly rollover and point reset routine.
     * The method performs the following operations in a single transaction:
     * 1. Identifies all pending matchups for the current week.
     * 2. Compares the accumulated weekly fantasy points of the competing teams.
     * 3. Assigns a win/loss to the respective teams and saves the final matchup scores.
     * 4. Adds the current weekly points to the teams' total points.
     * 5. Resets the weekly points back to zero for the upcoming week.
     * * The execution schedule is dynamically loaded from application properties.
     */
    @Scheduled(cron = "${fantasy.weekly.reset.cron}", zone = "Europe/Budapest")
    @Override
    @Transactional
    public void resetWeeklyPoints() {
        System.out.println("Heti pontok összesítése, meccsek lezárása és resetelés elindult...");

        List<Team> allTeams = teamDAO.findAllTeams();

        Map<Integer, Matchup> matchupsToProcess = new HashMap<>();

        for (Team team : allTeams) {
            Matchup matchup = matchupDAO.findNextPendingMatchupForTeam(team.getId());
            if (matchup != null) {
                matchupsToProcess.put(matchup.getId(), matchup);
            }
        }

        for (Matchup matchup : matchupsToProcess.values()) {
            Team team1 = matchup.getTeam1();
            Team team2 = matchup.getTeam2();

            BigDecimal t1Score = (team1 != null && team1.getWeeklyFantasyPoints() != null)
                    ? team1.getWeeklyFantasyPoints() : BigDecimal.ZERO;
            BigDecimal t2Score = (team2 != null && team2.getWeeklyFantasyPoints() != null)
                    ? team2.getWeeklyFantasyPoints() : BigDecimal.ZERO;

            matchup.setTeam1Score(t1Score);
            matchup.setTeam2Score(t2Score);

            if (t1Score.compareTo(t2Score) > 0) {
                matchup.setWinnerTeam(team1);
                team1.setWins(team1.getWins() + 1);
                team2.setLosses(team2.getLosses() + 1);
            } else if (t2Score.compareTo(t1Score) > 0) {
                matchup.setWinnerTeam(team2);
                team2.setWins(team2.getWins() + 1);
                team1.setLosses(team1.getLosses() + 1);
            } else {
                matchup.setWinnerTeam(null);
            }

            matchupDAO.save(matchup);
        }

        for (Team team : allTeams) {
            BigDecimal weeklyPoints = (team.getWeeklyFantasyPoints() != null)
                    ? team.getWeeklyFantasyPoints()
                    : BigDecimal.ZERO;

            BigDecimal totalPoints = (team.getTotalFantasyPoints() != null)
                    ? team.getTotalFantasyPoints()
                    : BigDecimal.ZERO;

            team.setTotalFantasyPoints(totalPoints.add(weeklyPoints));
            team.setWeeklyFantasyPoints(BigDecimal.ZERO);

            teamDAO.updateTeam(team);
        }

        System.out.println("Sikeresen frissítve " + allTeams.size() + " csapat pontszáma és lezárva " + matchupsToProcess.size() + " meccs.");
    }
}