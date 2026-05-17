package io.github.tolnaitamas.fantasybasketball.controller;

import io.github.tolnaitamas.fantasybasketball.dto.MatchupSummaryDTO;
import io.github.tolnaitamas.fantasybasketball.service.MatchupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing fantasy basketball matchups.
 * This class provides endpoints for retrieving matchup summaries and schedules for a specific league.
 */
@RestController
@RequestMapping("/api/matchups")
public class MatchupController {

    private final MatchupService matchupService;

    /**
     * Constructor for instantiating the {@link MatchupController}.
     *
     * @param matchupService the service that implements the business logic for matchups
     */
    @Autowired
    public MatchupController(MatchupService matchupService) {
        this.matchupService = matchupService;
    }

    /**
     * Retrieves a summary of all matchups for a specific league.
     * Always returns an HTTP 200 OK status with a list (which may be empty),
     * preventing frontend mapping errors when no matchups are found.
     *
     * @param leagueId the unique identifier of the league to be queried
     * @return a {@link ResponseEntity} containing a list of {@link MatchupSummaryDTO} objects
     */
    @GetMapping("/league/{leagueId}/summary")
    public ResponseEntity<List<MatchupSummaryDTO>> getMatchupsSummary(@PathVariable int leagueId) {
        List<MatchupSummaryDTO> summary = matchupService.findMatchupsSummaryByLeagueId(leagueId);

        return ResponseEntity.ok(summary);
    }
}