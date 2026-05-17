package io.github.tolnaitamas.fantasybasketball.dto;

import java.time.LocalDateTime;

/**
 * Data Transfer Object representing a message posted within a league's message board.
 * This class is used to transmit message content along with metadata about the author
 * and the time of posting for display on the client interface.
 */
public class LeagueMessageDTO {
    private int messageId;
    private int authorId;
    private String authorName;
    private String content;
    private LocalDateTime createdAt;

    /**
     * Constructs a new LeagueMessageDTO with the specified details.
     *
     * @param messageId  the unique identifier of the message
     * @param authorId   the unique identifier of the user who wrote the message
     * @param authorName the username of the message author
     * @param content    the text content of the message
     * @param createdAt  the timestamp indicating when the message was created
     */
    public LeagueMessageDTO(int messageId, int authorId, String authorName, String content, LocalDateTime createdAt) {
        this.messageId = messageId;
        this.authorId = authorId;
        this.authorName = authorName;
        this.content = content;
        this.createdAt = createdAt;
    }

    /**
     * Retrieves the unique identifier for the message.
     * @return the message ID
     */
    public int getMessageId() {
        return messageId;
    }

    /**
     * Sets the unique identifier for the message.
     * @param messageId the message ID to set
     */
    public void setMessageId(int messageId) {
        this.messageId = messageId;
    }

    /**
     * Retrieves the unique identifier of the message author.
     * @return the author's user ID
     */
    public int getAuthorId() {
        return authorId;
    }

    /**
     * Sets the unique identifier of the message author.
     * @param authorId the author ID to set
     */
    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }

    /**
     * Retrieves the username of the message author.
     * @return the author's name
     */
    public String getAuthorName() {
        return authorName;
    }

    /**
     * Sets the username of the message author.
     * @param authorName the author name to set
     */
    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    /**
     * Retrieves the text content of the message.
     * @return the message content
     */
    public String getContent() {
        return content;
    }

    /**
     * Sets the text content of the message.
     * @param content the message content to set
     */
    public void setContent(String content) {
        this.content = content;
    }

    /**
     * Retrieves the timestamp when the message was posted.
     * @return the creation date and time
     */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /**
     * Sets the timestamp for when the message was posted.
     * @param createdAt the creation date and time to set
     */
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}