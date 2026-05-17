package io.github.tolnaitamas.fantasybasketball.service;

/**
 * Service interface responsible for handling weekly reset operations within the fantasy basketball league.
 * This service manages the transition between fantasy weeks, ensuring that temporary statistics
 * and matchup data are properly cleared or archived.
 */
public interface WeeklyResetService {

    /**
     * Resets the weekly fantasy points for all teams and/or players across the leagues.
     * This method is typically executed at the end of a fantasy matchup week (e.g., via a scheduled task)
     * to clear out the current week's accumulated points. This ensures that the upcoming week's
     * head-to-head matchups start with a clean slate of zero points.
     */
    void resetWeeklyPoints();
}