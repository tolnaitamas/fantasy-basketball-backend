package io.github.tolnaitamas.fantasybasketball.controller;

import io.github.tolnaitamas.fantasybasketball.dto.NbaPlayerWithStatDTO;
import io.github.tolnaitamas.fantasybasketball.entity.NbaPlayer;
import io.github.tolnaitamas.fantasybasketball.service.NbaPlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing NBA players and their related statistics.
 * This class provides endpoints for basic CRUD operations on players, fetching player statistics,
 * and querying player availability within specific fantasy leagues.
 */
@RestController
@RequestMapping("/api/players")
public class NbaPlayerController {

    private final NbaPlayerService nbaPlayerService;

    /**
     * Constructor for instantiating the {@link NbaPlayerController}.
     *
     * @param nbaPlayerService the service that implements the business logic for NBA player operations
     */
    @Autowired
    public NbaPlayerController(NbaPlayerService nbaPlayerService) {
        this.nbaPlayerService = nbaPlayerService;
    }

    /**
     * Creates and saves a new NBA player to the database.
     *
     * @param player the {@link NbaPlayer} entity to be saved, provided in the request body
     */
    @PostMapping
    public void saveNbaPlayer(@RequestBody NbaPlayer player) {
        nbaPlayerService.saveNbaPlayer(player);
    }

    /**
     * Retrieves a list of all NBA players registered in the system.
     *
     * @return a list of all {@link NbaPlayer} entities
     */
    @GetMapping
    public List<NbaPlayer> findAllNbaPlayers() {
        return nbaPlayerService.findAllNbaPlayers();
    }

    /**
     * Updates the details of an existing NBA player.
     *
     * @param player the {@link NbaPlayer} entity containing the updated information
     */
    @PutMapping
    public void updateNbaPlayer(@RequestBody NbaPlayer player) {
        nbaPlayerService.updateNbaPlayer(player);
    }

    /**
     * Deletes a specific NBA player by their unique identifier.
     *
     * @param id the unique identifier of the player to be deleted
     */
    @DeleteMapping("/{id}")
    public void deleteNbaPlayerById(@PathVariable int id) {
        nbaPlayerService.deleteNbaPlayerById(id);
    }

    /**
     * Retrieves a list of all NBA players along with their daily or aggregated statistics.
     *
     * @return a {@link ResponseEntity} containing a list of {@link NbaPlayerWithStatDTO} objects and an HTTP 200 OK status
     */
    @GetMapping("/with-stat")
    public ResponseEntity<List<NbaPlayerWithStatDTO>> getAllPlayersWithStat() {
        List<NbaPlayerWithStatDTO> players = nbaPlayerService.getAllPlayersWithStat();
        return ResponseEntity.ok(players);
    }

    /**
     * Retrieves a list of NBA players currently owned (drafted) by a specific user.
     *
     * @param userId the unique identifier of the user whose roster is to be queried
     * @return a {@link ResponseEntity} containing a list of drafted {@link NbaPlayer} objects and an HTTP 200 OK status
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<NbaPlayer>> getPlayersByUser(@PathVariable int userId) {
        List<NbaPlayer> players = nbaPlayerService.getPlayersByUserId(userId);
        return ResponseEntity.ok(players);
    }

    /**
     * Retrieves a list of NBA players who are still available (undrafted) in a specific league.
     *
     * @param leagueId the unique identifier of the league to check for available players
     * @return a {@link ResponseEntity} containing a list of available {@link NbaPlayer} objects and an HTTP 200 OK status
     */
    @GetMapping("/available/league/{leagueId}")
    public ResponseEntity<List<NbaPlayer>> getAvailablePlayersByLeague(@PathVariable int leagueId) {
        List<NbaPlayer> availablePlayers = nbaPlayerService.getAvailablePlayersByLeagueId(leagueId);
        return ResponseEntity.ok(availablePlayers);
    }
}