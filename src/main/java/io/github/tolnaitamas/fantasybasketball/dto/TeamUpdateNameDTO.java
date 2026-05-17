package io.github.tolnaitamas.fantasybasketball.dto;

/**
 * Data Transfer Object used for updating a fantasy team's name.
 * This class captures the new name string provided by the user when
 * renaming their team.
 */
public class TeamUpdateNameDTO {
    private String newTeamName;

    /**
     * Retrieves the new name intended for the fantasy team.
     * @return the new team name string
     */
    public String getNewTeamName() {
        return newTeamName;
    }

    /**
     * Sets the new name for the fantasy team.
     * @param newTeamName the name string to be applied to the team
     */
    public void setNewTeamName(String newTeamName) {
        this.newTeamName = newTeamName;
    }
}