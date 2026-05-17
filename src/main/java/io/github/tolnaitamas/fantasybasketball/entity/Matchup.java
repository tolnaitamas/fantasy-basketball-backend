package io.github.tolnaitamas.fantasybasketball.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;

/**
 * Entity class representing a head-to-head matchup between two fantasy teams.
 * This class maps to the "matchups" table and tracks the performance and
 * results for a specific week in the league schedule.
 */
@Entity
@Table(name="matchups")
public class Matchup {

    /** The unique identifier for the matchup record. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="matchup_id")
    private int id;

    /** The identifier of the league, mapped as read-only for field access. */
    @Column(name="league_id", insertable = false, updatable = false)
    private Integer leagueId;

    /** The identifier of the first competing team, mapped as read-only for field access. */
    @Column(name="team1_id", insertable = false, updatable = false)
    private Integer team1Id;

    /** The identifier of the second competing team, mapped as read-only for field access. */
    @Column(name="team2_id", insertable = false, updatable = false)
    private Integer team2Id;

    /** The identifier of the winning team, mapped as read-only for field access. */
    @Column(name="winner_team_id", insertable = false, updatable = false)
    private Integer winnerTeamId;

    /** The {@link League} entity in which this matchup takes place. */
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name="league_id")
    @JsonIgnore
    private League league;

    /** The {@link Team} entity representing the first (home) competitor. */
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name="team1_id")
    @JsonIgnore
    private Team team1;

    /** The {@link Team} entity representing the second (away) competitor. */
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name="team2_id")
    @JsonIgnore
    private Team team2;

    /** The {@link Team} entity representing the winner of the matchup. */
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name="winner_team_id")
    @JsonIgnore
    private Team winnerTeam;

    /** The specific week number in the season schedule for this matchup. */
    @Column(name="week_number", nullable = false)
    private int weekNumber;

    /** The total points scored by the first team during the specified week. */
    @Column(name="team1_score")
    private BigDecimal team1Score;

    /** The total points scored by the second team during the specified week. */
    @Column(name="team2_score")
    private BigDecimal team2Score;

    /**
     * Default no-argument constructor required by JPA.
     */
    public Matchup() {}

    /**
     * Retrieves the identifier of the associated league.
     * @return the league ID
     */
    public Integer getLeagueId() { return leagueId; }

    /**
     * Retrieves the identifier of the first team.
     * @return the team1 ID
     */
    public Integer getTeam1Id() { return team1Id; }

    /**
     * Retrieves the identifier of the second team.
     * @return the team2 ID
     */
    public Integer getTeam2Id() { return team2Id; }

    /**
     * Retrieves the identifier of the winning team.
     * @return the winner's team ID
     */
    public Integer getWinnerTeamId() { return winnerTeamId; }

    /**
     * Retrieves the unique identifier of the matchup.
     * @return the matchup ID
     */
    public int getId() { return id; }

    /**
     * Sets the unique identifier of the matchup.
     * @param id the matchup ID to set
     */
    public void setId(int id) { this.id = id; }

    /**
     * Retrieves the {@link League} associated with this matchup.
     * @return the league
     */
    public League getLeague() { return league; }

    /**
     * Associates this matchup with a specific {@link League}.
     * @param league the league to set
     */
    public void setLeague(League league) { this.league = league; }

    /**
     * Retrieves the week number for this matchup.
     * @return the week number
     */
    public int getWeekNumber() { return weekNumber; }

    /**
     * Sets the week number for this matchup.
     * @param weekNumber the week number to set
     */
    public void setWeekNumber(int weekNumber) { this.weekNumber = weekNumber; }

    /**
     * Retrieves the first competing {@link Team}.
     * @return the first team
     */
    public Team getTeam1() { return team1; }

    /**
     * Sets the first competing {@link Team}.
     * @param team1 the first team to set
     */
    public void setTeam1(Team team1) { this.team1 = team1; }

    /**
     * Retrieves the second competing {@link Team}.
     * @return the second team
     */
    public Team getTeam2() { return team2; }

    /**
     * Sets the second competing {@link Team}.
     * @param team2 the second team to set
     */
    public void setTeam2(Team team2) { this.team2 = team2; }

    /**
     * Retrieves the score achieved by the first team.
     * @return the team1 score
     */
    public BigDecimal getTeam1Score() { return team1Score; }

    /**
     * Sets the score for the first team.
     * @param team1Score the score to set
     */
    public void setTeam1Score(BigDecimal team1Score) { this.team1Score = team1Score; }

    /**
     * Retrieves the score achieved by the second team.
     * @return the team2 score
     */
    public BigDecimal getTeam2Score() { return team2Score; }

    /**
     * Sets the score for the second team.
     * @param team2Score the score to set
     */
    public void setTeam2Score(BigDecimal team2Score) { this.team2Score = team2Score; }

    /**
     * Retrieves the {@link Team} that won this matchup.
     * @return the winning team
     */
    public Team getWinnerTeam() { return winnerTeam; }

    /**
     * Sets the {@link Team} that won this matchup.
     * @param winnerTeam the winning team to set
     */
    public void setWinnerTeam(Team winnerTeam) { this.winnerTeam = winnerTeam; }

    /**
     * Returns a string representation of the Matchup entity.
     * @return a formatted string containing matchup results and week info
     */
    @Override
    public String toString() {
        return "Matchup{" +
                "id=" + id +
                ", weekNumber=" + weekNumber +
                ", team1Score=" + team1Score +
                ", team2Score=" + team2Score +
                '}';
    }
}