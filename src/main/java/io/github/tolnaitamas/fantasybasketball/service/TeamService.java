package io.github.tolnaitamas.fantasybasketball.service;

import io.github.tolnaitamas.fantasybasketball.dto.*;
import io.github.tolnaitamas.fantasybasketball.dto.TeamSummaryDTO;
import io.github.tolnaitamas.fantasybasketball.entity.Team;
import java.util.List;

/**
 * Service interface for managing fantasy basketball teams.
 * Provides operations for basic team retrieval, generating league standings summaries,
 * securely updating team names, and performing system-wide team data resets.
 */
public interface TeamService {

    /**
     * Retrieves a specific team by its unique identifier.
     *
     * @param id the unique identifier of the team
     * @return the requested {@link Team} entity
     */
    Team findTeamById(int id);

    /**
     * Retrieves a list of all teams currently existing in the system.
     *
     * @return a list of all {@link Team} entities
     */
    List<Team> findAllTeams();

    /**
     * Deletes a specific team from the database by its unique identifier.
     *
     * @param id the unique identifier of the team to be deleted
     */
    void deleteTeamById(int id);

    /**
     * Retrieves a summarized list of all teams participating in a specific league.
     * This data is typically used to generate league standings, leaderboards,
     * and high-level team overviews for the client interface.
     *
     * @param leagueId the unique identifier of the league
     * @return a list of {@link TeamSummaryDTO} objects containing aggregated team statistics
     */
    List<TeamSummaryDTO> findAllTeamsSummary(int leagueId);

    /**
     * Updates the name of a specific team within a league.
     * Implementations of this method should enforce strict validation rules, ensuring
     * that the requesting user is authorized, the team belongs to the specified league,
     * and the new team name is unique within that league.
     *
     * @param leagueId the unique identifier of the league
     * @param teamId   the unique identifier of the team being updated
     * @param dto      the data transfer object containing the new team name via {@link TeamUpdateNameDTO}
     */
    void updateTeamName(int leagueId, int teamId, TeamUpdateNameDTO dto);

    /**
     * Performs a comprehensive reset of all team data across the entire system.
     * This operation is typically used to clear historical gameplay data
     * or to prepare the system for a new fantasy basketball season.
     */
    void resetAllTeams();
}