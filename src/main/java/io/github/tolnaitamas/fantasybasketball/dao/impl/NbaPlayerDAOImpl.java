package io.github.tolnaitamas.fantasybasketball.dao.impl;

import io.github.tolnaitamas.fantasybasketball.dao.NbaPlayerDAO;
import io.github.tolnaitamas.fantasybasketball.entity.NbaPlayer;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository implementation for managing {@link NbaPlayer} entities.
 * This class interacts directly with the database using JPA's {@link EntityManager}
 * to handle standard CRUD operations and custom queries related to player availability and roster assignments.
 */
@Repository
public class NbaPlayerDAOImpl implements NbaPlayerDAO {

    private final EntityManager entityManager;

    /**
     * Constructor for instantiating the {@link NbaPlayerDAOImpl}.
     *
     * @param entityManager the JPA entity manager used for database operations
     */
    @Autowired
    public NbaPlayerDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    /**
     * Persists a newly created NBA player record to the database.
     *
     * @param player the {@link NbaPlayer} entity to be saved
     */
    @Override
    public void saveNbaPlayer(NbaPlayer player) {
        entityManager.persist(player);
    }

    /**
     * Retrieves a specific NBA player by their unique identifier.
     *
     * @param id the unique identifier of the player
     * @return the requested {@link NbaPlayer} entity, or null if not found
     */
    @Override
    public NbaPlayer findNbaPlayerById(int id) {
        return entityManager.find(NbaPlayer.class, id);
    }

    /**
     * Retrieves a list of all NBA players currently existing in the database.
     *
     * @return a list of all {@link NbaPlayer} entities
     */
    @Override
    public List<NbaPlayer> findAllNbaPlayers() {
        TypedQuery<NbaPlayer> query = entityManager.createQuery("from NbaPlayer", NbaPlayer.class);
        return query.getResultList();
    }

    /**
     * Updates an existing NBA player record in the database.
     *
     * @param tempPlayer the {@link NbaPlayer} entity containing the updated information
     */
    @Override
    public void updateNbaPlayer(NbaPlayer tempPlayer) {
        entityManager.merge(tempPlayer);
    }

    /**
     * Deletes a specific NBA player from the database by their unique identifier.
     * It first attempts to find the player to ensure they exist before calling the remove operation.
     *
     * @param id the unique identifier of the player to be deleted
     */
    @Override
    public void deleteNbaPlayerById(int id) {
        NbaPlayer player = entityManager.find(NbaPlayer.class, id);
        if (player != null) {
            entityManager.remove(player);
        }
    }

    /**
     * Retrieves a list of NBA players who are currently drafted on any team owned by a specific user.
     * This query uses a join through the {@code Roster} entity to link players to the user's teams.
     *
     * @param userId the unique identifier of the user (team owner)
     * @return a list of drafted {@link NbaPlayer} entities associated with the user
     */
    @Override
    public List<NbaPlayer> findPlayersByUserId(int userId) {
        TypedQuery<NbaPlayer> query = entityManager.createQuery(
                "SELECT r.player FROM Roster r WHERE r.team.ownerId = :userId",
                NbaPlayer.class);

        query.setParameter("userId", userId);
        return query.getResultList();
    }

    /**
     * Retrieves a list of NBA players who are currently free agents (undrafted) within a specific league.
     * It filters out any players whose IDs are already present on a roster within the given league.
     *
     * @param leagueId the unique identifier of the league
     * @return a list of available {@link NbaPlayer} entities
     */
    @Override
    public List<NbaPlayer> findAvailablePlayersByLeagueId(int leagueId) {
        TypedQuery<NbaPlayer> query = entityManager.createQuery(
                "SELECT p FROM NbaPlayer p WHERE p.id NOT IN " +
                        "(SELECT r.player.id FROM Roster r WHERE r.team.league.id = :leagueId)",
                NbaPlayer.class);

        query.setParameter("leagueId", leagueId);
        return query.getResultList();
    }

    /**
     * Evaluates whether there are still players available to be drafted or picked up in a specific league.
     * * @param leagueId the unique identifier of the league
     * @return true if available players exist for the specified league, false otherwise
     */
    @Override
    public boolean isPlayerAvailableInLeague(int leagueId) {
        TypedQuery<NbaPlayer> query = entityManager.createQuery(
                "SELECT p FROM NbaPlayer p WHERE p.id NOT IN " +
                        "(SELECT r.player.id FROM Roster r WHERE r.team.league.id = :leagueId)",
                NbaPlayer.class);

        query.setParameter("leagueId", leagueId);
        return query.getResultList() != null;
    }
}