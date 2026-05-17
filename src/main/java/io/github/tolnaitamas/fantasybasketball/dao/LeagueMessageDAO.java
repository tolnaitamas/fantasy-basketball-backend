package io.github.tolnaitamas.fantasybasketball.dao;

import io.github.tolnaitamas.fantasybasketball.entity.LeagueMessage;

import java.util.List;

/**
 * Data Access Object (DAO) interface for managing {@link LeagueMessage} entities.
 * Defines the contract for persisting and retrieving messages posted within
 * the communication boards of fantasy basketball leagues.
 */
public interface LeagueMessageDAO {

    /**
     * Persists a new league message to the database.
     *
     * @param message the {@link LeagueMessage} entity to be saved
     */
    void save(LeagueMessage message);

    /**
     * Retrieves all messages associated with a specific league.
     * Typically, these results are returned in chronological order to facilitate
     * a chat-like or message-board-style display.
     *
     * @param leagueId the unique identifier of the league
     * @return a list of {@link LeagueMessage} entities belonging to the specified league
     */
    List<LeagueMessage> findMessagesByLeagueId(int leagueId);
}