package io.github.tolnaitamas.fantasybasketball.dao.impl;

import io.github.tolnaitamas.fantasybasketball.dao.MatchupDAO;
import io.github.tolnaitamas.fantasybasketball.entity.Matchup;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository implementation for managing {@link Matchup} entities.
 * This class interacts directly with the database using JPA's {@link EntityManager}
 * to handle the persistence, retrieval, and deletion of fantasy basketball matchups.
 */
@Repository
public class MatchupDAOImpl implements MatchupDAO {

    private final EntityManager entityManager;

    /**
     * Constructor for instantiating the {@link MatchupDAOImpl}.
     *
     * @param entityManager the JPA entity manager used for database operations
     */
    @Autowired
    public MatchupDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    /**
     * Retrieves all matchups associated with a specific league, ordered chronologically by week number.
     * This method utilizes JPQL {@code JOIN FETCH} clauses to eagerly load both participating teams (team1 and team2),
     * which prevents potential N+1 query performance issues when displaying the schedule on the client side.
     *
     * @param leagueId the unique identifier of the league
     * @return a list of {@link Matchup} entities representing the league's schedule
     */
    @Override
    public List<Matchup> findMatchupsByLeagueId(int leagueId) {
        TypedQuery<Matchup> query = entityManager.createQuery(
                "SELECT m FROM Matchup m " +
                        "JOIN FETCH m.team1 " +
                        "JOIN FETCH m.team2 " +
                        "WHERE m.league.id = :leagueId " +
                        "ORDER BY m.weekNumber ASC", Matchup.class);

        query.setParameter("leagueId", leagueId);
        return query.getResultList();
    }

    /**
     * Persists a newly created matchup record to the database.
     *
     * @param matchup the {@link Matchup} entity to be saved
     */
    @Override
    public void save(Matchup matchup) {
        entityManager.persist(matchup);
    }

    /**
     * Retrieves the next upcoming (pending) matchup for a specific team.
     * A matchup is considered pending if the team is participating in it and the winner has not yet been decided
     * (i.e., winnerTeamId is NULL). The query orders the results by week number and fetches only the earliest one.
     *
     * @param teamId the unique identifier of the team
     * @return the next scheduled {@link Matchup} entity, or null if there are no pending matchups for the team
     */
    @Override
    public Matchup findNextPendingMatchupForTeam(int teamId) {
        try {
            return entityManager.createQuery(
                            "SELECT m FROM Matchup m " +
                                    "WHERE (m.team1.id = :teamId OR m.team2.id = :teamId) " +
                                    "AND m.winnerTeamId IS NULL " +
                                    "ORDER BY m.weekNumber ASC", Matchup.class)
                    .setParameter("teamId", teamId)
                    .setMaxResults(1)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    /**
     * Executes a bulk delete operation to remove all matchup records from the database.
     * This is typically used during a complete system reset to clear the schedule for a new fantasy season.
     */
    @Override
    public void deleteAllMatchups(){
        Query query = entityManager.createQuery("DELETE FROM Matchup");
        query.executeUpdate();
    }
}