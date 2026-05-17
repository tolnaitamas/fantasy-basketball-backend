package io.github.tolnaitamas.fantasybasketball.controller;

import io.github.tolnaitamas.fantasybasketball.dto.*;
import io.github.tolnaitamas.fantasybasketball.dto.TeamSummaryDTO;
import io.github.tolnaitamas.fantasybasketball.entity.Team;
import io.github.tolnaitamas.fantasybasketball.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing fantasy basketball teams.
 * This class provides endpoints for retrieving team details, updating team names,
 * deleting teams, and resetting team statistics globally.
 */
@RestController
@RequestMapping("/api/teams")
public class TeamController {

    private final TeamService teamService;

    /**
     * Constructor for instantiating the {@link TeamController}.
     *
     * @param teamService the service that implements the business logic for team operations
     */
    @Autowired
    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    /**
     * Retrieves a list of all teams registered in the system.
     *
     * @return a list of all {@link Team} entities
     */
    @GetMapping
    public List<Team> findAllTeams() {
        return teamService.findAllTeams();
    }

    /**
     * Deletes a specific team by its unique identifier.
     *
     * @param id the unique identifier of the team to be deleted
     */
    @DeleteMapping("/{id}")
    public void deleteTeamById(@PathVariable int id) {
        teamService.deleteTeamById(id);
    }

    /**
     * Retrieves a summary of all teams participating in a specific league.
     * This is typically used for leaderboards or standings.
     *
     * @param leagueId the unique identifier of the league
     * @return a {@link ResponseEntity} containing a list of {@link TeamSummaryDTO} objects and an HTTP 200 OK status
     */
    @GetMapping("/league/{leagueId}/all-summary")
    public ResponseEntity<List<TeamSummaryDTO>> findAllTeamsSummary(@PathVariable int leagueId) {
        List<TeamSummaryDTO> summary = teamService.findAllTeamsSummary(leagueId);
        return ResponseEntity.ok(summary);
    }

    /**
     * Updates the name of a specific team within a league.
     *
     * @param leagueId the unique identifier of the league
     * @param teamId the unique identifier of the team whose name is being updated
     * @param dto the data transfer object containing the new team name via {@link TeamUpdateNameDTO}
     * @return an HTTP 200 OK with a success message if the update was successful;
     * an HTTP 404 Not Found if the team or league could not be found;
     * an HTTP 400 Bad Request for any other processing errors
     */
    @PatchMapping("/league/{leagueId}/team/{teamId}/name")
    public ResponseEntity<String> updateTeamName(
            @PathVariable int leagueId,
            @PathVariable int teamId,
            @RequestBody TeamUpdateNameDTO dto) {
        try {
            teamService.updateTeamName(leagueId, teamId, dto);
            return ResponseEntity.ok("Sikeres névfrissítés!");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Resets the statistics and attributes (e.g., wins, losses, fantasy points, budget)
     * for all teams across the entire system.
     * This is generally used for season resets or clearing mock data.
     *
     * @return a {@link ResponseEntity} containing a JSON success message and an HTTP 200 OK status
     */
    @PutMapping("/reset")
    public ResponseEntity<?> resetAllStats() {
        teamService.resetAllTeams();
        return ResponseEntity.ok().body("{\"message\": \"Minden csapat visszaállítva!\"}");
    }
}