package io.github.tolnaitamas.fantasybasketball.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * Entity class representing a user's fantasy basketball team within a specific league.
 * This class maps to the "teams" table and maintains the team's identity, performance
 * statistics (wins, losses, points), financial budget, and the current player roster.
 */
@Entity
@Table(name="teams")
public class Team {

    /** The unique identifier for the team record. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="team_id")
    private int id;

    /** The identifier of the league this team belongs to, mapped as read-only for field access. */
    @Column(name="league_id", insertable = false, updatable = false)
    private Integer leagueId;

    /** The identifier of the user who owns this team, mapped as read-only for field access. */
    @Column(name="owner_id", insertable = false, updatable = false)
    private Integer ownerId;

    /** The {@link League} entity that this team is participating in. */
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name="league_id")
    @JsonIgnore
    private League league;

    /** The {@link User} entity who manages and owns this team. */
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name="owner_id")
    @JsonIgnore
    private User owner;

    /** The display name of the fantasy team. */
    @Column(name="team_name", nullable = false)
    private String teamName;

    /** The remaining financial budget available for the team (e.g., for draft or transfers). */
    @Column(name="budget")
    private BigDecimal budget = BigDecimal.ZERO;

    /** Total number of head-to-head matchups won. */
    @Column(name="wins")
    private int wins;

    /** Total number of head-to-head matchups lost. */
    @Column(name="losses")
    private int losses;

    /** Fantasy points accumulated during the current scoring period (week). */
    @Column(name="weekly_fantasy_points")
    private BigDecimal weeklyFantasyPoints = BigDecimal.ZERO;

    /** Cumulative fantasy points accumulated throughout the entire season. */
    @Column(name="total_fantasy_points")
    private BigDecimal totalFantasyPoints = BigDecimal.ZERO;

    /** The list of {@link Roster} entries representing the players assigned to this team. */
    @OneToMany(mappedBy = "team", cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.DETACH, CascadeType.REFRESH})
    @JsonIgnore
    private List<Roster> roster;

    /**
     * Default no-argument constructor required by JPA.
     */
    public Team() {}

    /**
     * Constructs a new Team with a specified name.
     *
     * @param teamName the display name of the team
     */
    public Team(String teamName) {
        this.teamName = teamName;
    }

    /**
     * Retrieves the identifier of the associated league.
     * @return the league ID
     */
    public Integer getLeagueId() { return leagueId; }

    /**
     * Retrieves the identifier of the team owner.
     * @return the owner's user ID
     */
    public Integer getOwnerId() { return ownerId; }

    /**
     * Retrieves the unique identifier of the team.
     * @return the team ID
     */
    public int getId() { return id; }

    /**
     * Sets the unique identifier of the team.
     * @param id the team ID to set
     */
    public void setId(int id) { this.id = id; }

    /**
     * Retrieves the {@link League} associated with this team.
     * @return the league
     */
    public League getLeague() { return league; }

    /**
     * Associates this team with a specific {@link League}.
     * @param league the league to set
     */
    public void setLeague(League league) { this.league = league; }

    /**
     * Retrieves the {@link User} who owns this team.
     * @return the team owner
     */
    public User getOwner() { return owner; }

    /**
     * Associates this team with a specific {@link User} owner.
     * @param owner the user to set as owner
     */
    public void setOwner(User owner) { this.owner = owner; }

    /**
     * Retrieves the display name of the team.
     * @return the team name
     */
    public String getTeamName() { return teamName; }

    /**
     * Sets the display name of the team.
     * @param teamName the team name to set
     */
    public void setTeamName(String teamName) { this.teamName = teamName; }

    /**
     * Retrieves the current available budget for the team.
     * @return the budget amount
     */
    public BigDecimal getBudget() { return budget; }

    /**
     * Sets the available budget for the team.
     * @param budget the budget amount to set
     */
    public void setBudget(BigDecimal budget) { this.budget = budget; }

    /**
     * Retrieves the total number of wins.
     * @return number of wins
     */
    public int getWins() { return wins; }

    /**
     * Sets the total number of wins.
     * @param wins number of wins to set
     */
    public void setWins(int wins) { this.wins = wins; }

    /**
     * Retrieves the total number of losses.
     * @return number of losses
     */
    public int getLosses() { return losses; }

    /**
     * Sets the total number of losses.
     * @param losses number of losses to set
     */
    public void setLosses(int losses) { this.losses = losses; }

    /**
     * Retrieves the fantasy points earned in the current week.
     * @return the weekly points
     */
    public BigDecimal getWeeklyFantasyPoints() { return weeklyFantasyPoints; }

    /**
     * Sets the fantasy points earned in the current week.
     * @param weeklyFantasyPoints the weekly points to set
     */
    public void setWeeklyFantasyPoints(BigDecimal weeklyFantasyPoints) { this.weeklyFantasyPoints = weeklyFantasyPoints; }

    /**
     * Retrieves the total cumulative fantasy points for the season.
     * @return the total season points
     */
    public BigDecimal getTotalFantasyPoints() { return totalFantasyPoints; }

    /**
     * Sets the total cumulative fantasy points for the season.
     * @param totalFantasyPoints the total points to set
     */
    public void setTotalFantasyPoints(BigDecimal totalFantasyPoints) { this.totalFantasyPoints = totalFantasyPoints; }

    /**
     * Retrieves the list of roster assignments for this team.
     * @return a list of {@link Roster} entities
     */
    public List<Roster> getRoster() { return roster; }

    /**
     * Sets the list of roster assignments for this team.
     * @param roster the list of {@link Roster} entries to set
     */
    public void setRoster(List<Roster> roster) { this.roster = roster; }

    /**
     * Returns a string representation of the Team entity.
     * @return a formatted string containing basic team performance data
     */
    @Override
    public String toString() {
        return "Team{" +
                "id=" + id +
                ", teamName='" + teamName + '\'' +
                ", wins=" + wins +
                ", losses=" + losses +
                '}';
    }
}