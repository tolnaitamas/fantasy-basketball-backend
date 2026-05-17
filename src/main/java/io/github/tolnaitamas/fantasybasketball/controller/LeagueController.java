package io.github.tolnaitamas.fantasybasketball.controller;

import io.github.tolnaitamas.fantasybasketball.dto.LeagueUpdateNameDTO;
import io.github.tolnaitamas.fantasybasketball.entity.League;
import io.github.tolnaitamas.fantasybasketball.service.LeagueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing fantasy basketball leagues.
 * This class provides endpoints for retrieving, deleting, and updating league information.
 */
@RestController
@RequestMapping("/api/leagues")
public class LeagueController {

    private final LeagueService leagueService;

    /**
     * Constructor for instantiating the {@link LeagueController}.
     *
     * @param leagueService the service that implements the business logic for league operations
     */
    @Autowired
    public LeagueController(LeagueService leagueService) {
        this.leagueService = leagueService;
    }

    /**
     * Retrieves a list of all available leagues in the system.
     *
     * @return a list of {@link League} entities
     */
    @GetMapping
    public List<League> findAllLeagues() {
        return leagueService.findAllLeagues();
    }

    /**
     * Deletes a specific league by its unique identifier.
     *
     * @param id the unique identifier of the league to be deleted
     */
    @DeleteMapping("/{id}")
    public void deleteLeagueById(@PathVariable int id) {
        leagueService.deleteLeagueById(id);
    }

    /**
     * Updates the name of a specific league.
     * It also validates the user ID to ensure only an authorized user (e.g., the creator) can modify the name.
     *
     * @param leagueId the unique identifier of the league to be updated
     * @param userId   the unique identifier of the user attempting to update the league name
     * @param dto      the data transfer object containing the new league name details via {@link LeagueUpdateNameDTO}
     * @return an HTTP 200 OK with a success message if the update was successful;
     * an HTTP 404 Not Found if the league/user was not found or authorized;
     * an HTTP 400 Bad Request for any other exceptions
     */
    @PatchMapping("/{leagueId}/user/{userId}/name")
    public ResponseEntity<String> updateLeagueName(
            @PathVariable int leagueId,
            @PathVariable int userId,
            @RequestBody LeagueUpdateNameDTO dto) {
        try {
            leagueService.updateLeagueName(leagueId, userId, dto);
            return ResponseEntity.ok("A liga neve sikeresen módosítva!");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }
}