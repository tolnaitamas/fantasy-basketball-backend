package io.github.tolnaitamas.fantasybasketball.dto;

/**
 * Data Transfer Object representing an active player in a team's lineup.
 * This DTO is used to transmit essential player information for display
 * in active roster views, such as the starting five.
 */
public class ActivePlayerDTO {
    private int id;
    private String name;
    private String playerUrl;
    private String position;

    /**
     * Constructs a new ActivePlayerDTO with the specified details.
     *
     * @param id        the unique identifier of the NBA player
     * @param name      the full name of the player
     * @param playerUrl the URL slug or identifier used for external statistics lookups
     * @param position  the current roster position assigned to the player (e.g., PG, SG, SF)
     */
    public ActivePlayerDTO(int id, String name, String playerUrl, String position) {
        this.id = id;
        this.name = name;
        this.playerUrl = playerUrl;
        this.position = position;
    }

    /**
     * Retrieves the player's unique identifier.
     * @return the player ID
     */
    public int getId() { return id; }

    /**
     * Sets the player's unique identifier.
     * @param id the player ID to set
     */
    public void setId(int id) { this.id = id; }

    /**
     * Retrieves the player's full name.
     * @return the name of the player
     */
    public String getName() { return name; }

    /**
     * Sets the player's full name.
     * @param name the player name to set
     */
    public void setName(String name) { this.name = name; }

    /**
     * Retrieves the URL path used to access the player's external profiles or statistics.
     * @return the player's URL slug
     */
    public String getPlayerUrl() { return playerUrl; }

    /**
     * Sets the URL path for the player's external profiles.
     * @param playerUrl the URL slug to set
     */
    public void setPlayerUrl(String playerUrl) { this.playerUrl = playerUrl; }

    /**
     * Retrieves the player's assigned position in the lineup.
     * @return the position string
     */
    public String getPosition() { return position; }

    /**
     * Sets the player's assigned position in the lineup.
     * @param position the position to set (e.g., PG, BENCH)
     */
    public void setPosition(String position) { this.position = position; }
}