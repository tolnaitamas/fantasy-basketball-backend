package io.github.tolnaitamas.fantasybasketball.service.impl;

import io.github.tolnaitamas.fantasybasketball.dao.DraftPickDAO;
import io.github.tolnaitamas.fantasybasketball.dao.LeagueDAO;
import io.github.tolnaitamas.fantasybasketball.dao.MatchupDAO;
import io.github.tolnaitamas.fantasybasketball.dao.TeamDAO;
import io.github.tolnaitamas.fantasybasketball.entity.DraftPick;
import io.github.tolnaitamas.fantasybasketball.entity.League;
import io.github.tolnaitamas.fantasybasketball.entity.Matchup;
import io.github.tolnaitamas.fantasybasketball.entity.Team;
import io.github.tolnaitamas.fantasybasketball.service.DraftPickService;
import io.github.tolnaitamas.fantasybasketball.service.MatchupGeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Scheduled service for automatically generating season schedules and initializing draft orders.
 * This component runs on a predefined cron schedule to prepare leagues for the upcoming fantasy basketball season.
 */
@Service
public class MatchupGeneratorServiceImpl implements MatchupGeneratorService {

    private final LeagueDAO leagueDAO;
    private final TeamDAO teamDAO;
    private final MatchupDAO matchupDAO;
    private final DraftPickDAO draftPickDAO;
    private final DraftPickService draftPickService;

    private final int totalWeeks;
    private final int draftRounds;

    /**
     * Constructor for instantiating the {@link MatchupGeneratorServiceImpl}.
     *
     * @param leagueDAO        the data access object for league operations
     * @param teamDAO          the data access object for team operations
     * @param matchupDAO       the data access object for matchup operations
     * @param draftPickDAO     the data access object for draft pick operations
     * @param draftPickService the service that implements the business logic of the draft
     * @param totalWeeks       the total number of weeks in a fantasy season, injected from application properties (defaults to 5)
     * @param draftRounds      the total number of draft rounds, injected from application properties (defaults to 10)
     */
    @Autowired
    public MatchupGeneratorServiceImpl(LeagueDAO leagueDAO, TeamDAO teamDAO, MatchupDAO matchupDAO,
                                   DraftPickDAO draftPickDAO, DraftPickService draftPickService,
                                   @Value("${fantasy.league.total-weeks:5}") int totalWeeks,
                                   @Value("${fantasy.draft.total-rounds:10}") int draftRounds) {
        this.leagueDAO = leagueDAO;
        this.teamDAO = teamDAO;
        this.matchupDAO = matchupDAO;
        this.draftPickDAO = draftPickDAO;
        this.draftPickService = draftPickService;
        this.totalWeeks = totalWeeks;
        this.draftRounds = draftRounds;
    }

    /**
     * Periodically checks all active leagues to generate their season matchups and initialize their draft order.
     * The execution schedule is dynamically loaded from application properties.
     * It ensures that matchups and drafts are only generated for leagues with at least two teams,
     * and guarantees that the generation processes are not duplicated for leagues that already have them.
     */
    @Scheduled(cron = "${fantasy.matchup.generator.cron}", zone = "Europe/Budapest")
    @Override
    @Transactional
    public void generateSeasonMatchups() {
        List<League> leagues = leagueDAO.findAllLeagues();

        for (League league : leagues) {
            List<Team> teams = teamDAO.findTeamsByLeagueId(league.getId());

            if (teams.size() < 2) continue;

            Matchup matchup = matchupDAO.findMatchupsByLeagueId(league.getId()).stream().findFirst().orElse(null);
            if (matchup == null) {
                System.out.println(league.getLeagueName() + " meccseinek generálása...");
                generateForLeague(league, teams, totalWeeks);
            } else {
                System.out.println(league.getLeagueName() + " ligának már van sorsolt meccsei, kihagyjuk.");
            }

            DraftPick currentPick = draftPickDAO.findCurrentPickByLeagueId(league.getId());

            if (currentPick == null) {
                System.out.println(league.getLeagueName() + " draft sorrendjének generálása...");
                draftPickService.startDraftForLeague(league.getId(), draftRounds);
            } else {
                System.out.println(league.getLeagueName() + " ligának már van sorsolt draftja, kihagyjuk.");
            }
        }
    }

    /**
     * Generates a round-robin schedule for a given league over a specified number of weeks.
     * If there is an odd number of teams, a "dummy" (null) team is added to the pool to represent a bye week.
     *
     * @param league     the {@link League} for which the schedule is being generated
     * @param teams      the list of {@link Team} entities participating in the league
     * @param totalWeeks the total number of weeks to schedule matchups for
     */
    @Override
    public void generateForLeague(League league, List<Team> teams, int totalWeeks) {
        List<Team> pool = new ArrayList<>(teams);
        Collections.shuffle(pool);

        if (pool.size() % 2 != 0) {
            pool.add(null);
        }

        int numTeamsInPool = pool.size();

        for (int week = 1; week <= totalWeeks; week++) {
            System.out.println("--- " + league.getLeagueName() + " | " + week + ". hét sorsolása ---");

            for (int i = 0; i < numTeamsInPool / 2; i++) {
                Team team1 = pool.get(i);
                Team team2 = pool.get(numTeamsInPool - 1 - i);

                if (team1 != null && team2 != null) {
                    Matchup matchup = new Matchup();
                    matchup.setLeague(league);
                    matchup.setWeekNumber(week);
                    matchup.setTeam1(team1);
                    matchup.setTeam2(team2);

                    matchupDAO.save(matchup);
                    System.out.println("  Meccs: " + team1.getTeamName() + " vs " + team2.getTeamName());
                } else {
                    Team restingTeam = (team1 != null) ? team1 : team2;
                    System.out.println("  PIHENŐ: ezen a héten a(z) [" + restingTeam.getTeamName() + "] nem játszik.");
                }
            }

            rotateList(pool);
        }
    }

    /**
     * Helper method to rotate the elements in the team pool.
     * The first element remains fixed, while the rest shift clockwise to ensure
     * a proper round-robin rotation algorithm.
     *
     * @param pool the list of teams (and potentially a null element for byes) to rotate
     */
    @Override
    public void rotateList(List<Team> pool) {
        if (pool.size() <= 1) return;
        Team lastElement = pool.removeLast();
        pool.add(1, lastElement);
    }
}