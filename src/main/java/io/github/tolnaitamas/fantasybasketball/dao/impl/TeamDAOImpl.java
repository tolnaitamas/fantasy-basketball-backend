package io.github.tolnaitamas.fantasybasketball.dao.impl;

import io.github.tolnaitamas.fantasybasketball.dao.TeamDAO;
import io.github.tolnaitamas.fantasybasketball.entity.Team;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository implementation for managing {@link Team} entities.
 * This class interacts directly with the database using JPA's {@link EntityManager}
 * to handle standard CRUD operations, complex queries, and bulk resets for fantasy teams.
 */
@Repository
public class TeamDAOImpl implements TeamDAO {

    private final EntityManager entityManager;
    private final BigDecimal defaultBudget;

    /**
     * Constructor for instantiating the {@link TeamDAOImpl}.
     *
     * @param entityManager the JPA entity manager used for database operations
     * @param defaultBudget the starting budget for teams, injected dynamically from application properties (defaults to 2000)
     */
    @Autowired
    public TeamDAOImpl(EntityManager entityManager,
                       @Value("${fantasy.team.default-budget:2000}") BigDecimal defaultBudget) {
        this.entityManager = entityManager;
        this.defaultBudget = defaultBudget;
    }

    /**
     * Persists a newly created team record to the database.
     *
     * @param team the {@link Team} entity to be saved
     */
    @Override
    public void saveTeam(Team team) {
        entityManager.persist(team);
    }

    /**
     * Retrieves a specific team by its unique identifier.
     *
     * @param id the unique identifier of the team
     * @return the requested {@link Team} entity, or null if not found
     */
    @Override
    public Team findTeamById(int id) {
        return entityManager.find(Team.class, id);
    }

    /**
     * Retrieves all teams owned by a specific user.
     *
     * @param ownerId the unique identifier of the user (owner)
     * @return a list of {@link Team} entities belonging to the specified owner
     */
    @Override
    public List<Team> findTeamsByOwnerId(int ownerId) {
        TypedQuery<Team> query = entityManager.createQuery(
                "from Team where owner.id = :ownerId", Team.class);
        query.setParameter("ownerId", ownerId);
        return query.getResultList();
    }

    /**
     * Retrieves a comprehensive list of all teams in the system.
     * This method uses a JPQL {@code JOIN FETCH} to eagerly load the team owner's data,
     * preventing N+1 performance issues when displaying team directories.
     *
     * @return a list of all {@link Team} entities
     */
    @Override
    public List<Team> findAllTeams() {
        TypedQuery<Team> query = entityManager.createQuery(
                "SELECT t FROM Team t JOIN FETCH t.owner", Team.class);
        return query.getResultList();
    }

    /**
     * Updates an existing team record in the database.
     *
     * @param tempTeam the {@link Team} entity containing the updated information
     */
    @Override
    public void updateTeam(Team tempTeam) {
        entityManager.merge(tempTeam);
    }

    /**
     * Deletes a specific team from the database by its unique identifier.
     *
     * @param id the unique identifier of the team to be deleted
     */
    @Override
    public void deleteTeamById(int id) {
        Team team = entityManager.find(Team.class, id);
        if (team != null) {
            entityManager.remove(team);
        }
    }

    /**
     * Counts the total number of teams currently registered in a specific league.
     * This is typically used to ensure a league does not exceed its maximum capacity.
     *
     * @param leagueId the unique identifier of the league
     * @return the total number of teams in the specified league
     */
    @Override
    public long countTeamsInLeague(int leagueId) {
        TypedQuery<Long> query = entityManager.createQuery(
                "SELECT count(t) FROM Team t WHERE t.league.id = :leagueId", Long.class);
        query.setParameter("leagueId", leagueId);
        return query.getSingleResult();
    }

    /**
     * Checks if a team with the specified name already exists within a particular league.
     * This enforces uniqueness, ensuring no two teams have the same name in the same league.
     *
     * @param teamName the team name to check for availability
     * @param leagueId the unique identifier of the league
     * @return true if the team name is already taken in the league, false otherwise
     */
    @Override
    public boolean existsByTeamNameInLeague(String teamName, int leagueId) {
        TypedQuery<Long> query = entityManager.createQuery(
                "SELECT count(t) FROM Team t WHERE t.teamName = :teamName AND t.league.id = :leagueId", Long.class);
        query.setParameter("teamName", teamName);
        query.setParameter("leagueId", leagueId);
        return query.getSingleResult() > 0;
    }

    /**
     * Retrieves all teams participating in a specific league.
     *
     * @param leagueId the unique identifier of the league
     * @return a list of {@link Team} entities belonging to the specified league
     */
    @Override
    public List<Team> findTeamsByLeagueId(int leagueId) {
        TypedQuery<Team> query = entityManager.createQuery(
                "SELECT t FROM Team t WHERE t.league.id = :leagueId", Team.class);
        query.setParameter("leagueId", leagueId);

        return query.getResultList();
    }

    /**
     * Performs a global bulk update to reset all team statistics across the database.
     * It sets wins, losses, and fantasy points (both weekly and total) to zero,
     * and resets the team's budget to the dynamically configured default value.
     * This operation is essential for preparing the platform for a new fantasy season.
     */
    @Override
    public void resetAllTeams() {
        Query query = entityManager.createQuery(
                "UPDATE Team t SET " +
                        "t.wins = 0, t.losses = 0, t.weeklyFantasyPoints = 0, " +
                        "t.totalFantasyPoints = 0, t.budget = :defaultBudget "
        );

        query.setParameter("defaultBudget", defaultBudget);
        query.executeUpdate();
    }
}