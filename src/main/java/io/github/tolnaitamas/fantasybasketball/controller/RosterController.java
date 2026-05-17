package io.github.tolnaitamas.fantasybasketball.controller;

import io.github.tolnaitamas.fantasybasketball.dto.RosterUpdatePositionDTO;
import io.github.tolnaitamas.fantasybasketball.dto.UserFullRosterDTO;
import io.github.tolnaitamas.fantasybasketball.dto.UserTeamRosterDTO;
import io.github.tolnaitamas.fantasybasketball.service.RosterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for managing fantasy basketball team rosters.
 * This class provides endpoints for retrieving starting lineups, fetching full rosters with statistics,
 * and updating the assigned positions of players within a team.
 */
@RestController
@RequestMapping("/api/rosters")
public class RosterController {

    private final RosterService rosterService;

    /**
     * Constructor for instantiating the {@link RosterController}.
     *
     * @param rosterService the service that implements the business logic for roster operations
     */
    @Autowired
    public RosterController(RosterService rosterService) {
        this.rosterService = rosterService;
    }

    /**
     * Retrieves the starting five lineup for the currently authenticated user's team.
     *
     * @return a {@link ResponseEntity} containing the {@link UserTeamRosterDTO} with an HTTP 200 OK status,
     * or an HTTP 404 Not Found status with an error message if the roster cannot be found
     */
    @GetMapping("/my-roster")
    public ResponseEntity<?> getMyRoster() {
        try {
            UserTeamRosterDTO myRoster = rosterService.getMyStartingFive();
            return ResponseEntity.ok(myRoster);
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    /**
     * Retrieves the complete roster along with player statistics for a specific user.
     *
     * @param userId the unique identifier of the user whose full roster is to be retrieved
     * @return a {@link ResponseEntity} containing a {@link UserFullRosterDTO} object and an HTTP 200 OK status
     */
    @GetMapping("/user/{userId}/full-roster")
    public ResponseEntity<UserFullRosterDTO> getFullRoster(@PathVariable int userId) {
        UserFullRosterDTO response = rosterService.getFullRosterWithStatsByUserId(userId);
        return ResponseEntity.ok(response);
    }

    /**
     * Updates the assigned position of a specific player within a team's roster.
     *
     * @param teamId the unique identifier of the team
     * @param playerId the unique identifier of the player whose position is being updated
     * @param dto the data transfer object containing the new position details via {@link RosterUpdatePositionDTO}
     * @return an HTTP 200 OK with a success message if the update was successful;
     * an HTTP 404 Not Found if the team or player could not be found;
     * an HTTP 400 Bad Request for any other validation or processing errors
     */
    @PatchMapping("/{teamId}/players/{playerId}/position")
    public ResponseEntity<String> updatePlayerPosition(
            @PathVariable int teamId,
            @PathVariable int playerId,
            @RequestBody RosterUpdatePositionDTO dto) {
        try {
            rosterService.updatePlayerPosition(teamId, playerId, dto);
            return ResponseEntity.ok("Játékos posztja sikeresen frissítve!");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }
}