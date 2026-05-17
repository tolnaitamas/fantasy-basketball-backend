package io.github.tolnaitamas.fantasybasketball.dao;

import io.github.tolnaitamas.fantasybasketball.entity.League;
import java.util.List;

/**
 * Data Access Object (DAO) interface for managing {@link League} entities.
 * Defines the standard set of database operations for fantasy basketball leagues,
 * including retrieval by specific criteria, validation checks, and lifecycle management.
 */
public interface LeagueDAO {

    /**
     * Persists a new league record to the database.
     *
     * @param league the {@link League} entity to be saved
     */
    void saveLeague(League league);

    /**
     * Retrieves a specific league by its unique identifier.
     *
     * @param id the unique identifier of the league
     * @return the requested {@link League} entity, or null if no league exists with the given ID
     */
    League findLeagueById(int id);

    /**
     * Retrieves a league based on its unique invite code.
     * This is used to allow users to join specific private or public leagues.
     *
     * @param inviteCode the alphanumeric code used for joining the league
     * @return the {@link League} entity associated with the code, or null if not found
     */
    League findLeagueByInviteCode(String inviteCode);

    /**
     * Retrieves a list of all leagues currently stored in the system.
     *
     * @return a list of all {@link League} entities
     */
    List<League> findAllLeagues();

    /**
     * Updates the information of an existing league in the database.
     *
     * @param tempLeague the {@link League} entity containing updated data
     */
    void updateLeague(League tempLeague);

    /**
     * Deletes a specific league from the database using its unique identifier.
     *
     * @param id the unique identifier of the league to be removed
     */
    void deleteLeagueById(int id);

    /**
     * Checks if a league with the given name already exists in the system.
     * Used to prevent duplicate league names during the creation process.
     *
     * @param leagueName the name to check for existence
     * @return true if the league name is already in use, false otherwise
     */
    boolean existsByLeagueName(String leagueName);
}