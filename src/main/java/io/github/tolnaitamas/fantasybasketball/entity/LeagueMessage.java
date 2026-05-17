package io.github.tolnaitamas.fantasybasketball.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Entity class representing a message posted within a fantasy league's message board.
 * This class maps to the "league_messages" table and maintains relationships between
 * the message, the league it belongs to, and the user who authored it.
 */
@Entity
@Table(name="league_messages")
public class LeagueMessage {

    /** The unique identifier for the message record. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="message_id")
    private int id;

    /** The identifier of the league, mapped as read-only for field access. */
    @Column(name="league_id", insertable = false, updatable = false)
    private Integer leagueId;

    /** The identifier of the user author, mapped as read-only for field access. */
    @Column(name="author_id", insertable = false, updatable = false)
    private Integer authorId;

    /** The {@link League} entity in which this message was posted. */
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name="league_id")
    @JsonIgnore
    private League league;

    /** The {@link User} entity who wrote and posted the message. */
    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinColumn(name="author_id")
    @JsonIgnore
    private User author;

    /** The actual text content of the message. */
    @Column(name="content", nullable = false)
    private String content;

    /** The timestamp indicating when the message was persisted, managed by the database. */
    @Column(name="created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Default no-argument constructor required by JPA.
     */
    public LeagueMessage() {}

    /**
     * Retrieves the identifier of the associated league.
     * @return the league ID
     */
    public Integer getLeagueId() { return leagueId; }

    /**
     * Retrieves the identifier of the message author.
     * @return the author's user ID
     */
    public Integer getAuthorId() { return authorId; }

    /**
     * Retrieves the unique identifier of the message.
     * @return the message ID
     */
    public int getId() { return id; }

    /**
     * Sets the unique identifier of the message.
     * @param id the message ID to set
     */
    public void setId(int id) { this.id = id; }

    /**
     * Retrieves the {@link League} entity associated with this message.
     * @return the league
     */
    public League getLeague() { return league; }

    /**
     * Associates this message with a specific {@link League}.
     * @param league the league to set
     */
    public void setLeague(League league) { this.league = league; }

    /**
     * Retrieves the {@link User} entity who authored this message.
     * @return the author
     */
    public User getAuthor() { return author; }

    /**
     * Associates a {@link User} as the author of this message.
     * @param author the user to set as author
     */
    public void setAuthor(User author) { this.author = author; }

    /**
     * Retrieves the text content of the message.
     * @return the message content
     */
    public String getContent() { return content; }

    /**
     * Sets the text content for the message.
     * @param content the message content to set
     */
    public void setContent(String content) { this.content = content; }

    /**
     * Retrieves the timestamp of when the message was created.
     * @return the creation date and time
     */
    public LocalDateTime getCreatedAt() { return createdAt; }

    /**
     * Sets the creation timestamp for the message.
     * @param createdAt the date and time to set
     */
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    /**
     * Returns a string representation of the LeagueMessage entity.
     * @return a formatted string containing basic message details
     */
    @Override
    public String toString() {
        return "LeagueMessage{" +
                "id=" + id +
                ", content='" + content + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}