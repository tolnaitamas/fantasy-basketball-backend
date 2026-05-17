package io.github.tolnaitamas.fantasybasketball.dto;

/**
 * Data Transfer Object sent back to the user after a profile update.
 * It contains a status message and a potentially refreshed JWT token,
 * which is necessary if the user's identity claims (like the username) have changed.
 */
public class ProfileUpdateResponseDTO {
    private String message;
    private String token;

    /**
     * Constructs a new ProfileUpdateResponseDTO with a status message and session token.
     *
     * @param message a descriptive string indicating the result of the update operation
     * @param token   the new or existing JWT authentication token
     */
    public ProfileUpdateResponseDTO(String message, String token) {
        this.message = message;
        this.token = token;
    }

    /**
     * Retrieves the status message indicating the outcome of the profile update.
     * @return the result message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Sets the status message for the profile update response.
     * @param message the message to set
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Retrieves the authentication token to be used for subsequent requests.
     * @return the JWT token
     */
    public String getToken() {
        return token;
    }

    /**
     * Sets the authentication token for the session.
     * @param token the JWT token to set
     */
    public void setToken(String token) {
        this.token = token;
    }
}