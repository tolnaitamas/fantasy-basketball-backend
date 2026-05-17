package io.github.tolnaitamas.fantasybasketball.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

/**
 * Entity class representing a real-world NBA player within the fantasy system.
 * This class maps to the "nba_players" table and stores core identity data,
 * professional positioning, and valuation for the draft process.
 */
@Entity
@Table(name="nba_players")
public class NbaPlayer {

    /** The unique identifier for the NBA player in the local database. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="player_id")
    private int id;

    /** The full legal name of the NBA player. */
    @Column(name="name", nullable = false)
    private String name;

    /** The player's natural or primary basketball position (e.g., PG, SG, SF, PF, C). */
    @Column(name="primary_position", nullable = false)
    private String primaryPosition;

    /** A unique URL slug or identifier used for fetching external data or images. */
    @Column(name="player_url", unique = true)
    private String playerUrl;

    /** The estimated or auction-based value of the player for the draft phase. */
    @Column(name="draft_value")
    private BigDecimal draftValue;

    /**
     * Default no-argument constructor required by JPA.
     */
    public NbaPlayer() {}

    /**
     * Retrieves the unique identifier of the NBA player.
     * @return the player ID
     */
    public int getId() { return id; }

    /**
     * Sets the unique identifier of the NBA player.
     * @param id the player ID to set
     */
    public void setId(int id) { this.id = id; }

    /**
     * Retrieves the full name of the player.
     * @return the player's name
     */
    public String getName() { return name; }

    /**
     * Sets the full name of the player.
     * @param name the name to set
     */
    public void setName(String name) { this.name = name; }

    /**
     * Retrieves the player's primary basketball position.
     * @return the primary position string
     */
    public String getPrimaryPosition() { return primaryPosition; }

    /**
     * Sets the player's primary basketball position.
     * @param primaryPosition the position string to set
     */
    public void setPrimaryPosition(String primaryPosition) { this.primaryPosition = primaryPosition; }

    /**
     * Retrieves the URL identifier/slug for the player's external profile.
     * @return the player's URL slug
     */
    public String getPlayerUrl() { return playerUrl; }

    /**
     * Sets the URL identifier/slug for the player's external profile.
     * @param playerUrl the URL slug to set
     */
    public void setPlayerUrl(String playerUrl) { this.playerUrl = playerUrl; }

    /**
     * Retrieves the assigned draft value of the player.
     * @return the draft value as {@link BigDecimal}
     */
    public BigDecimal getDraftValue() { return draftValue; }

    /**
     * Sets the draft value for the player.
     * @param draftValue the value to set
     */
    public void setDraftValue(BigDecimal draftValue) { this.draftValue = draftValue; }

    /**
     * Returns a string representation of the NbaPlayer entity.
     * @return a formatted string containing basic player details
     */
    @Override
    public String toString() {
        return "NbaPlayer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", primaryPosition='" + primaryPosition + '\'' +
                '}';
    }
}