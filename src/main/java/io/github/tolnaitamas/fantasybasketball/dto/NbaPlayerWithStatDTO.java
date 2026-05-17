package io.github.tolnaitamas.fantasybasketball.dto;

/**
 * Data Transfer Object that combines NBA player identity information with their
 * associated performance statistics.
 * This DTO is primarily used to display player cards or list items where both
 * personal details and calculated stats (like season averages or daily totals)
 * are required simultaneously.
 */
public class NbaPlayerWithStatDTO {
    private int playerId;
    private String name;
    private String playerUrl;
    private PlayerStatDTO stat;

    /**
     * Constructs a new NbaPlayerWithStatDTO with the specified player details and statistics.
     *
     * @param playerId  the unique identifier of the NBA player
     * @param name      the full name of the player
     * @param playerUrl the URL slug or identifier used for external statistics lookups
     * @param stat      a {@link PlayerStatDTO} object containing the player's performance data
     */
    public NbaPlayerWithStatDTO(int playerId, String name, String playerUrl, PlayerStatDTO stat) {
        this.playerId = playerId;
        this.name = name;
        this.playerUrl = playerUrl;
        this.stat = stat;
    }

    /**
     * Retrieves the unique identifier of the NBA player.
     * @return the player ID
     */
    public int getPlayerId() {
        return playerId;
    }

    /**
     * Sets the unique identifier of the NBA player.
     * @param playerId the player ID to set
     */
    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    /**
     * Retrieves the full name of the NBA player.
     * @return the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the full name of the NBA player.
     * @param name the player name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the URL path identifier for the player's profile or external data.
     * @return the player's URL slug
     */
    public String getPlayerUrl() {
        return playerUrl;
    }

    /**
     * Sets the URL path identifier for the player's profile.
     * @param playerUrl the URL slug to set
     */
    public void setPlayerUrl(String playerUrl) {
        this.playerUrl = playerUrl;
    }

    /**
     * Retrieves the statistical data object associated with this player.
     * @return the {@link PlayerStatDTO} containing performance metrics
     */
    public PlayerStatDTO getStat() {
        return stat;
    }

    /**
     * Associates a statistical data object with this player.
     * @param stat the {@link PlayerStatDTO} to set
     */
    public void setStat(PlayerStatDTO stat) {
        this.stat = stat;
    }
}