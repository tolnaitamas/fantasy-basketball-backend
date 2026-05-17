package io.github.tolnaitamas.fantasybasketball.dto;

import java.math.BigDecimal;

/**
 * Data Transfer Object providing a high-level summary of a matchup between two teams.
 * This class is used to display head-to-head results, current scores, and
 * winner information for a specific week in the fantasy schedule.
 */
public class MatchupSummaryDTO {
    private int matchupId;
    private int weekNumber;
    private String team1Name;
    private String team2Name;
    private BigDecimal team1Score;
    private BigDecimal team2Score;
    private Integer winnerTeamId;

    /**
     * Constructs a new MatchupSummaryDTO with the specified details.
     *
     * @param matchupId    the unique identifier of the matchup
     * @param weekNumber   the schedule week during which the matchup takes place
     * @param team1Name    the name of the first competing team
     * @param team2Name    the name of the second competing team
     * @param team1Score   the total points accumulated by the first team
     * @param team2Score   the total points accumulated by the second team
     * @param winnerTeamId the ID of the winning team, or null if the matchup is ongoing or tied
     */
    public MatchupSummaryDTO(int matchupId, int weekNumber, String team1Name, String team2Name,
                             BigDecimal team1Score, BigDecimal team2Score, Integer winnerTeamId) {
        this.matchupId = matchupId;
        this.weekNumber = weekNumber;
        this.team1Name = team1Name;
        this.team2Name = team2Name;
        this.team1Score = team1Score;
        this.team2Score = team2Score;
        this.winnerTeamId = winnerTeamId;
    }

    /**
     * Retrieves the unique identifier of the matchup.
     * @return the matchup ID
     */
    public int getMatchupId() {
        return matchupId;
    }

    /**
     * Sets the unique identifier of the matchup.
     * @param matchupId the matchup ID to set
     */
    public void setMatchupId(int matchupId) {
        this.matchupId = matchupId;
    }

    /**
     * Retrieves the week number for this matchup.
     * @return the week number
     */
    public int getWeekNumber() {
        return weekNumber;
    }

    /**
     * Sets the week number for this matchup.
     * @param weekNumber the week number to set
     */
    public void setWeekNumber(int weekNumber) {
        this.weekNumber = weekNumber;
    }

    /**
     * Retrieves the name of the first team in the matchup.
     * @return the name of team 1
     */
    public String getTeam1Name() {
        return team1Name;
    }

    /**
     * Sets the name of the first team in the matchup.
     * @param team1Name the team name to set
     */
    public void setTeam1Name(String team1Name) {
        this.team1Name = team1Name;
    }

    /**
     * Retrieves the name of the second team in the matchup.
     * @return the name of team 2
     */
    public String getTeam2Name() {
        return team2Name;
    }

    /**
     * Sets the name of the second team in the matchup.
     * @param team2Name the team name to set
     */
    public void setTeam2Name(String team2Name) {
        this.team2Name = team2Name;
    }

    /**
     * Retrieves the current total score for the first team.
     * @return the score for team 1
     */
    public BigDecimal getTeam1Score() {
        return team1Score;
    }

    /**
     * Sets the current total score for the first team.
     * @param team1Score the score to set
     */
    public void setTeam1Score(BigDecimal team1Score) {
        this.team1Score = team1Score;
    }

    /**
     * Retrieves the current total score for the second team.
     * @return the score for team 2
     */
    public BigDecimal getTeam2Score() {
        return team2Score;
    }

    /**
     * Sets the current total score for the second team.
     * @param team2Score the score to set
     */
    public void setTeam2Score(BigDecimal team2Score) {
        this.team2Score = team2Score;
    }

    /**
     * Retrieves the unique identifier of the winning team.
     * @return the winner's team ID, or null if not yet determined
     */
    public Integer getWinnerTeamId() {
        return winnerTeamId;
    }

    /**
     * Sets the unique identifier of the winning team.
     * @param winnerTeamId the winner's team ID to set
     */
    public void setWinnerTeamId(Integer winnerTeamId) {
        this.winnerTeamId = winnerTeamId;
    }
}