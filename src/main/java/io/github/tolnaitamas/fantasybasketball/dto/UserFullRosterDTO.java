package io.github.tolnaitamas.fantasybasketball.dto;

import java.util.List;

/**
 * Data Transfer Object representing the complete roster of a user's fantasy team.
 * This class serves as a wrapper for a collection of {@link RosterPlayerDTO} objects,
 * allowing the backend to send the entire team lineup—including starters and
 * bench players—in a single response.
 */
public class UserFullRosterDTO {
    private List<RosterPlayerDTO> players;

    /**
     * Constructs a new UserFullRosterDTO with a specified list of players.
     *
     * @param players the list of {@link RosterPlayerDTO} objects that make up the team's roster
     */
    public UserFullRosterDTO(List<RosterPlayerDTO> players) {
        this.players = players;
    }

    /**
     * Retrieves the list of all players currently on the team's roster.
     * @return a list of {@link RosterPlayerDTO} objects
     */
    public List<RosterPlayerDTO> getPlayers() {
        return players;
    }

    /**
     * Sets or updates the entire list of players for the team's roster.
     * @param players the new list of {@link RosterPlayerDTO} objects to be assigned
     */
    public void setPlayers(List<RosterPlayerDTO> players) {
        this.players = players;
    }
}