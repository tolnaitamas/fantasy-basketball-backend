package io.github.tolnaitamas.fantasybasketball.entity;

import jakarta.persistence.*;

/**
 * Entity class representing a registered user within the fantasy basketball system.
 * This class maps to the "users" table and stores sensitive account information,
 * including authentication credentials and security roles.
 */
@Entity
@Table(name="users")
public class User {

    /** The unique identifier for the user account. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="user_id")
    private int id;

    /** The unique username used for logging into the application. */
    @Column(name="username", unique = true, nullable = false)
    private String username;

    /** The security role assigned to the user, determining access levels (e.g., "ROLE_USER"). */
    @Column(name="role", nullable = false)
    private String role;

    /** The securely hashed version of the user's password. */
    @Column(name="password_hash", nullable = false)
    private String passwordHash;

    /**
     * Default no-argument constructor required by JPA.
     */
    public User() {}

    /**
     * Constructs a new User with identity and security credentials.
     *
     * @param username     the unique login name
     * @param passwordHash the pre-hashed password string
     */
    public User(String username, String passwordHash) {
        this.username = username;
        this.passwordHash = passwordHash;
    }

    /**
     * Retrieves the unique identifier of the user.
     * @return the user ID
     */
    public int getId() { return id; }

    /**
     * Sets the unique identifier of the user.
     * @param id the user ID to set
     */
    public void setId(int id) { this.id = id; }

    /**
     * Retrieves the login username of the user.
     * @return the username
     */
    public String getUsername() { return username; }

    /**
     * Sets the login username of the user.
     * @param username the username to set
     */
    public void setUsername(String username) { this.username = username; }

    /**
     * Retrieves the security role assigned to this user.
     * @return the role string
     */
    public String getRole() { return role; }

    /**
     * Sets the security role for this user.
     * @param role the role string to set
     */
    public void setRole(String role) { this.role = role; }

    /**
     * Retrieves the hashed password for authentication purposes.
     * @return the password hash
     */
    public String getPasswordHash() { return passwordHash; }

    /**
     * Sets the hashed password for the user.
     * @param passwordHash the hashed password to set
     */
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    /**
     * Returns a string representation of the User entity.
     * @return a formatted string containing non-sensitive user details
     */
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}