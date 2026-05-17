package io.github.tolnaitamas.fantasybasketball.dao.impl;

import io.github.tolnaitamas.fantasybasketball.dao.DraftPickDAO;
import io.github.tolnaitamas.fantasybasketball.entity.DraftPick;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * Repository implementation for managing {@link DraftPick} entities.
 * This class interacts directly with the database using JPA's {@link EntityManager}
 * to handle persistence, updates, and draft-specific queries.
 */
@Repository
public class DraftPickDAOImpl implements DraftPickDAO {

    private final EntityManager entityManager;

    /**
     * Constructor for instantiating the {@link DraftPickDAOImpl}.
     *
     * @param entityManager the JPA entity manager used for database operations
     */
    @Autowired
    public DraftPickDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    /**
     * Persists a newly created draft pick record to the database.
     *
     * @param pick the {@link DraftPick} entity to be saved
     */
    @Override
    public void save(DraftPick pick) {
        entityManager.persist(pick);
    }

    /**
     * Updates an existing draft pick record in the database.
     * This is typically used to update a pick with a specific player's ID once the selection is made.
     *
     * @param pick the {@link DraftPick} entity containing the updated information
     */
    @Override
    public void update(DraftPick pick) {
        entityManager.merge(pick);
    }

    /**
     * Retrieves the current (next pending) draft pick for a specific league.
     * It queries the database for the draft pick with the lowest pick number
     * that does not yet have an assigned player (playerId IS NULL).
     *
     * @param leagueId the unique identifier of the league
     * @return the current pending {@link DraftPick} entity, or null if the draft is complete or has not been generated
     */
    @Override
    public DraftPick findCurrentPickByLeagueId(int leagueId) {
        TypedQuery<DraftPick> query = entityManager.createQuery(
                "SELECT d FROM DraftPick d WHERE d.leagueId = :leagueId AND d.playerId IS NULL ORDER BY d.pickNumber ASC",
                DraftPick.class);
        query.setParameter("leagueId", leagueId);
        query.setMaxResults(1);

        return query.getResultStream().findFirst().orElse(null);
    }

    /**
     * Deletes all draft pick records from the database across all leagues.
     * This operation is typically used as part of a global system reset to prepare for a new season.
     */
    @Override
    public void deleteAllDraftPicks() {
        Query query = entityManager.createQuery("DELETE FROM DraftPick");
        query.executeUpdate();
    }
}