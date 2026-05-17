package io.github.tolnaitamas.fantasybasketball.dto;

import java.util.List;

/**
 * Data Transfer Object representing the active starting lineup of a fantasy team.
 * Unlike the full roster, this class specifically encapsulates the "Starting Five"
 * players who are currently in active scoring slots for a matchup.
 */
public class UserTeamRosterDTO {
    private List<ActivePlayerDTO> startingFive;

    /**
     * Constructs a new UserTeamRosterDTO with the provided starting lineup.
     *
     * @param startingFive a list of {@link ActivePlayerDTO} objects designated as starters
     */
    public UserTeamRosterDTO(List<ActivePlayerDTO> startingFive) {
        this.startingFive = startingFive;
    }

    /**
     * Retrieves the list of players currently assigned to the starting five.
     * @return a list of active starting players
     */
    public List<ActivePlayerDTO> getStartingFive() {
        return startingFive;
    }

    /**
     * Updates the starting five lineup with a new list of active players.
     * @param startingFive the new list of {@link ActivePlayerDTO} starters to set
     */
    public void setStartingFive(List<ActivePlayerDTO> startingFive) {
        this.startingFive = startingFive;
    }
}