package io.github.tolnaitamas.fantasybasketball.service;

import io.github.tolnaitamas.fantasybasketball.dto.DraftPickRequest;
import io.github.tolnaitamas.fantasybasketball.dto.DraftStatusDTO;

/**
 * Service interface for managing the fantasy basketball draft process.
 * Provides operations to initialize a draft, check its current status,
 * and process player selections.
 */
public interface DraftPickService {

    /**
     * Initializes and starts the draft for a specified league.
     * Generates the draft order and the required number of picks for the given rounds.
     *
     * @param leagueId the unique identifier of the league
     * @param rounds   the total number of draft rounds to be generated
     */
    void startDraftForLeague(int leagueId, int rounds);

    /**
     * Retrieves the current status of the draft for a specific league.
     * This includes information such as whether the draft is finished,
     * whose turn it is, and the current pick number.
     *
     * @param leagueId the unique identifier of the league
     * @return a {@link DraftStatusDTO} containing the current draft status details
     */
    DraftStatusDTO getDraftStatus(int leagueId);

    /**
     * Processes a player selection (draft pick) made by a user.
     * Validates the request to ensure it is the user's turn and the player is available,
     * then assigns the player to the user's team roster.
     *
     * @param request the data transfer object containing the draft pick details via {@link DraftPickRequest}
     */
    void pickPlayer(DraftPickRequest request);
}