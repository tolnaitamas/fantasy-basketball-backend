package io.github.tolnaitamas.fantasybasketball.dao.impl;

import io.github.tolnaitamas.fantasybasketball.dao.UserDAO;
import io.github.tolnaitamas.fantasybasketball.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository implementation for managing {@link User} entities.
 * This class interacts directly with the database using JPA's {@link EntityManager}
 * to handle standard CRUD operations and authentication-related queries for platform users.
 */
@Repository
public class UserDAOImpl implements UserDAO {

    private final EntityManager entityManager;

    /**
     * Constructor for instantiating the {@link UserDAOImpl}.
     *
     * @param entityManager the JPA entity manager used for database operations
     */
    @Autowired
    public UserDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    /**
     * Persists a newly created user record to the database.
     *
     * @param user the {@link User} entity to be saved
     */
    @Override
    public void saveUser(User user) {
        entityManager.persist(user);
    }

    /**
     * Retrieves a specific user by their unique identifier.
     *
     * @param id the unique identifier of the user
     * @return the requested {@link User} entity, or null if not found
     */
    @Override
    public User findUserById(int id) {
        return entityManager.find(User.class, id);
    }

    /**
     * Retrieves a specific user by their unique username.
     * This is primarily used during the login and authentication process.
     * Note: This method uses {@code getSingleResult()}, which expects exactly one match.
     *
     * @param username the exact username of the user
     * @return the requested {@link User} entity
     * @throws jakarta.persistence.NoResultException if no user is found with the given username
     */
    @Override
    public User findUserByUsername(String username) {
        TypedQuery<User> query = entityManager.createQuery(
                "from User where username = :username", User.class);
        query.setParameter("username", username);
        return query.getSingleResult();
    }

    /**
     * Retrieves a comprehensive list of all registered users currently in the system.
     *
     * @return a list of all {@link User} entities
     */
    @Override
    public List<User> findAllUsers() {
        TypedQuery<User> query = entityManager.createQuery("from User", User.class);
        return query.getResultList();
    }

    /**
     * Updates an existing user record in the database.
     * This is typically used when a user changes their username or password.
     *
     * @param tempUser the {@link User} entity containing the updated profile information
     */
    @Override
    public void updateUser(User tempUser) {
        entityManager.merge(tempUser);
    }

    /**
     * Deletes a specific user from the database by their unique identifier.
     * It first attempts to locate the user to ensure they exist before executing the remove operation.
     *
     * @param id the unique identifier of the user to be deleted
     */
    @Override
    public void deleteUserById(int id) {
        User user = entityManager.find(User.class, id);
        if (user != null) {
            entityManager.remove(user);
        }
    }

    /**
     * Checks if a user with the specified username already exists in the database.
     * This is used during the registration process or profile updates to enforce username uniqueness.
     *
     * @param username the username to check for availability
     * @return true if the username is already taken, false otherwise
     */
    @Override
    public boolean existsByUsername(String username) {
        TypedQuery<Long> query = entityManager.createQuery(
                "SELECT count(u) FROM User u WHERE u.username = :username", Long.class);
        query.setParameter("username", username);
        return query.getSingleResult() > 0;
    }
}