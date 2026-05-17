package io.github.tolnaitamas.fantasybasketball.dto;

/**
 * Data Transfer Object used for updating a user's account information.
 * This class encapsulates the requested changes for the user's identity (username)
 * and authentication credentials (password).
 */
public class UserUpdateProfileDTO {
    private String newUsername;
    private String newPassword;

    /**
     * Retrieves the new username requested by the user.
     * @return the proposed new username
     */
    public String getNewUsername() {
        return newUsername;
    }

    /**
     * Sets the new username for the user's account.
     * @param newUsername the new username string to be applied
     */
    public void setNewUsername(String newUsername) {
        this.newUsername = newUsername;
    }

    /**
     * Retrieves the new plain-text password provided for the account update.
     * @return the new password string
     */
    public String getNewPassword() {
        return newPassword;
    }

    /**
     * Sets the new password for the user's account.
     * This value is typically hashed before being persisted to the database.
     * @param newPassword the new password string to be set
     */
    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
}