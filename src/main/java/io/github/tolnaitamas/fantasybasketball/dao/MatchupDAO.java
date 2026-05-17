package io.github.tolnaitamas.fantasybasketball.dao;

import io.github.tolnaitamas.fantasybasketball.entity.Matchup;
import java.util.List;

/**
 * Data Access Object (DAO) interface for managing {@link Matchup} entities.
 * Provides methods for performing database operations related to fantasy basketball matchups,
 * such as retrieving league schedules, saving game records, and resetting data.
 */
public interface MatchupDAO {

    /**
     * Retrieves a list of all matchups associated with a specific league.
     *
     * @param leagueId the unique identifier of the league
     * @return a list of {@link Matchup} entities belonging to the specified league
     */
    List<Matchup> findMatchupsByLeagueId(int leagueId);

    /**
     * Persists a new matchup or updates an existing one in the database.
     *
     * @param matchup the {@link Matchup} entity to be saved
     */
    void save(Matchup matchup);

    /**
     * Retrieves the next upcoming (pending) matchup for a specific team.
     * This is typically used to display a team's next opponent on their dashboard or schedule.
     *
     * @param teamId the unique identifier of the team
     * @return the next scheduled {@link Matchup} entity for the team, or null if no pending matchups exist
     */
    Matchup findNextPendingMatchupForTeam(int teamId);

    /**
     * Deletes all matchup records from the database.
     * This operation is generally used during a complete system reset or when preparing for a new fantasy season.
     */
    void deleteAllMatchups();
}