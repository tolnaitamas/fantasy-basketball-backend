package io.github.tolnaitamas.fantasybasketball.controller;

import io.github.tolnaitamas.fantasybasketball.entity.PlayerDailyStat;
import io.github.tolnaitamas.fantasybasketball.service.PlayerDailyStatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing the daily statistics of NBA players.
 * This class provides endpoints to retrieve, update, and completely reset player performance data.
 */
@RestController
@RequestMapping("/api/stats")
public class PlayerDailyStatController {

    private final PlayerDailyStatService playerDailyStatService;

    /**
     * Constructor for instantiating the {@link PlayerDailyStatController}.
     *
     * @param playerDailyStatService the service that implements the business logic for player daily statistics
     */
    @Autowired
    public PlayerDailyStatController(PlayerDailyStatService playerDailyStatService) {
        this.playerDailyStatService = playerDailyStatService;
    }

    /**
     * Retrieves a list of all recorded daily statistics for all players.
     *
     * @return a list of all {@link PlayerDailyStat} entities currently stored in the database
     */
    @GetMapping
    public List<PlayerDailyStat> findAllPlayerDailyStats() {
        return playerDailyStatService.findAllPlayerDailyStats();
    }

    /**
     * Updates an existing daily statistic record for a specific player.
     *
     * @param stat the {@link PlayerDailyStat} entity containing the updated statistical data provided in the request body
     */
    @PutMapping
    public void updatePlayerDailyStat(@RequestBody PlayerDailyStat stat) {
        playerDailyStatService.updatePlayerDailyStat(stat);
    }

    /**
     * Resets the daily statistics for all players across the entire system.
     * This is typically used when preparing for a new season or clearing mock data.
     *
     * @return a {@link ResponseEntity} containing a JSON success message and an HTTP 200 OK status
     */
    @PutMapping("/reset")
    public ResponseEntity<?> resetAllStats() {
        playerDailyStatService.resetAllPlayerStats();
        return ResponseEntity.ok().body("{\"message\": \"Minden játékos statisztikája sikeresen visszaállítva!\"}");
    }
}