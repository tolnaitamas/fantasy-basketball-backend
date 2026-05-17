package io.github.tolnaitamas.fantasybasketball.service.impl;

import io.github.tolnaitamas.fantasybasketball.dao.MatchupDAO;
import io.github.tolnaitamas.fantasybasketball.dto.MatchupSummaryDTO;
import io.github.tolnaitamas.fantasybasketball.entity.Matchup;
import io.github.tolnaitamas.fantasybasketball.service.MatchupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for managing fantasy basketball matchups.
 * This class handles the retrieval and data transformation of matchup records,
 * converting raw entities into summary data transfer objects for the client.
 */
@Service
public class MatchupServiceImpl implements MatchupService {

    private final MatchupDAO matchupDAO;

    /**
     * Constructor for instantiating the {@link MatchupServiceImpl}.
     *
     * @param matchupDAO the data access object responsible for matchup database operations
     */
    @Autowired
    public MatchupServiceImpl(MatchupDAO matchupDAO) {
        this.matchupDAO = matchupDAO;
    }

    /**
     * Retrieves a summary of all matchups for a specific league.
     * This method fetches the raw {@link Matchup} entities from the database and maps them
     * to {@link MatchupSummaryDTO} objects, which include key details such as the week number,
     * competing team names, their respective scores, and the winner's ID.
     *
     * @param leagueId the unique identifier of the league
     * @return a list of {@link MatchupSummaryDTO} objects representing the league's schedule and results
     */
    @Override
    public List<MatchupSummaryDTO> findMatchupsSummaryByLeagueId(int leagueId) {
        List<Matchup> matchups = matchupDAO.findMatchupsByLeagueId(leagueId);

        return matchups.stream()
                .map(m -> new MatchupSummaryDTO(
                        m.getId(),
                        m.getWeekNumber(),
                        m.getTeam1().getTeamName(),
                        m.getTeam2().getTeamName(),
                        m.getTeam1Score(),
                        m.getTeam2Score(),
                        m.getWinnerTeamId()
                ))
                .collect(Collectors.toList());
    }
}