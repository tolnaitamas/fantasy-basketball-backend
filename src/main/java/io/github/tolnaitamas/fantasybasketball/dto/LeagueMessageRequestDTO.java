package io.github.tolnaitamas.fantasybasketball.dto;

/**
 * Data Transfer Object used for submitting a new message to a league's communication board.
 * This class encapsulates the target league, the identity of the author, and the
 * message text to be persisted.
 */
public class LeagueMessageRequestDTO {

    private int leagueId;
    private int authorId;
    private String content;

    /**
     * Constructs a new LeagueMessageRequestDTO with the necessary details to post a message.
     *
     * @param leagueId the unique identifier of the league where the message will be posted
     * @param authorId the unique identifier of the user creating the message
     * @param content  the text content of the message
     */
    public LeagueMessageRequestDTO(int leagueId, int authorId, String content) {
        this.leagueId = leagueId;
        this.authorId = authorId;
        this.content = content;
    }

    /**
     * Retrieves the identifier for the target league.
     * @return the league ID
     */
    public int getLeagueId() { return leagueId; }

    /**
     * Sets the identifier for the target league.
     * @param leagueId the league ID to set
     */
    public void setLeagueId(int leagueId) { this.leagueId = leagueId; }

    /**
     * Retrieves the identifier for the message author.
     * @return the author's user ID
     */
    public int getAuthorId() { return authorId; }

    /**
     * Sets the identifier for the message author.
     * @param authorId the author ID to set
     */
    public void setAuthorId(int authorId) { this.authorId = authorId; }

    /**
     * Retrieves the text content of the message.
     * @return the message content
     */
    public String getContent() { return content; }

    /**
     * Sets the text content of the message.
     * @param content the message content to set
     */
    public void setContent(String content) { this.content = content; }
}