package io.github.tolnaitamas.fantasybasketball.service;

import io.github.tolnaitamas.fantasybasketball.dto.MatchupSummaryDTO;
import java.util.List;

/**
 * Service interface for managing fantasy basketball matchups.
 * Provides operations to retrieve and summarize matchup schedules and game results.
 */
public interface MatchupService {

    /**
     * Retrieves a summary of all matchups for a specific league.
     * The returned summary typically includes essential data such as week numbers,
     * competing team names, and current scores, formatted for client-side display.
     *
     * @param leagueId the unique identifier of the league to be queried
     * @return a list of {@link MatchupSummaryDTO} objects representing the league's matchup history and schedule
     */
    List<MatchupSummaryDTO> findMatchupsSummaryByLeagueId(int leagueId);
}