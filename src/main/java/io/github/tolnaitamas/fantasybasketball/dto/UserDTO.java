package io.github.tolnaitamas.fantasybasketball.dto;

import io.github.tolnaitamas.fantasybasketball.entity.User;

/**
 * Data Transfer Object representing a user's basic profile and security information.
 * This class is used to share non-sensitive user data across different layers of the
 * application or with the frontend, excluding credentials like passwords.
 */
public class UserDTO {
    private int id;
    private String username;
    private String role;

    /**
     * Constructs a new UserDTO by mapping fields from a {@link User} entity.
     * This constructor simplifies the conversion from the database model to the
     * transfer model.
     *
     * @param user the source {@link User} entity to be converted
     */
    public UserDTO(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.role = user.getRole();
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
     * Retrieves the user's login username.
     * @return the username string
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the user's login username.
     * @param username the username to set
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Retrieves the security role assigned to the user (e.g., ROLE_USER, ROLE_ADMIN).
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
}