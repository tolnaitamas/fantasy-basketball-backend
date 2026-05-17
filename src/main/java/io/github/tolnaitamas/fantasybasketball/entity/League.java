package io.github.tolnaitamas.fantasybasketball.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

/**
 * Entity class representing a fantasy basketball league.
 * This class maps to the "leagues" table and serves as the primary container
 * for league-wide settings, team participants, and the relationship with the creator.
 */
@Entity
@Table(name="leagues")
public class League {

    /** The unique identifier for the league. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="league_id")
    private int id;

    /** The identifier of the user who created the league, mapped as read-only for field access. */
    @Column(name="creator_id", insertable = false, updatable = false)
    private Integer creatorId;

    /** The {@link User} entity representing the league's administrator/creator. */
    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name="creator_id")
    @JsonIgnore
    private User creator;

    /** The list of {@link Team} entities participating in this league. */
    @OneToMany(mappedBy = "league", cascade = {CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.DETACH, CascadeType.REFRESH, CascadeType.REMOVE})
    @JsonIgnore
    private List<Team> teams;

    /** The unique display name of the league. */
    @Column(name="league_name", unique = true, nullable = false)
    private String leagueName;

    /** The unique alphanumeric code used by users to join this league. */
    @Column(name="invite_code", unique = true, nullable = false)
    private String inviteCode;

    /** The maximum number of teams permitted to join the league. Defaults to 10. */
    @Column(name="max_teams")
    private int maxTeams = 10;

    /** The scoring methodology used (e.g., "POINTS" or "CATEGORIES"). */
    @Column(name="scoring_type", nullable = false)
    private String scoringType;

    /** The draft procedure used (e.g., "SNAKE" or "AUCTION"). */
    @Column(name="draft_type", nullable = false)
    private String draftType;

    /**
     * Default no-argument constructor required by JPA.
     */
    public League() {}

    /**
     * Constructs a new League with essential configuration details.
     *
     * @param leagueName  the display name of the league
     * @param inviteCode  the unique access code for joining
     * @param scoringType the chosen scoring system
     * @param draftType   the chosen draft method
     */
    public League(String leagueName, String inviteCode, String scoringType, String draftType) {
        this.leagueName = leagueName;
        this.inviteCode = inviteCode;
        this.scoringType = scoringType;
        this.draftType = draftType;
    }

    /**
     * Retrieves the identifier of the league creator.
     * @return the creator's user ID
     */
    public Integer getCreatorId() { return creatorId; }

    /**
     * Retrieves the unique identifier of the league.
     * @return the league ID
     */
    public int getId() { return id; }

    /**
     * Sets the unique identifier of the league.
     * @param id the league ID to set
     */
    public void setId(int id) { this.id = id; }

    /**
     * Retrieves the display name of the league.
     * @return the league name
     */
    public String getLeagueName() { return leagueName; }

    /**
     * Sets the display name of the league.
     * @param leagueName the league name to set
     */
    public void setLeagueName(String leagueName) { this.leagueName = leagueName; }

    /**
     * Retrieves the invite code for the league.
     * @return the invite code string
     */
    public String getInviteCode() { return inviteCode; }

    /**
     * Sets the invite code for the league.
     * @param inviteCode the invite code string to set
     */
    public void setInviteCode(String inviteCode) { this.inviteCode = inviteCode; }

    /**
     * Retrieves the maximum team capacity of the league.
     * @return the maximum number of teams
     */
    public int getMaxTeams() { return maxTeams; }

    /**
     * Sets the maximum team capacity of the league.
     * @param maxTeams the maximum number of teams to set
     */
    public void setMaxTeams(int maxTeams) { this.maxTeams = maxTeams; }

    /**
     * Retrieves the league's scoring system type.
     * @return the scoring type
     */
    public String getScoringType() { return scoringType; }

    /**
     * Sets the league's scoring system type.
     * @param scoringType the scoring type to set
     */
    public void setScoringType(String scoringType) { this.scoringType = scoringType; }

    /**
     * Retrieves the league's draft procedure type.
     * @return the draft type
     */
    public String getDraftType() { return draftType; }

    /**
     * Sets the league's draft procedure type.
     * @param draftType the draft type to set
     */
    public void setDraftType(String draftType) { this.draftType = draftType; }

    /**
     * Retrieves the {@link User} entity who created the league.
     * @return the league creator
     */
    public User getCreator() { return creator; }

    /**
     * Associates a {@link User} as the creator of the league.
     * @param creator the user to set as creator
     */
    public void setCreator(User creator) { this.creator = creator; }

    /**
     * Retrieves the list of teams currently in the league.
     * @return a list of {@link Team} entities
     */
    public List<Team> getTeams() { return teams; }

    /**
     * Sets the list of teams participating in the league.
     * @param teams the list of {@link Team} entities to set
     */
    public void setTeams(List<Team> teams) { this.teams = teams; }

    /**
     * Returns a string representation of the League entity.
     * @return a formatted string containing basic league details
     */
    @Override
    public String toString() {
        return "League{" +
                "id=" + id +
                ", leagueName='" + leagueName + '\'' +
                ", inviteCode='" + inviteCode + '\'' +
                '}';
    }
}