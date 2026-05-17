package io.github.tolnaitamas.fantasybasketball.service;

import io.github.tolnaitamas.fantasybasketball.dto.LeagueMessageDTO;
import io.github.tolnaitamas.fantasybasketball.dto.LeagueMessageRequestDTO;
import java.util.List;

/**
 * Service interface for managing fantasy basketball league messages.
 * Provides operations to post new messages to a league's message board
 * and retrieve the message history for a specific league.
 */
public interface LeagueMessageService {

    /**
     * Creates and saves a new message to the league's message board.
     *
     * @param dto the data transfer object containing the message content, author ID, and league ID via {@link LeagueMessageRequestDTO}
     */
    void saveMessage(LeagueMessageRequestDTO dto);

    /**
     * Retrieves all messages posted in a specific league.
     *
     * @param leagueId the unique identifier of the league whose messages are to be retrieved
     * @return a list of {@link LeagueMessageDTO} objects representing the league's message history
     */
    List<LeagueMessageDTO> findMessagesByLeagueId(int leagueId);
}