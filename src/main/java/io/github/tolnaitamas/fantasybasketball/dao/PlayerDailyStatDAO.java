package io.github.tolnaitamas.fantasybasketball.dao;

import io.github.tolnaitamas.fantasybasketball.entity.PlayerDailyStat;
import java.util.List;

/**
 * Data Access Object (DAO) interface for managing {@link PlayerDailyStat} entities.
 * Defines the contract for database operations involving the daily performance metrics
 * of NBA players, including historical retrieval and global state resets.
 */
public interface PlayerDailyStatDAO {

    /**
     * Retrieves all recorded daily statistics for a specific player.
     *
     * @param playerId the unique identifier of the NBA player
     * @return a list of {@link PlayerDailyStat} entities associated with the player
     */
    List<PlayerDailyStat> findStatsByPlayerId(int playerId);

    /**
     * Retrieves a comprehensive list of every player statistic record in the system.
     *
     * @return a list of all {@link PlayerDailyStat} entities
     */
    List<PlayerDailyStat> findAllPlayerDailyStats();

    /**
     * Updates an existing daily statistic record in the database.
     *
     * @param tempStat the {@link PlayerDailyStat} entity containing updated statistical data
     */
    void updatePlayerDailyStat(PlayerDailyStat tempStat);

    /**
     * Retrieves a single daily statistic record for a specific player.
     * This is typically used to fetch the most recent performance entry for the player.
     *
     * @param playerId the unique identifier of the NBA player
     * @return the requested {@link PlayerDailyStat} entity, or null if no stats are found
     */
    PlayerDailyStat findStatByPlayerId(int playerId);

    /**
     * Persists a new player daily statistic record to the database.
     *
     * @param stat the {@link PlayerDailyStat} entity to be saved
     */
    void savePlayerDailyStat(PlayerDailyStat stat);

    /**
     * Performs a global reset of all player statistics.
     * Usually clears all numeric categories (points, rebounds, etc.) and fantasy points,
     * resetting the database state for a new season or week.
     */
    void resetAllStats();
}