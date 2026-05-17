package io.github.tolnaitamas.fantasybasketball.controller;

import io.github.tolnaitamas.fantasybasketball.dto.*;
import io.github.tolnaitamas.fantasybasketball.entity.User;
import io.github.tolnaitamas.fantasybasketball.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST controller for managing user accounts, authentication, and registration.
 * This class provides endpoints for logging in, registering users (along with league creation or joining),
 * updating user profiles, and basic administrative CRUD operations.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    /**
     * Constructor for instantiating the {@link UserController}.
     *
     * @param userService the service that implements the business logic for user management
     */
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Authenticates a user based on their credentials.
     *
     * @param dto the data transfer object containing the user's login credentials via {@link UserLoginDTO}
     * @return a {@link ResponseEntity} containing a {@link LoginResponseDTO} (which includes a token) and an HTTP 200 OK status if successful;
     * an HTTP 401 Unauthorized status with an error message if authentication fails
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserLoginDTO dto) {
        try {
            LoginResponseDTO response = userService.loginUser(dto);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }

    /**
     * Registers a new user and automatically joins them to an existing league.
     *
     * @param dto the data transfer object containing registration and league joining details via {@link UserRegisterAndJoinDTO}
     * @return an HTTP 201 Created with a success message if the registration and join process was successful;
     * an HTTP 400 Bad Request with an error message if validation or processing fails
     */
    @PostMapping("/register-with-league")
    public ResponseEntity<String> registerAndJoin(@RequestBody UserRegisterAndJoinDTO dto) {
        try {
            userService.registerAndJoinLeague(dto);
            return ResponseEntity.status(201).body("Sikeres regisztráció és csatlakozás a ligához!");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Registers a new user, creates a new fantasy league, and automatically assigns a team to the user.
     *
     * @param dto the data transfer object containing registration and league creation details via {@link UserRegisterAndCreateLeagueDTO}
     * @return an HTTP 201 Created with a success message if the entire process was successful;
     * an HTTP 400 Bad Request with an error message if validation or processing fails
     */
    @PostMapping("/register-and-create-league")
    public ResponseEntity<String> registerAndCreate(@RequestBody UserRegisterAndCreateLeagueDTO dto) {
        try {
            userService.registerAndCreateLeague(dto);
            return ResponseEntity.status(201).body("Sikeres regisztráció, ligaalapítás és csapatlétrehozás!");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Retrieves a list of all registered users in the system.
     * The user entities are mapped to DTOs to hide sensitive information (such as passwords).
     *
     * @return a list of {@link UserDTO} objects
     */
    @GetMapping
    public List<UserDTO> findAllUsers() {
        List<User> users = userService.findAllUsers();
        return users.stream()
                .map(UserDTO::new)
                .collect(Collectors.toList());
    }

    /**
     * Deletes a specific user from the system by their unique identifier.
     *
     * @param id the unique identifier of the user to be deleted
     */
    @DeleteMapping("/{id}")
    public void deleteUserById(@PathVariable int id) {
        userService.deleteUserById(id);
    }

    /**
     * Updates the authenticated user's profile information.
     * Upon a successful update, a new authentication token is generated and returned to reflect the changes.
     *
     * @param dto the data transfer object containing the updated profile details via {@link UserUpdateProfileDTO}
     * @return a {@link ResponseEntity} containing a {@link ProfileUpdateResponseDTO} and an HTTP 200 OK status if successful;
     * an HTTP 400 Bad Request with an error message if validation or processing fails
     */
    @PatchMapping("/me/profile")
    public ResponseEntity<?> updateMyProfile(@RequestBody UserUpdateProfileDTO dto) {
        try {
            String newToken = userService.updateMyProfile(dto);

            ProfileUpdateResponseDTO response = new ProfileUpdateResponseDTO(
                    "A profilod sikeresen frissítve!",
                    newToken
            );

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}