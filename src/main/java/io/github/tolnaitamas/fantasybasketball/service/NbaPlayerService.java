package io.github.tolnaitamas.fantasybasketball.service;

import io.github.tolnaitamas.fantasybasketball.dto.NbaPlayerWithStatDTO;
import io.github.tolnaitamas.fantasybasketball.entity.NbaPlayer;
import java.util.List;

/**
 * Service interface for managing NBA players and their associated statistics.
 * Provides operations for basic CRUD functionality, retrieving comprehensive player stats,
 * and querying player availability across different fantasy leagues and user rosters.
 */
public interface NbaPlayerService {

    /**
     * Creates and saves a new NBA player to the database.
     *
     * @param player the {@link NbaPlayer} entity to be saved
     */
    void saveNbaPlayer(NbaPlayer player);

    /**
     * Retrieves a specific NBA player by their unique identifier.
     *
     * @param id the unique identifier of the player
     * @return the requested {@link NbaPlayer} entity
     */
    NbaPlayer findNbaPlayerById(int id);

    /**
     * Retrieves a list of all NBA players registered in the system.
     *
     * @return a list of all {@link NbaPlayer} entities
     */
    List<NbaPlayer> findAllNbaPlayers();

    /**
     * Updates the details of an existing NBA player.
     *
     * @param tempPlayer the {@link NbaPlayer} entity containing the updated information
     */
    void updateNbaPlayer(NbaPlayer tempPlayer);

    /**
     * Deletes a specific NBA player from the database by their unique identifier.
     *
     * @param id the unique identifier of the player to be deleted
     */
    void deleteNbaPlayerById(int id);

    /**
     * Retrieves a complete list of all NBA players along with their corresponding statistics.
     * This is typically used to populate player lists or leaderboards on the client side.
     *
     * @return a list of {@link NbaPlayerWithStatDTO} objects containing both player and stat details
     */
    List<NbaPlayerWithStatDTO> getAllPlayersWithStat();

    /**
     * Retrieves a list of NBA players currently owned (drafted) by a specific user
     * across their various fantasy teams.
     *
     * @param userId the unique identifier of the user
     * @return a list of drafted {@link NbaPlayer} entities associated with the user
     */
    List<NbaPlayer> getPlayersByUserId(int userId);

    /**
     * Retrieves a list of NBA players who are still available (undrafted) in a specific league.
     * This is essential for waiver wire pickups or active draft sessions.
     *
     * @param leagueId the unique identifier of the league
     * @return a list of available {@link NbaPlayer} entities in the specified league
     */
    List<NbaPlayer> getAvailablePlayersByLeagueId(int leagueId);
}