package io.github.tolnaitamas.fantasybasketball.service;

import io.github.tolnaitamas.fantasybasketball.dto.LeagueUpdateNameDTO;
import io.github.tolnaitamas.fantasybasketball.entity.League;
import java.util.List;

/**
 * Service interface for managing fantasy basketball leagues.
 * Provides operations for retrieving, deleting, and securely updating league information.
 */
public interface LeagueService {

    /**
     * Retrieves a specific league by its unique identifier.
     *
     * @param id the unique identifier of the league
     * @return the requested {@link League} entity
     */
    League findLeagueById(int id);

    /**
     * Retrieves a list of all leagues currently existing in the system.
     *
     * @return a list of all {@link League} entities
     */
    List<League> findAllLeagues();

    /**
     * Deletes a specific league from the system by its unique identifier.
     *
     * @param id the unique identifier of the league to be deleted
     */
    void deleteLeagueById(int id);

    /**
     * Updates the name of an existing league.
     * This operation typically enforces validation rules, such as verifying that
     * the requesting user is the league creator and that the new name is unique.
     *
     * @param leagueId the unique identifier of the league
     * @param userId   the unique identifier of the user attempting to update the league name
     * @param dto      the data transfer object containing the new league name via {@link LeagueUpdateNameDTO}
     */
    void updateLeagueName(int leagueId, int userId, LeagueUpdateNameDTO dto);
}