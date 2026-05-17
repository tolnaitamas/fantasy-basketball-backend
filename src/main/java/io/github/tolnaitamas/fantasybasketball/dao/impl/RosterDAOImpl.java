package io.github.tolnaitamas.fantasybasketball.dao.impl;

import io.github.tolnaitamas.fantasybasketball.dao.RosterDAO;
import io.github.tolnaitamas.fantasybasketball.entity.Roster;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository implementation for managing {@link Roster} entities.
 * This class interacts directly with the database using JPA's {@link EntityManager}
 * to handle the persistence, retrieval, and modification of fantasy basketball team lineups.
 */
@Repository
public class RosterDAOImpl implements RosterDAO {

    private final EntityManager entityManager;

    /**
     * Constructor for instantiating the {@link RosterDAOImpl}.
     *
     * @param entityManager the JPA entity manager used for database operations
     */
    @Autowired
    public RosterDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    /**
     * Persists a newly created roster entry (player assignment to a team) to the database.
     *
     * @param roster the {@link Roster} entity to be saved
     */
    @Override
    public void saveRoster(Roster roster) {
        entityManager.persist(roster);
    }

    /**
     * Retrieves the starting lineup (active players) for a specific user's team.
     * It filters out players currently assigned to the 'BENCH' position.
     * This method utilizes JPQL {@code JOIN FETCH} clauses to eagerly load the associated
     * Team and Player entities, preventing N+1 query performance issues on the client side.
     *
     * @param userId the unique identifier of the user (team owner)
     * @return a list of active {@link Roster} entities for the user's team
     */
    @Override
    public List<Roster> findStartingFiveByUserId(int userId) {
        TypedQuery<Roster> query = entityManager.createQuery(
                "SELECT r FROM Roster r " +
                        "JOIN FETCH r.team t " +
                        "JOIN FETCH r.player p " +
                        "WHERE t.owner.id = :userId " +
                        "AND r.rosterPosition != 'BENCH'", Roster.class);

        query.setParameter("userId", userId);

        return query.getResultList();
    }

    /**
     * Retrieves the complete team roster (both starting lineup and bench players) for a specific user.
     * Similar to the starting five query, this method eagerly fetches the Team and Player associations.
     *
     * @param userId the unique identifier of the user (team owner)
     * @return a complete list of {@link Roster} entities for the user's team
     */
    @Override
    public List<Roster> findAllRosterElementsByUserId(int userId) {
        TypedQuery<Roster> query = entityManager.createQuery(
                "SELECT r FROM Roster r " +
                        "JOIN FETCH r.team t " +
                        "JOIN FETCH r.player p " +
                        "WHERE t.owner.id = :userId", Roster.class);

        query.setParameter("userId", userId);
        return query.getResultList();
    }

    /**
     * Retrieves a specific roster entry that links a given team and player.
     * This is typically used to validate ownership and locate the exact record
     * before modifying a player's roster position (e.g., moving from bench to active).
     *
     * @param teamId   the unique identifier of the team
     * @param playerId the unique identifier of the player
     * @return the requested {@link Roster} entity, or null if the player is not on the specified team
     */
    @Override
    public Roster findRosterEntry(int teamId, int playerId) {
        TypedQuery<Roster> query = entityManager.createQuery(
                "SELECT r FROM Roster r WHERE r.team.id = :teamId AND r.player.id = :playerId", Roster.class);
        query.setParameter("teamId", teamId);
        query.setParameter("playerId", playerId);

        return query.getResultStream().findFirst().orElse(null);
    }

    /**
     * Updates an existing roster entry in the database.
     *
     * @param roster the {@link Roster} entity containing the updated information (e.g., a new position)
     */
    @Override
    public void updateRoster(Roster roster) {
        entityManager.merge(roster);
    }

    /**
     * Retrieves all roster assignments for a specific NBA player across all leagues.
     * This is essential during the daily stat scraping process to identify which fantasy teams
     * need to receive points based on the player's real-life performance.
     *
     * @param playerId the unique identifier of the NBA player
     * @return a list of {@link Roster} entities associated with the specified player
     */
    @Override
    public List<Roster> findRostersByPlayerId(int playerId) {
        TypedQuery<Roster> query = entityManager.createQuery(
                "SELECT r FROM Roster r WHERE r.player.id = :playerId", Roster.class);
        query.setParameter("playerId", playerId);

        return query.getResultList();
    }

    /**
     * Executes a bulk delete operation to remove all roster entries from the database.
     * This is typically used during a global system reset or when clearing data for a new fantasy season.
     */
    @Override
    public void deleteAllRosters() {
        Query query = entityManager.createQuery("DELETE FROM Roster");
        query.executeUpdate();
    }
}