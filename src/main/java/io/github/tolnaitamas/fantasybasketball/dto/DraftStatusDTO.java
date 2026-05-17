package io.github.tolnaitamas.fantasybasketball.dto;

/**
 * Data Transfer Object representing the current state of a fantasy draft.
 * This class provides real-time information regarding whose turn it is to pick,
 * the current progress of the draft, and whether the draft process has concluded.
 */
public class DraftStatusDTO {
    private Integer currentTurnUserId;
    private Integer currentTurnTeamId;
    private int pickNumber;
    private boolean isFinished;

    /**
     * Default constructor for creating an empty DraftStatusDTO.
     */
    public DraftStatusDTO() {
    }

    /**
     * Retrieves the unique identifier of the user who is currently on the clock.
     * @return the user ID of the current drafter, or null if the draft is not active
     */
    public Integer getCurrentTurnUserId() {
        return currentTurnUserId;
    }

    /**
     * Sets the unique identifier of the user who is currently on the clock.
     * @param currentTurnUserId the user ID to set
     */
    public void setCurrentTurnUserId(Integer currentTurnUserId) {
        this.currentTurnUserId = currentTurnUserId;
    }

    /**
     * Retrieves the unique identifier of the team currently making a selection.
     * @return the team ID of the current drafter, or null if the draft is not active
     */
    public Integer getCurrentTurnTeamId() {
        return currentTurnTeamId;
    }

    /**
     * Sets the unique identifier of the team currently making a selection.
     * @param currentTurnTeamId the team ID to set
     */
    public void setCurrentTurnTeamId(Integer currentTurnTeamId) {
        this.currentTurnTeamId = currentTurnTeamId;
    }

    /**
     * Retrieves the overall pick number currently being processed.
     * @return the current pick number (e.g., 1 for the first overall pick)
     */
    public int getPickNumber() {
        return pickNumber;
    }

    /**
     * Sets the overall pick number currently being processed.
     * @param pickNumber the pick number to set
     */
    public void setPickNumber(int pickNumber) {
        this.pickNumber = pickNumber;
    }

    /**
     * Checks whether the draft has reached its conclusion.
     * @return true if all draft slots have been filled, false otherwise
     */
    public boolean isFinished() {
        return isFinished;
    }

    /**
     * Sets the completion status of the draft.
     * @param finished the completion status to set
     */
    public void setFinished(boolean finished) {
        isFinished = finished;
    }
}