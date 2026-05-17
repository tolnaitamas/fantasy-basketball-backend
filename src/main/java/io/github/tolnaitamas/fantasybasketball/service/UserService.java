package io.github.tolnaitamas.fantasybasketball.service;

import io.github.tolnaitamas.fantasybasketball.dto.*;
import io.github.tolnaitamas.fantasybasketball.entity.User;
import java.util.List;

/**
 * Service interface for managing user accounts, authentication, and registration workflows.
 * Provides operations for retrieving user information, handling secure logins,
 * updating profile details, and complex registration processes that involve
 * creating or joining fantasy basketball leagues.
 */
public interface UserService {

    /**
     * Retrieves a specific user by their unique identifier.
     *
     * @param id the unique identifier of the user
     * @return the requested {@link User} entity
     */
    User findUserById(int id);

    /**
     * Retrieves a list of all registered users in the system.
     *
     * @return a list of all {@link User} entities
     */
    List<User> findAllUsers();

    /**
     * Deletes a specific user from the database by their unique identifier.
     *
     * @param id the unique identifier of the user to be deleted
     */
    void deleteUserById(int id);

    /**
     * Authenticates a user based on their login credentials.
     * Validates the credentials and, upon success, returns an authentication token
     * along with aggregated data regarding the user's primary team and league.
     *
     * @param dto the data transfer object containing the username and password via {@link UserLoginDTO}
     * @return a {@link LoginResponseDTO} containing the JWT and initial user/team data
     */
    LoginResponseDTO loginUser(UserLoginDTO dto);

    /**
     * Registers a new user and automatically joins them to an existing fantasy league
     * using a provided invite code.
     *
     * @param dto the data transfer object containing registration details and the invite code via {@link UserRegisterAndJoinDTO}
     */
    void registerAndJoinLeague(UserRegisterAndJoinDTO dto);

    /**
     * Registers a new user, creates a new fantasy basketball league, and establishes
     * the user as the league creator and owner of the inaugural team.
     *
     * @param dto the data transfer object containing registration and league creation details via {@link UserRegisterAndCreateLeagueDTO}
     */
    void registerAndCreateLeague(UserRegisterAndCreateLeagueDTO dto);

    /**
     * Updates the currently authenticated user's profile information (e.g., username or password).
     * Upon a successful update, it generates and returns a new authentication token.
     *
     * @param dto the data transfer object containing the new profile details via {@link UserUpdateProfileDTO}
     * @return a new JSON Web Token (JWT) string reflecting the updated credentials
     */
    String updateMyProfile(UserUpdateProfileDTO dto);
}