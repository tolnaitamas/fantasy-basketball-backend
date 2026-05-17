package io.github.tolnaitamas.fantasybasketball.dto;

/**
 * Data Transfer Object used to submit a draft selection.
 * This class encapsulates the necessary identifiers to process a player being
 * drafted by a specific user within a particular league.
 */
public class DraftPickRequest {
    private int leagueId;
    private int userId;
    private int playerId;

    /**
     * Constructs a new DraftPickRequest with all required identifiers.
     *
     * @param leagueId the unique identifier of the league where the draft is occurring
     * @param userId   the unique identifier of the user making the selection
     * @param playerId the unique identifier of the NBA player being drafted
     */
    public DraftPickRequest(int leagueId, int userId, int playerId) {
        this.leagueId = leagueId;
        this.userId = userId;
        this.playerId = playerId;
    }

    /**
     * Retrieves the identifier for the league.
     * @return the league ID
     */
    public int getLeagueId() {
        return leagueId;
    }

    /**
     * Sets the identifier for the league.
     * @param leagueId the league ID to set
     */
    public void setLeagueId(int leagueId) {
        this.leagueId = leagueId;
    }

    /**
     * Retrieves the identifier for the user making the draft pick.
     * @return the user ID
     */
    public int getUserId() {
        return userId;
    }

    /**
     * Sets the identifier for the user making the draft pick.
     * @param userId the user ID to set
     */
    public void setUserId(int userId) {
        this.userId = userId;
    }

    /**
     * Retrieves the identifier for the player being drafted.
     * @return the player ID
     */
    public int getPlayerId() {
        return playerId;
    }

    /**
     * Sets the identifier for the player being drafted.
     * @param playerId the player ID to set
     */
    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }
}