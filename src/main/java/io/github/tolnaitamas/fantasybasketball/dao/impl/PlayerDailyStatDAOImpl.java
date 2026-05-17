package io.github.tolnaitamas.fantasybasketball.dao.impl;

import io.github.tolnaitamas.fantasybasketball.dao.PlayerDailyStatDAO;
import io.github.tolnaitamas.fantasybasketball.entity.PlayerDailyStat;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository implementation for managing {@link PlayerDailyStat} entities.
 * This class interacts directly with the database using JPA's {@link EntityManager}
 * to handle standard CRUD operations and bulk updates for daily NBA player performances.
 */
@Repository
public class PlayerDailyStatDAOImpl implements PlayerDailyStatDAO {

    private final EntityManager entityManager;

    /**
     * Constructor for instantiating the {@link PlayerDailyStatDAOImpl}.
     *
     * @param entityManager the JPA entity manager used for database operations
     */
    @Autowired
    public PlayerDailyStatDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    /**
     * Persists a newly created player daily statistic record to the database.
     *
     * @param stat the {@link PlayerDailyStat} entity to be saved
     */
    @Override
    public void savePlayerDailyStat(PlayerDailyStat stat) {
        entityManager.persist(stat);
    }

    /**
     * Retrieves a list of all recorded daily statistics associated with a specific player.
     *
     * @param playerId the unique identifier of the player
     * @return a list of {@link PlayerDailyStat} entities belonging to the specified player
     */
    @Override
    public List<PlayerDailyStat> findStatsByPlayerId(int playerId) {
        TypedQuery<PlayerDailyStat> query = entityManager.createQuery(
                "from PlayerDailyStat where player.id = :playerId", PlayerDailyStat.class);
        query.setParameter("playerId", playerId);
        return query.getResultList();
    }

    /**
     * Retrieves a comprehensive list of all player daily statistics currently in the database.
     *
     * @return a list of all {@link PlayerDailyStat} entities
     */
    @Override
    public List<PlayerDailyStat> findAllPlayerDailyStats() {
        TypedQuery<PlayerDailyStat> query = entityManager.createQuery("from PlayerDailyStat", PlayerDailyStat.class);
        return query.getResultList();
    }

    /**
     * Updates an existing player daily statistic record in the database.
     *
     * @param tempStat the {@link PlayerDailyStat} entity containing the updated statistical values
     */
    @Override
    public void updatePlayerDailyStat(PlayerDailyStat tempStat) {
        entityManager.merge(tempStat);
    }

    /**
     * Retrieves a single daily statistic record for a specific player.
     * This is typically used to fetch the most recent game data stored for the given player.
     *
     * @param playerId the unique identifier of the player
     * @return the requested {@link PlayerDailyStat} entity, or null if no stats exist for the player
     */
    @Override
    public PlayerDailyStat findStatByPlayerId(int playerId) {
        TypedQuery<PlayerDailyStat> query = entityManager.createQuery(
                "SELECT s FROM PlayerDailyStat s WHERE s.player.id = :playerId", PlayerDailyStat.class);
        query.setParameter("playerId", playerId);

        return query.getResultStream().findFirst().orElse(null);
    }

    /**
     * Performs a global bulk update to reset all player statistics across the database.
     * It sets all numeric statistical categories (points, rebounds, assists, etc.) and fantasy points to zero,
     * and resets the game date to a baseline historical value (January 1, 2000).
     * This operation is essential for preparing the database for a new fantasy basketball season.
     */
    @Override
    public void resetAllStats() {
        Query query = entityManager.createQuery(
                "UPDATE PlayerDailyStat s SET " +
                        "s.pts = 0, s.fg3m = 0, s.fga = 0, s.fgm = 0, " +
                        "s.fta = 0, s.ftm = 0, s.reb = 0, s.ast = 0, " +
                        "s.stl = 0, s.blk = 0, s.tov = 0, s.fantasyPoints = 0.0, " +
                        "s.gameDate = :resetDate"
        );

        query.setParameter("resetDate", LocalDate.of(2000, 1, 1));

        query.executeUpdate();
    }
}