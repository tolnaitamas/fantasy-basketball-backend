package io.github.tolnaitamas.fantasybasketball.dao;

import io.github.tolnaitamas.fantasybasketball.entity.NbaPlayer;
import java.util.List;

/**
 * Data Access Object (DAO) interface for managing {@link NbaPlayer} entities.
 * Defines the essential database operations for handling NBA player records, including
 * roster ownership queries and availability checks within specific fantasy leagues.
 */
public interface NbaPlayerDAO {

    /**
     * Persists a new NBA player record to the database.
     *
     * @param player the {@link NbaPlayer} entity to be saved
     */
    void saveNbaPlayer(NbaPlayer player);

    /**
     * Retrieves a specific NBA player by their unique identifier.
     *
     * @param id the unique identifier of the player
     * @return the requested {@link NbaPlayer} entity, or null if no player is found
     */
    NbaPlayer findNbaPlayerById(int id);

    /**
     * Retrieves a list of all NBA players currently stored in the system.
     *
     * @return a list of all {@link NbaPlayer} entities
     */
    List<NbaPlayer> findAllNbaPlayers();

    /**
     * Updates the information of an existing NBA player in the database.
     *
     * @param tempPlayer the {@link NbaPlayer} entity containing updated data
     */
    void updateNbaPlayer(NbaPlayer tempPlayer);

    /**
     * Deletes a specific NBA player from the database by their unique identifier.
     *
     * @param id the unique identifier of the player to be removed
     */
    void deleteNbaPlayerById(int id);

    /**
     * Retrieves all NBA players who are currently part of any roster owned by a specific user.
     *
     * @param userId the unique identifier of the user (team owner)
     * @return a list of {@link NbaPlayer} entities associated with the user's teams
     */
    List<NbaPlayer> findPlayersByUserId(int userId);

    /**
     * Retrieves a list of NBA players who have not yet been drafted or picked up
     * by any team within a specific league.
     *
     * @param leagueId the unique identifier of the league
     * @return a list of undrafted {@link NbaPlayer} entities available in the league
     */
    List<NbaPlayer> findAvailablePlayersByLeagueId(int leagueId);

    /**
     * Checks if there are any players still available for selection in a specific league.
     *
     * @param leagueId the unique identifier of the league
     * @return true if there is at least one available player in the specified league, false otherwise
     */
    boolean isPlayerAvailableInLeague(int leagueId);
}