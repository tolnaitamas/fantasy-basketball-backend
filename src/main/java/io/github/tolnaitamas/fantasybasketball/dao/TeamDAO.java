package io.github.tolnaitamas.fantasybasketball.dao;

import io.github.tolnaitamas.fantasybasketball.entity.Team;
import java.util.List;

/**
 * Data Access Object (DAO) interface for managing {@link Team} entities.
 * Defines the contract for database operations related to fantasy teams, including
 * ownership lookups, league-specific constraints, and global performance resets.
 */
public interface TeamDAO {

    /**
     * Persists a new fantasy team record to the database.
     *
     * @param team the {@link Team} entity to be saved
     */
    void saveTeam(Team team);

    /**
     * Retrieves a specific team by its unique identifier.
     *
     * @param id the unique identifier of the team
     * @return the requested {@link Team} entity, or null if no team is found
     */
    Team findTeamById(int id);

    /**
     * Retrieves all teams owned by a specific user.
     *
     * @param ownerId the unique identifier of the user (team owner)
     * @return a list of {@link Team} entities belonging to the specified owner
     */
    List<Team> findTeamsByOwnerId(int ownerId);

    /**
     * Retrieves a comprehensive list of all fantasy teams currently in the system.
     *
     * @return a list of all {@link Team} entities
     */
    List<Team> findAllTeams();

    /**
     * Updates an existing team record in the database.
     *
     * @param tempTeam the {@link Team} entity containing the updated information
     */
    void updateTeam(Team tempTeam);

    /**
     * Deletes a specific team from the database by its unique identifier.
     *
     * @param id the unique identifier of the team to be removed
     */
    void deleteTeamById(int id);

    /**
     * Calculates the total number of teams currently registered within a specific league.
     *
     * @param leagueId the unique identifier of the league
     * @return the count of teams in the specified league
     */
    long countTeamsInLeague(int leagueId);

    /**
     * Checks if a team name is already taken within a specific league.
     * This is used to enforce name uniqueness at the league level.
     *
     * @param teamName the name of the team to check
     * @param leagueId the unique identifier of the league
     * @return true if the team name exists within the league, false otherwise
     */
    boolean existsByTeamNameInLeague(String teamName, int leagueId);

    /**
     * Retrieves a list of all teams participating in a particular league.
     *
     * @param leagueId the unique identifier of the league
     * @return a list of {@link Team} entities belonging to the specified league
     */
    List<Team> findTeamsByLeagueId(int leagueId);

    /**
     * Performs a global reset of all team performance metrics.
     * Typically, clears wins, losses, and fantasy points, and resets team budgets
     * to prepare the league for a new season.
     */
    void resetAllTeams();
}