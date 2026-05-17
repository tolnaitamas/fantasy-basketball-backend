package io.github.tolnaitamas.fantasybasketball.dto;

/**
 * Data Transfer Object used to capture user credentials during the authentication process.
 * This class specifically carries the username and password from the login form
 * to the security service for validation.
 */
public class UserLoginDTO {
    private String username;
    private String password;

    /**
     * Retrieves the username provided for the login attempt.
     * @return the username string
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the username for the login attempt.
     * @param username the username string to be validated
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Retrieves the plain-text password provided for the login attempt.
     * @return the password string
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the password for the login attempt.
     * @param password the password string to be validated against the stored hash
     */
    public void setPassword(String password) {
        this.password = password;
    }
}