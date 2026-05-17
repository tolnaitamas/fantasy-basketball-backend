package io.github.tolnaitamas.fantasybasketball.dao.impl;

import io.github.tolnaitamas.fantasybasketball.dao.LeagueDAO;
import io.github.tolnaitamas.fantasybasketball.entity.League;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository implementation for managing {@link League} entities.
 * This class interacts directly with the database using JPA's {@link EntityManager}
 * to handle standard CRUD operations and custom queries related to fantasy leagues.
 */
@Repository
public class LeagueDAOImpl implements LeagueDAO {

    private final EntityManager entityManager;

    /**
     * Constructor for instantiating the {@link LeagueDAOImpl}.
     *
     * @param entityManager the JPA entity manager used for database operations
     */
    @Autowired
    public LeagueDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    /**
     * Persists a newly created league record to the database.
     *
     * @param league the {@link League} entity to be saved
     */
    @Override
    public void saveLeague(League league) {
        entityManager.persist(league);
    }

    /**
     * Retrieves a specific league by its unique identifier.
     *
     * @param id the unique identifier of the league
     * @return the requested {@link League} entity, or null if not found
     */
    @Override
    public League findLeagueById(int id) {
        return entityManager.find(League.class, id);
    }

    /**
     * Retrieves a specific league by its unique invite code.
     * This is primarily used during the registration process when a user attempts to join an existing league.
     *
     * @param inviteCode the unique alphanumeric invite code associated with the league
     * @return the requested {@link League} entity, or null if no league matches the provided code
     */
    @Override
    public League findLeagueByInviteCode(String inviteCode) {
        TypedQuery<League> query = entityManager.createQuery(
                "from League where inviteCode = :inviteCode", League.class);
        query.setParameter("inviteCode", inviteCode);

        return query.getResultStream().findFirst().orElse(null);
    }

    /**
     * Retrieves a list of all leagues currently existing in the database.
     *
     * @return a list of all {@link League} entities
     */
    @Override
    public List<League> findAllLeagues() {
        TypedQuery<League> query = entityManager.createQuery("from League", League.class);
        return query.getResultList();
    }

    /**
     * Updates an existing league record in the database.
     *
     * @param tempLeague the {@link League} entity containing the updated information
     */
    @Override
    public void updateLeague(League tempLeague) {
        entityManager.merge(tempLeague);
    }

    /**
     * Deletes a specific league from the database by its unique identifier.
     * It first attempts to find the league to ensure it exists before calling the remove operation.
     *
     * @param id the unique identifier of the league to be deleted
     */
    @Override
    public void deleteLeagueById(int id) {
        League league = entityManager.find(League.class, id);
        if (league != null) {
            entityManager.remove(league);
        }
    }

    /**
     * Checks if a league with the specified name already exists in the database.
     * This is used to enforce global uniqueness for league names across the platform.
     *
     * @param leagueName the name of the league to check
     * @return true if a league with the given name already exists, false otherwise
     */
    @Override
    public boolean existsByLeagueName(String leagueName) {
        TypedQuery<Long> query = entityManager.createQuery(
                "SELECT count(l) FROM League l WHERE l.leagueName = :leagueName", Long.class);
        query.setParameter("leagueName", leagueName);
        return query.getSingleResult() > 0;
    }
}