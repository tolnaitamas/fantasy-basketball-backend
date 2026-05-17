package io.github.tolnaitamas.fantasybasketball.entity;

import jakarta.persistence.*;

/**
 * Entity class representing a single selection made during a fantasy draft.
 * This class maps to the "draft_picks" table and tracks which player was
 * selected by which team and user, at what specific point in the draft sequence.
 */
@Entity
@Table(name="draft_picks")
public class DraftPick {

    /** The unique identifier for the draft pick record. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="pick_id")
    private int id;

    /** The unique identifier of the league where the draft is taking place. */
    @Column(name="league_id", nullable = false)
    private int leagueId;

    /** The unique identifier of the fantasy team making the selection. */
    @Column(name="team_id", nullable = false)
    private int teamId;

    /** The unique identifier of the user (manager) who made the pick. */
    @Column(name="user_id", nullable = false)
    private int userId;

    /** The sequential number of the pick within the overall draft (e.g., 1st overall, 15th overall). */
    @Column(name="pick_number", nullable = false)
    private int pickNumber;

    /** The unique identifier of the NBA player selected; may be null if the slot is not yet filled. */
    @Column(name="player_id")
    private Integer playerId;

    /**
     * Default no-argument constructor required by JPA.
     */
    public DraftPick() {}

    /**
     * Retrieves the unique identifier for this draft pick record.
     * @return the pick ID
     */
    public int getId() { return id; }

    /**
     * Sets the unique identifier for this draft pick record.
     * @param id the pick ID to set
     */
    public void setId(int id) { this.id = id; }

    /**
     * Retrieves the identifier of the league associated with this pick.
     * @return the league ID
     */
    public int getLeagueId() { return leagueId; }

    /**
     * Sets the identifier of the league associated with this pick.
     * @param leagueId the league ID to set
     */
    public void setLeagueId(int leagueId) { this.leagueId = leagueId; }

    /**
     * Retrieves the identifier of the team that made the selection.
     * @return the team ID
     */
    public int getTeamId() { return teamId; }

    /**
     * Sets the identifier of the team making the selection.
     * @param teamId the team ID to set
     */
    public void setTeamId(int teamId) { this.teamId = teamId; }

    /**
     * Retrieves the identifier of the user who performed the pick.
     * @return the user ID
     */
    public int getUserId() { return userId; }

    /**
     * Sets the identifier of the user performing the pick.
     * @param userId the user ID to set
     */
    public void setUserId(int userId) { this.userId = userId; }

    /**
     * Retrieves the overall sequence number of the pick in the draft.
     * @return the pick number
     */
    public int getPickNumber() { return pickNumber; }

    /**
     * Sets the overall sequence number of the pick in the draft.
     * @param pickNumber the pick number to set
     */
    public void setPickNumber(int pickNumber) { this.pickNumber = pickNumber; }

    /**
     * Retrieves the identifier of the NBA player chosen in this pick.
     * @return the player ID, or null if unassigned
     */
    public Integer getPlayerId() { return playerId; }

    /**
     * Sets the identifier of the NBA player chosen in this pick.
     * @param playerId the player ID to set
     */
    public void setPlayerId(Integer playerId) { this.playerId = playerId; }
}