package io.github.tolnaitamas.fantasybasketball.dao;

import io.github.tolnaitamas.fantasybasketball.entity.Roster;
import java.util.List;

/**
 * Data Access Object (DAO) interface for managing {@link Roster} entities.
 * Defines the contract for database operations involving team lineups,
 * including the management of active starters, bench players, and roster-wide resets.
 */
public interface RosterDAO {

    /**
     * Persists a new roster entry (player assignment to a team) to the database.
     *
     * @param roster the {@link Roster} entity to be saved
     */
    void saveRoster(Roster roster);

    /**
     * Retrieves the starting five (active players) for a specific user's team.
     * Implementation typically filters out players assigned to the 'BENCH' position.
     *
     * @param userId the unique identifier of the user (team owner)
     * @return a list of {@link Roster} entities currently in the starting lineup
     */
    List<Roster> findStartingFiveByUserId(int userId);

    /**
     * Retrieves all players associated with a user's team, including starters and bench players.
     *
     * @param userId the unique identifier of the user (team owner)
     * @return a complete list of {@link Roster} entities for the specified user
     */
    List<Roster> findAllRosterElementsByUserId(int userId);

    /**
     * Retrieves a specific roster entry based on the team and player identifiers.
     * This is useful for locating a single record before updating a player's position.
     *
     * @param teamId   the unique identifier of the team
     * @param playerId the unique identifier of the NBA player
     * @return the requested {@link Roster} entity, or null if no such assignment exists
     */
    Roster findRosterEntry(int teamId, int playerId);

    /**
     * Updates an existing roster entry in the database.
     *
     * @param roster the {@link Roster} entity containing updated positioning or details
     */
    void updateRoster(Roster roster);

    /**
     * Retrieves all roster assignments for a specific NBA player across all leagues.
     * This is primarily used for cross-referencing stats during scoring updates.
     *
     * @param playerId the unique identifier of the NBA player
     * @return a list of {@link Roster} entities where the specified player is present
     */
    List<Roster> findRostersByPlayerId(int playerId);

    /**
     * Executes a bulk delete operation to remove all roster entries from the database.
     * Usually performed during a complete system reset to clear lineups for a new season.
     */
    void deleteAllRosters();
}