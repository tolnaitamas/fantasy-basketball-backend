package io.github.tolnaitamas.fantasybasketball.service;

import io.github.tolnaitamas.fantasybasketball.entity.League;
import io.github.tolnaitamas.fantasybasketball.entity.Team;

import java.util.List;

/**
 * Service interface responsible for generating head-to-head matchups for the fantasy basketball season.
 * It handles the scheduling logic, ensuring that teams within a league play against each other
 * according to a structured format (typically a Round-Robin tournament system) over the specified weeks.
 */
public interface MatchupGeneratorService {

    /**
     * Initiates the matchup generation process for the entire season.
     * This high-level method is typically called before the season starts to automatically
     * trigger the schedule creation for all active leagues in the system.
     */
    void generateSeasonMatchups();

    /**
     * Generates the weekly matchups for a specific league.
     * This method creates the pairings for all teams in the league spanning the entire
     * duration of the season.
     *
     * @param league     the {@link League} for which the schedule is being generated
     * @param teams      the {@link List} of {@link Team}s participating in the league
     * @param totalWeeks the total number of fantasy weeks the regular season lasts
     */
    void generateForLeague(League league, List<Team> teams, int totalWeeks);

    /**
     * Rotates a pool of teams to generate new matchup pairings for the next round/week.
     * This is a helper method commonly used in the standard "circle method" (Round-Robin) scheduling
     * algorithm. Typically, the first team remains fixed while the others shift positions to ensure
     * every team plays against every other team over the course of the schedule.
     *
     * @param pool the {@link List} of {@link Team}s to be rotated
     */
    void rotateList(List<Team> pool);
}