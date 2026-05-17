package io.github.tolnaitamas.fantasybasketball.dao.impl;

import io.github.tolnaitamas.fantasybasketball.dao.LeagueMessageDAO;
import io.github.tolnaitamas.fantasybasketball.entity.LeagueMessage;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository implementation for managing {@link LeagueMessage} entities.
 * This class interacts directly with the database using JPA's {@link EntityManager}
 * to handle the persistence and retrieval of messages posted within a fantasy league's message board.
 */
@Repository
public class LeagueMessageDAOImpl implements LeagueMessageDAO {

    private final EntityManager entityManager;

    /**
     * Constructor for instantiating the {@link LeagueMessageDAOImpl}.
     *
     * @param entityManager the JPA entity manager used for database operations
     */
    @Autowired
    public LeagueMessageDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    /**
     * Persists a newly created league message record to the database.
     *
     * @param message the {@link LeagueMessage} entity to be saved
     */
    @Override
    public void save(LeagueMessage message) {
        entityManager.persist(message);
    }

    /**
     * Retrieves all messages associated with a specific league, ordered by their creation timestamp in descending order (newest first).
     * This method uses a JPQL {@code JOIN FETCH} on the message author to eagerly load the associated user data,
     * preventing potential N+1 query performance issues when displaying the author's username on the client side.
     *
     * @param leagueId the unique identifier of the league
     * @return a list of {@link LeagueMessage} entities belonging to the specified league
     */
    @Override
    public List<LeagueMessage> findMessagesByLeagueId(int leagueId) {
        TypedQuery<LeagueMessage> query = entityManager.createQuery(
                "SELECT m FROM LeagueMessage m " +
                        "JOIN FETCH m.author " +
                        "WHERE m.league.id = :leagueId " +
                        "ORDER BY m.createdAt DESC", LeagueMessage.class);

        query.setParameter("leagueId", leagueId);
        return query.getResultList();
    }
}