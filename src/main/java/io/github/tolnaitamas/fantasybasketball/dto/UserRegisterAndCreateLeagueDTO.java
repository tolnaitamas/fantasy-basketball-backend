package io.github.tolnaitamas.fantasybasketball.dto;

/**
 * Data Transfer Object used for the simultaneous registration of a new user,
 * the creation of a new fantasy league, and the initialization of the creator's team.
 * This class encapsulates all necessary credentials and configuration settings
 * for an atomic setup process.
 */
public class UserRegisterAndCreateLeagueDTO {
    private String username;
    private String password;

    private String leagueName;
    private String inviteCode;
    private int maxTeams;
    private String scoringType;
    private String draftType;

    private String teamName;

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
     * Retrieves the name of the fantasy league to be created.
     * @return the league name
     */
    public String getLeagueName() { return leagueName; }

    /**
     * Sets the name of the fantasy league to be created.
     * @param leagueName the league name to set
     */
    public void setLeagueName(String leagueName) { this.leagueName = leagueName; }

    /**
     * Retrieves the unique invite code to be assigned to the new league.
     * @return the league invite code
     */
    public String getInviteCode() { return inviteCode; }

    /**
     * Sets the unique invite code for the new league.
     * @param inviteCode the invite code to set
     */
    public void setInviteCode(String inviteCode) { this.inviteCode = inviteCode; }

    /**
     * Retrieves the maximum number of teams allowed in the league.
     * @return the team limit
     */
    public int getMaxTeams() { return maxTeams; }

    /**
     * Sets the maximum number of teams allowed in the league.
     * @param maxTeams the team limit to set
     */
    public void setMaxTeams(int maxTeams) { this.maxTeams = maxTeams; }

    /**
     * Retrieves the scoring system type selected for the league.
     * @return the scoring type (e.g., "POINTS", "CATEGORIES")
     */
    public String getScoringType() { return scoringType; }

    /**
     * Sets the scoring system type for the league.
     * @param scoringType the scoring type to set
     */
    public void setScoringType(String scoringType) { this.scoringType = scoringType; }

    /**
     * Retrieves the draft method selected for the league.
     * @return the draft type (e.g., "SNAKE", "AUCTION")
     */
    public String getDraftType() { return draftType; }

    /**
     * Sets the draft method for the league.
     * @param draftType the draft type to set
     */
    public void setDraftType(String draftType) { this.draftType = draftType; }

    /**
     * Retrieves the name of the first team to be created for the league owner.
     * @return the owner's team name
     */
    public String getTeamName() { return teamName; }

    /**
     * Sets the name of the first team to be created for the league owner.
     * @param teamName the team name to set
     */
    public void setTeamName(String teamName) { this.teamName = teamName; }
}