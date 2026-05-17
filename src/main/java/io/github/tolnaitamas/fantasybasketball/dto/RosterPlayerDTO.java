package io.github.tolnaitamas.fantasybasketball.dto;

/**
 * Data Transfer Object representing a player within a team's roster.
 * This class combines the player's identity, their specific positioning
 * within the fantasy lineup (roster position vs. actual NBA position),
 * and their performance statistics.
 */
public class RosterPlayerDTO {
    private int id;
    private String name;
    private String playerUrl;
    private String rosterPosition;
    private String primaryPosition;

    private PlayerStatDTO stat;

    /**
     * Constructs a new RosterPlayerDTO with comprehensive identity, position, and statistical data.
     *
     * @param id              the unique identifier of the NBA player
     * @param name            the full name of the player
     * @param playerUrl       the URL slug used for external player profiles or image lookups
     * @param rosterPosition  the current slot the player occupies in the fantasy lineup (e.g., PG, SG, BENCH)
     * @param primaryPosition the player's natural professional basketball position
     * @param stat            a {@link PlayerStatDTO} containing the player's statistical performance
     */
    public RosterPlayerDTO(int id, String name, String playerUrl, String rosterPosition,
                           String primaryPosition, PlayerStatDTO stat) {
        this.id = id;
        this.name = name;
        this.playerUrl = playerUrl;
        this.rosterPosition = rosterPosition;
        this.primaryPosition = primaryPosition;
        this.stat = stat;
    }

    /**
     * Retrieves the unique identifier of the player.
     * @return the player ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the player.
     * @param id the player ID to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Retrieves the full name of the player.
     * @return the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the full name of the player.
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the URL path identifier for the player's external data.
     * @return the player's URL slug
     */
    public String getPlayerUrl() {
        return playerUrl;
    }

    /**
     * Sets the URL path identifier for the player's external data.
     * @param playerUrl the URL slug to set
     */
    public void setPlayerUrl(String playerUrl) {
        this.playerUrl = playerUrl;
    }

    /**
     * Retrieves the player's current assignment in the fantasy roster.
     * @return the roster position (e.g., "BENCH", "SF")
     */
    public String getRosterPosition() {
        return rosterPosition;
    }

    /**
     * Sets the player's current assignment in the fantasy roster.
     * @param rosterPosition the roster position to set
     */
    public void setRosterPosition(String rosterPosition) {
        this.rosterPosition = rosterPosition;
    }

    /**
     * Retrieves the player's actual professional basketball position.
     * @return the primary position
     */
    public String getPrimaryPosition() {
        return primaryPosition;
    }

    /**
     * Sets the player's actual professional basketball position.
     * @param primaryPosition the primary position to set
     */
    public void setPrimaryPosition(String primaryPosition) {
        this.primaryPosition = primaryPosition;
    }

    /**
     * Retrieves the statistical performance data associated with this player.
     * @return the {@link PlayerStatDTO} object
     */
    public PlayerStatDTO getStat() {
        return stat;
    }

    /**
     * Associates statistical performance data with this player.
     * @param stat the statistical data to set
     */
    public void setStat(PlayerStatDTO stat) {
        this.stat = stat;
    }
}