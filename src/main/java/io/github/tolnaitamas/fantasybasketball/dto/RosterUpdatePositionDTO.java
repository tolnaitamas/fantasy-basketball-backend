package io.github.tolnaitamas.fantasybasketball.dto;

/**
 * Data Transfer Object used for updating a player's assigned position within a roster.
 * This class captures the target roster position (e.g., moving a player from 'BENCH'
 * to an active slot like 'PG' or 'PF') as requested by the user.
 */
public class RosterUpdatePositionDTO {
    private String newPosition;

    /**
     * Retrieves the new roster position assigned to the player.
     * @return the requested position string (e.g., "PG", "SG", "BENCH")
     */
    public String getNewPosition() {
        return newPosition;
    }

    /**
     * Sets the new roster position for the player.
     * @param newPosition the position string to be applied to the roster entry
     */
    public void setNewPosition(String newPosition) {
        this.newPosition = newPosition;
    }
}