package io.github.tolnaitamas.fantasybasketball.dto;

import java.math.BigDecimal;

/**
 * Data Transfer Object sent to the client upon a successful login.
 * It encapsulates the authentication token along with a comprehensive snapshot of the
 * user's profile, their primary team, and the specific rules and settings of the
 * league they belong to.
 */
public class LoginResponseDTO {
    private String message;
    private String token;
    private int id;
    private String username;
    private String role;
    private int teamId;
    private String teamName;
    private BigDecimal budget;
    private int leagueId;
    private String leagueName;
    private String inviteCode;
    private String scoringType;
    private String draftType;
    private int creatorId;

    /**
     * Constructs a new LoginResponseDTO with the complete set of user and league data.
     *
     * @param message     a descriptive status message (e.g., "Login successful")
     * @param token       the JSON Web Token (JWT) used for subsequent authorized requests
     * @param id          the unique identifier of the authenticated user
     * @param username    the username of the user
     * @param role        the security role assigned to the user (e.g., ROLE_USER, ROLE_ADMIN)
     * @param teamId      the unique identifier of the user's team
     * @param teamName    the name of the user's team
     * @param budget      the current remaining budget for the user's team
     * @param leagueId    the unique identifier of the league the user is participating in
     * @param leagueName  the name of the league
     * @param inviteCode  the unique invite code for the league
     * @param scoringType the scoring system used by the league (e.g., POINTS, CATEGORIES)
     * @param draftType   the method used for drafting players (e.g., SNAKE, AUCTION)
     * @param creatorId   the identifier of the user who created the league
     */
    public LoginResponseDTO(String message, String token, int id, String username, String role,
                            int teamId, String teamName, BigDecimal budget, int leagueId, String leagueName,
                            String inviteCode, String scoringType, String draftType, int creatorId) {

        this.message = message;
        this.token = token;
        this.id = id;
        this.username = username;
        this.role = role;
        this.teamId = teamId;
        this.teamName = teamName;
        this.budget = budget;
        this.leagueId = leagueId;
        this.leagueName = leagueName;
        this.inviteCode = inviteCode;
        this.scoringType = scoringType;
        this.draftType = draftType;
        this.creatorId = creatorId;
    }

    /**
     * Retrieves the status message of the login response.
     * @return the message string
     */
    public String getMessage() {
        return message;
    }

    /**
     * Sets the status message for the login response.
     * @param message the message to set
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Retrieves the JWT authentication token for the session.
     * @return the token string
     */
    public String getToken() {
        return token;
    }

    /**
     * Sets the JWT authentication token for the session.
     * @param token the token to set
     */
    public void setToken(String token) {
        this.token = token;
    }

    /**
     * Retrieves the unique identifier of the user.
     * @return the user ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the user.
     * @param id the user ID to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Retrieves the username of the authenticated user.
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the username of the authenticated user.
     * @param username the username to set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Retrieves the security role assigned to the user.
     * @return the role string
     */
    public String getRole() {
        return role;
    }

    /**
     * Sets the security role for the user.
     * @param role the role to set
     */
    public void setRole(String role) {
        this.role = role;
    }

    /**
     * Retrieves the unique identifier of the user's fantasy team.
     * @return the team ID
     */
    public int getTeamId() {
        return teamId;
    }

    /**
     * Sets the unique identifier of the user's fantasy team.
     * @param teamId the team ID to set
     */
    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    /**
     * Retrieves the name of the user's fantasy team.
     * @return the team name
     */
    public String getTeamName() {
        return teamName;
    }

    /**
     * Sets the name of the user's fantasy team.
     * @param teamName the team name to set
     */
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    /**
     * Retrieves the current available budget for the team.
     * @return the budget amount
     */
    public BigDecimal getBudget() {
        return budget;
    }

    /**
     * Sets the available budget for the team.
     * @param budget the budget amount to set
     */
    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }

    /**
     * Retrieves the unique identifier of the league.
     * @return the league ID
     */
    public int getLeagueId() {
        return leagueId;
    }

    /**
     * Sets the unique identifier of the league.
     * @param leagueId the league ID to set
     */
    public void setLeagueId(int leagueId) {
        this.leagueId = leagueId;
    }

    /**
     * Retrieves the name of the fantasy league.
     * @return the league name
     */
    public String getLeagueName() {
        return leagueName;
    }

    /**
     * Sets the name of the fantasy league.
     * @param leagueName the league name to set
     */
    public void setLeagueName(String leagueName) {
        this.leagueName = leagueName;
    }

    /**
     * Retrieves the unique invite code required to join the league.
     * @return the invite code
     */
    public String getInviteCode() {
        return inviteCode;
    }

    /**
     * Sets the unique invite code for the league.
     * @param inviteCode the invite code to set
     */
    public void setInviteCode(String inviteCode) {
        this.inviteCode = inviteCode;
    }

    /**
     * Retrieves the type of scoring system used in the league.
     * @return the scoring type
     */
    public String getScoringType() {
        return scoringType;
    }

    /**
     * Sets the type of scoring system for the league.
     * @param scoringType the scoring type to set
     */
    public void setScoringType(String scoringType) {
        this.scoringType = scoringType;
    }

    /**
     * Retrieves the type of draft method used in the league.
     * @return the draft type
     */
    public String getDraftType() {
        return draftType;
    }

    /**
     * Sets the type of draft method for the league.
     * @param draftType the draft type to set
     */
    public void setDraftType(String draftType) {
        this.draftType = draftType;
    }

    /**
     * Retrieves the unique identifier of the user who created the league.
     * @return the creator's user ID
     */
    public int getCreatorId() {
        return creatorId;
    }

    /**
     * Sets the identifier for the league's creator.
     * @param creatorId the creator ID to set
     */
    public void setCreatorId(int creatorId) {
        this.creatorId = creatorId;
    }
}