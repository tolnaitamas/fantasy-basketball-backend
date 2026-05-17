package io.github.tolnaitamas.fantasybasketball.service;

import io.github.tolnaitamas.fantasybasketball.dto.RosterUpdatePositionDTO;
import io.github.tolnaitamas.fantasybasketball.dto.UserFullRosterDTO;
import io.github.tolnaitamas.fantasybasketball.dto.UserTeamRosterDTO;

/**
 * Service interface for managing fantasy basketball team rosters.
 * Provides operations to retrieve starting lineups, fetch complete team rosters
 * along with player statistics, and modify player positions within a lineup.
 */
public interface RosterService {

    /**
     * Retrieves the starting lineup (active players) for the currently authenticated user.
     *
     * @return a {@link UserTeamRosterDTO} containing the user's starting five players
     */
    UserTeamRosterDTO getMyStartingFive();

    /**
     * Retrieves the complete team roster for a specified user, including the most
     * recent daily statistics for each player on the team.
     *
     * @param userId the unique identifier of the user whose roster is being retrieved
     * @return a {@link UserFullRosterDTO} containing the full roster and associated player statistics
     */
    UserFullRosterDTO getFullRosterWithStatsByUserId(int userId);

    /**
     * Updates the assigned roster position for a specific player on a team
     * (e.g., moving a player from the bench to the starting lineup).
     * This operation typically enforces security rules to ensure only the team owner can make modifications.
     *
     * @param teamId   the unique identifier of the team
     * @param playerId the unique identifier of the player being updated
     * @param dto      the data transfer object containing the new roster position via {@link RosterUpdatePositionDTO}
     */
    void updatePlayerPosition(int teamId, int playerId, RosterUpdatePositionDTO dto);
}