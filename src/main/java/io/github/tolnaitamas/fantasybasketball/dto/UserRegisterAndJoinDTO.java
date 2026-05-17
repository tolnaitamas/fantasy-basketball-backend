package io.github.tolnaitamas.fantasybasketball.dto;

/**
 * Data Transfer Object used for the simultaneous registration of a new user
 * and their entry into an existing fantasy league.
 * This class captures the user's credentials, the name of the team they wish
 * to create, and the invite code required to access the target league.
 */
public class UserRegisterAndJoinDTO {
    private String username;
    private String password;
    private String teamName;
    private String inviteCode;

    /**
     * Retrieves the username for the new user account.
     * @return the requested username
     */
    public String getUsername() { return username; }

    /**
     * Sets the username for the new user account.
     * @param username the username to set
     */
    public void setUsername(String username) { this.username = username; }

    /**
     * Retrieves the plain-text password for the new user account.
     * @return the user's password
     */
    public String getPassword() { return password; }

    /**
     * Sets the plain-text password for the new user account.
     * @param password the password to set
     */
    public void setPassword(String password) { this.password = password; }

    /**
     * Retrieves the name of the fantasy team to be created upon joining the league.
     * @return the team name
     */
    public String getTeamName() { return teamName; }

    /**
     * Sets the name of the fantasy team to be created upon joining the league.
     * @param teamName the team name to set
     */
    public void setTeamName(String teamName) { this.teamName = teamName; }

    /**
     * Retrieves the invite code used to identify and join an existing league.
     * @return the league invite code
     */
    public String getInviteCode() { return inviteCode; }

    /**
     * Sets the invite code used to identify and join an existing league.
     * @param inviteCode the invite code to set
     */
    public void setInviteCode(String inviteCode) { this.inviteCode = inviteCode; }
}