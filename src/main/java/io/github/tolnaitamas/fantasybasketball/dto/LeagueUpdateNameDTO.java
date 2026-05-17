package io.github.tolnaitamas.fantasybasketball.dto;

/**
 * Data Transfer Object used for updating the name of an existing fantasy league.
 * This class captures the new name requested by a league administrator.
 */
public class LeagueUpdateNameDTO {
    private String newLeagueName;

    /**
     * Retrieves the new name proposed for the league.
     * @return the new league name
     */
    public String getNewLeagueName() { return newLeagueName; }

    /**
     * Sets the new name for the league.
     * @param newLeagueName the new league name to set
     */
    public void setNewLeagueName(String newLeagueName) { this.newLeagueName = newLeagueName; }
}