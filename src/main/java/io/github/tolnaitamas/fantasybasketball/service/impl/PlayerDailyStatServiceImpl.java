package io.github.tolnaitamas.fantasybasketball.service.impl;

import io.github.tolnaitamas.fantasybasketball.dao.PlayerDailyStatDAO;
import io.github.tolnaitamas.fantasybasketball.entity.PlayerDailyStat;
import io.github.tolnaitamas.fantasybasketball.service.PlayerDailyStatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service implementation for managing the daily statistics of NBA players.
 * This class handles the business logic for retrieving, updating, and resetting
 * player performance data by interacting with the underlying data access object.
 */
@Service
public class PlayerDailyStatServiceImpl implements PlayerDailyStatService {

    private final PlayerDailyStatDAO playerDailyStatDAO;

    /**
     * Constructor for instantiating the {@link PlayerDailyStatServiceImpl}.
     *
     * @param playerDailyStatDAO the data access object responsible for player statistics database operations
     */
    @Autowired
    public PlayerDailyStatServiceImpl(PlayerDailyStatDAO playerDailyStatDAO) {
        this.playerDailyStatDAO = playerDailyStatDAO;
    }

    /**
     * Retrieves a list of all recorded daily statistics for all players in the system.
     *
     * @return a list of all {@link PlayerDailyStat} entities
     */
    @Override
    public List<PlayerDailyStat> findAllPlayerDailyStats() {
        return playerDailyStatDAO.findAllPlayerDailyStats();
    }

    /**
     * Updates an existing daily statistic record for a specific player.
     * The transaction ensures that the update is safely committed to the database.
     *
     * @param tempStat the {@link PlayerDailyStat} entity containing the updated statistical data
     */
    @Override
    @Transactional
    public void updatePlayerDailyStat(PlayerDailyStat tempStat) {
        playerDailyStatDAO.updatePlayerDailyStat(tempStat);
    }

    /**
     * Resets the daily statistics for all players across the entire system.
     * This method is typically used to clear data before a new fantasy season begins
     * or to purge mock data. The operation is executed within a database transaction.
     */
    @Override
    @Transactional
    public void resetAllPlayerStats() {
        playerDailyStatDAO.resetAllStats();
    }
}