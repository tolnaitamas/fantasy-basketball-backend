package io.github.tolnaitamas.fantasybasketball.dao;

import io.github.tolnaitamas.fantasybasketball.entity.DraftPick;

/**
 * Data Access Object (DAO) interface for managing {@link DraftPick} entities.
 * Provides methods for performing database operations related to the fantasy basketball draft,
 * such as saving new picks, updating selections, and querying the current draft status.
 */
public interface DraftPickDAO {

    /**
     * Persists a newly created draft pick record to the database.
     *
     * @param pick the {@link DraftPick} entity to be saved
     */
    void save(DraftPick pick);

    /**
     * Updates an existing draft pick record in the database.
     * This is typically used to update a pick with a specific player's ID once a selection is made.
     *
     * @param pick the {@link DraftPick} entity containing the updated information
     */
    void update(DraftPick pick);

    /**
     * Retrieves the current (next pending) draft pick for a specific league.
     * This query is essential for determining whose turn it is to draft a player.
     *
     * @param leagueId the unique identifier of the league
     * @return the current pending {@link DraftPick} entity, or null if the draft is complete or hasn't started
     */
    DraftPick findCurrentPickByLeagueId(int leagueId);

    /**
     * Deletes all draft pick records from the database across all leagues.
     * This operation is generally used during a complete system reset or when preparing for a new fantasy season.
     */
    void deleteAllDraftPicks();
}