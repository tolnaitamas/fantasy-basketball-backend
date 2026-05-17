package io.github.tolnaitamas.fantasybasketball.service;

import io.github.tolnaitamas.fantasybasketball.entity.PlayerDailyStat;
import java.util.List;

/**
 * Service interface for managing the daily statistics of NBA players.
 * Provides operations to retrieve performance records, update existing statistics,
 * and perform global resets of all player data.
 */
public interface PlayerDailyStatService {

    /**
     * Retrieves a comprehensive list of all recorded daily statistics for players.
     *
     * @return a list of all {@link PlayerDailyStat} entities currently stored in the system
     */
    List<PlayerDailyStat> findAllPlayerDailyStats();

    /**
     * Updates an existing daily statistic record with new performance data.
     *
     * @param tempStat the {@link PlayerDailyStat} entity containing the updated statistical values
     */
    void updatePlayerDailyStat(PlayerDailyStat tempStat);

    /**
     * Resets all player statistics across the entire system.
     * This operation is typically used to clear historical data before starting a new fantasy season
     * or to purge mock data during development.
     */
    void resetAllPlayerStats();
}