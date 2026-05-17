package io.github.tolnaitamas.fantasybasketball.dto;

import java.math.BigDecimal;

/**
 * Data Transfer Object providing a summary of a fantasy team's performance and identity.
 * This class is typically used for league standings, leaderboards, or general
 * team overviews where win/loss records and fantasy point totals are displayed.
 */
public class TeamSummaryDTO {
    private int teamId;
    private String teamName;
    private String username;
    private int wins;
    private int losses;
    private BigDecimal weeklyFantasyPoints;
    private BigDecimal totalFantasyPoints;

    /**
     * Constructs a new TeamSummaryDTO with comprehensive team identity and performance data.
     *
     * @param teamId              the unique identifier of the fantasy team
     * @param teamName            the display name of the team
     * @param username            the username of the team owner
     * @param wins                the total number of matchups won
     * @param losses              the total number of matchups lost
     * @param weeklyFantasyPoints the fantasy points accumulated during the current week
     * @param totalFantasyPoints  the cumulative fantasy points for the entire season
     */
    public TeamSummaryDTO( int teamId, String teamName, String username, int wins, int losses,
                           BigDecimal weeklyFantasyPoints, BigDecimal totalFantasyPoints) {
        this.teamName = teamName;
        this.username = username;
        this.wins = wins;
        this.losses = losses;
        this.weeklyFantasyPoints = weeklyFantasyPoints;
        this.totalFantasyPoints = totalFantasyPoints;
        this.teamId = teamId;
    }

    /**
     * Retrieves the unique identifier of the fantasy team.
     * @return the team ID
     */
    public int getTeamId() {
        return teamId;
    }

    /**
     * Sets the unique identifier of the fantasy team.
     * @param teamId the team ID to set
     */
    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    /**
     * Retrieves the display name of the fantasy team.
     * @return the team name
     */
    public String getTeamName() {
        return teamName;
    }

    /**
     * Sets the display name of the fantasy team.
     * @param teamName the team name to set
     */
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    /**
     * Retrieves the username of the team owner.
     * @return the owner's username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the username of the team owner.
     * @param username the owner's username to set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Retrieves the total number of wins recorded by the team.
     * @return the number of wins
     */
    public int getWins() {
        return wins;
    }

    /**
     * Sets the total number of wins recorded by the team.
     * @param wins the number of wins to set
     */
    public void setWins(int wins) {
        this.wins = wins;
    }

    /**
     * Retrieves the total number of losses recorded by the team.
     * @return the number of losses
     */
    public int getLosses() {
        return losses;
    }

    /**
     * Sets the total number of losses recorded by the team.
     * @param losses the number of losses to set
     */
    public void setLosses(int losses) {
        this.losses = losses;
    }

    /**
     * Retrieves the fantasy points earned by the team in the current week.
     * @return the weekly fantasy points
     */
    public BigDecimal getWeeklyFantasyPoints() {
        return weeklyFantasyPoints;
    }

    /**
     * Sets the fantasy points earned by the team in the current week.
     * @param weeklyFantasyPoints the weekly points to set
     */
    public void setWeeklyFantasyPoints(BigDecimal weeklyFantasyPoints) {
        this.weeklyFantasyPoints = weeklyFantasyPoints;
    }

    /**
     * Retrieves the total cumulative fantasy points earned over the season.
     * @return the total fantasy points
     */
    public BigDecimal getTotalFantasyPoints() {
        return totalFantasyPoints;
    }

    /**
     * Sets the total cumulative fantasy points earned over the season.
     * @param totalFantasyPoints the total points to set
     */
    public void setTotalFantasyPoints(BigDecimal totalFantasyPoints) {
        this.totalFantasyPoints = totalFantasyPoints;
    }
}