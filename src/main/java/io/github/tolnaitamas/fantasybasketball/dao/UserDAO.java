package io.github.tolnaitamas.fantasybasketball.dao;

import io.github.tolnaitamas.fantasybasketball.entity.User;
import java.util.List;

/**
 * Data Access Object (DAO) interface for managing {@link User} entities.
 * Defines the contract for database operations related to user accounts,
 * including profile management, authentication lookups, and username uniqueness validation.
 */
public interface UserDAO {

    /**
     * Persists a new user record to the database.
     *
     * @param user the {@link User} entity to be saved
     */
    void saveUser(User user);

    /**
     * Retrieves a specific user by their unique identifier.
     *
     * @param id the unique identifier of the user
     * @return the requested {@link User} entity, or null if no user is found
     */
    User findUserById(int id);

    /**
     * Retrieves a user based on their unique username.
     * This is primarily utilized during the login process and for session management.
     *
     * @param username the exact username of the user
     * @return the {@link User} entity associated with the username
     */
    User findUserByUsername(String username);

    /**
     * Retrieves a comprehensive list of all registered users in the system.
     *
     * @return a list of all {@link User} entities
     */
    List<User> findAllUsers();

    /**
     * Updates the information of an existing user in the database.
     *
     * @param tempUser the {@link User} entity containing updated profile or security data
     */
    void updateUser(User tempUser);

    /**
     * Deletes a specific user from the database using their unique identifier.
     *
     * @param id the unique identifier of the user to be removed
     */
    void deleteUserById(int id);

    /**
     * Checks if a specific username is already registered in the system.
     * This is essential for preventing duplicate accounts during the registration process.
     *
     * @param username the username to check for existence
     * @return true if the username is already taken, false otherwise
     */
    boolean existsByUsername(String username);
}