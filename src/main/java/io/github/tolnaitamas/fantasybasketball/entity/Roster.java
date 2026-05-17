package io.github.tolnaitamas.fantasybasketball.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

/**
 * Entity class representing a player's membership and position within a fantasy team's roster.
 * This class maps to the "rosters" table and acts as a link between a {@link Team}
 * and an {@link NbaPlayer}, specifying which lineup slot (e.g., "PG", "BENCH") the player occupies.
 */
@Entity
@Table(name="rosters")
public class Roster {

    /** The unique identifier for the roster entry. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="roster_id")
    private int id;

    /** The identifier of the team, mapped as read-only for field access. */
    @Column(name="team_id", insertable = false, updatable = false)
    private Integer teamId;

    /** The identifier of the NBA player, mapped as read-only for field access. */
    @Column(name="player_id", insertable = false, updatable = false)
    private Integer playerId;

    /** The {@link Team} entity that owns this roster slot. */
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name="team_id")
    @JsonIgnore
    private Team team;

    /** The {@link NbaPlayer} entity assigned to this roster slot. */
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name="player_id")
    @JsonIgnore
    private NbaPlayer player;

    /** The specific position or slot assigned to the player within the team (e.g., "SF", "BENCH"). */
    @Column(name="roster_position", nullable = false)
    private String rosterPosition;

    /**
     * Default no-argument constructor required by JPA.
     */
    public Roster() {}

    /**
     * Retrieves the identifier of the associated fantasy team.
     * @return the team ID
     */
    public Integer getTeamId() { return teamId; }

    /**
     * Retrieves the identifier of the associated NBA player.
     * @return the player ID
     */
    public Integer getPlayerId() { return playerId; }

    /**
     * Retrieves the unique identifier of the roster entry.
     * @return the roster entry ID
     */
    public int getId() { return id; }

    /**
     * Sets the unique identifier of the roster entry.
     * @param id the roster entry ID to set
     */
    public void setId(int id) { this.id = id; }

    /**
     * Retrieves the {@link Team} entity associated with this roster entry.
     * @return the fantasy team
     */
    public Team getTeam() { return team; }

    /**
     * Associates this roster entry with a specific {@link Team}.
     * @param team the team to set
     */
    public void setTeam(Team team) { this.team = team; }

    /**
     * Retrieves the {@link NbaPlayer} entity associated with this roster entry.
     * @return the NBA player
     */
    public NbaPlayer getPlayer() { return player; }

    /**
     * Associates an {@link NbaPlayer} with this roster entry.
     * @param player the NBA player to set
     */
    public void setPlayer(NbaPlayer player) { this.player = player; }

    /**
     * Retrieves the current lineup position assigned to the player in this roster.
     * @return the roster position string (e.g., "PG", "BENCH")
     */
    public String getRosterPosition() { return rosterPosition; }

    /**
     * Sets the lineup position for the player in this roster.
     * @param rosterPosition the position string to set
     */
    public void setRosterPosition(String rosterPosition) { this.rosterPosition = rosterPosition; }

    /**
     * Returns a string representation of the Roster entity.
     * @return a formatted string containing basic roster entry details
     */
    @Override
    public String toString() {
        return "Roster{" +
                "id=" + id +
                ", rosterPosition='" + rosterPosition + '\'' +
                '}';
    }
}