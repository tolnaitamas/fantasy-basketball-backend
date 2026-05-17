package io.github.tolnaitamas.fantasybasketball.service.impl;

import io.github.tolnaitamas.fantasybasketball.dao.LeagueDAO;
import io.github.tolnaitamas.fantasybasketball.dao.TeamDAO;
import io.github.tolnaitamas.fantasybasketball.dao.UserDAO;
import io.github.tolnaitamas.fantasybasketball.dto.*;
import io.github.tolnaitamas.fantasybasketball.entity.League;
import io.github.tolnaitamas.fantasybasketball.entity.Team;
import io.github.tolnaitamas.fantasybasketball.entity.User;
import io.github.tolnaitamas.fantasybasketball.security.JwtUtil;
import io.github.tolnaitamas.fantasybasketball.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

/**
 * Service implementation for managing user accounts, authentication, and registration.
 * This class handles the business logic for logging in, updating profiles, and complex
 * registration workflows that involve creating or joining fantasy basketball leagues.
 */
@Service
public class UserServiceImpl implements UserService {

    private final UserDAO userDAO;
    private final TeamDAO teamDAO;
    private final LeagueDAO leagueDAO;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final BigDecimal defaultBudget;

    /**
     * Constructor for instantiating the {@link UserServiceImpl}.
     *
     * @param userDAO         the data access object for user operations
     * @param teamDAO         the data access object for team operations
     * @param leagueDAO       the data access object for league operations
     * @param passwordEncoder the component used for securely hashing and verifying passwords
     * @param jwtUtil         the utility component for generating and validating JSON Web Tokens
     * @param defaultBudget   the starting budget for newly created teams, injected from application properties (defaults to 2000)
     */
    @Autowired
    public UserServiceImpl(UserDAO userDAO, TeamDAO teamDAO, LeagueDAO leagueDAO,
                           PasswordEncoder passwordEncoder, JwtUtil jwtUtil,
                           @Value("${fantasy.team.default-budget:2000}") BigDecimal defaultBudget) {
        this.userDAO = userDAO;
        this.teamDAO = teamDAO;
        this.leagueDAO = leagueDAO;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.defaultBudget = defaultBudget;
    }

    /**
     * Authenticates a user based on their login credentials.
     * If successful, it generates a JWT and aggregates the user's primary team and league details
     * to provide a comprehensive response payload for the client interface.
     *
     * @param loginRequest the data transfer object containing the username and password
     * @return a {@link LoginResponseDTO} containing the authentication token and initial user/team data
     * @throws RuntimeException if the username is not found or the password does not match
     */
    @Override
    public LoginResponseDTO loginUser(UserLoginDTO loginRequest) {
        User user = userDAO.findUserByUsername(loginRequest.getUsername());
        if (user == null || !passwordEncoder.matches(loginRequest.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Hibás felhasználónév vagy jelszó!");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());

        List<Team> teams = teamDAO.findTeamsByOwnerId(user.getId());

        int teamId = 0;
        String teamName = "Nincs csapat";
        BigDecimal budget = BigDecimal.ZERO;
        int leagueId = 0;
        String leagueName = "Nincs liga";
        String inviteCode = "";
        String scoringType = "";
        String draftType = "";
        int creatorId = 0;

        if (!teams.isEmpty()) {
            Team team = teams.getFirst();
            teamId = team.getId();
            teamName = team.getTeamName();
            budget = team.getBudget();

            if (team.getLeague() != null) {
                leagueId = team.getLeague().getId();
                leagueName = team.getLeague().getLeagueName();
                inviteCode = team.getLeague().getInviteCode();
                scoringType = team.getLeague().getScoringType();
                draftType = team.getLeague().getDraftType();
                creatorId = team.getLeague().getCreatorId();
            }
        }

        return new LoginResponseDTO(
                "Sikeres bejelentkezés!",
                token,
                user.getId(),
                user.getUsername(),
                user.getRole(),
                teamId,
                teamName,
                budget,
                leagueId,
                leagueName,
                inviteCode,
                scoringType,
                draftType,
                creatorId
        );
    }

    /**
     * Registers a new user and automatically joins them to an existing league using an invite code.
     * It validates the invite code, checks league capacity, ensures the username is unique,
     * and initializes the user's new team with the application's default starting budget.
     *
     * @param dto the data transfer object containing registration details and the invite code via {@link UserRegisterAndJoinDTO}
     * @throws RuntimeException if validation fails (e.g., invalid code, full league, or duplicate username)
     */
    @Override
    @Transactional
    public void registerAndJoinLeague(UserRegisterAndJoinDTO dto) {
        League league = leagueDAO.findLeagueByInviteCode(dto.getInviteCode());
        if (league == null) {
            throw new RuntimeException("Érvénytelen meghívó kód!");
        }

        long currentTeamCount = teamDAO.countTeamsInLeague(league.getId());
        if (currentTeamCount >= league.getMaxTeams()) {
            throw new RuntimeException("Sajnáljuk, ez a liga már megtelt!");
        }

        if (userDAO.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Ez a felhasználónév már foglalt!");
        }

        User newUser = new User();
        newUser.setUsername(dto.getUsername());
        newUser.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        newUser.setRole("user");

        userDAO.saveUser(newUser);

        Team newTeam = new Team();
        newTeam.setTeamName(dto.getTeamName());
        newTeam.setOwner(newUser);
        newTeam.setLeague(league);
        newTeam.setBudget(defaultBudget);
        newTeam.setLosses(0);
        newTeam.setWins(0);
        newTeam.setWeeklyFantasyPoints(BigDecimal.ZERO);
        newTeam.setTotalFantasyPoints(BigDecimal.ZERO);

        teamDAO.saveTeam(newTeam);
    }

    /**
     * Registers a new user, creates a new fantasy league, and establishes the user as the league creator
     * and owner of the first team. It verifies the uniqueness of both the username and the league invite code.
     *
     * @param dto the data transfer object containing registration and league creation details via {@link UserRegisterAndCreateLeagueDTO}
     * @throws RuntimeException if the username or invite code is already in use
     */
    @Override
    @Transactional
    public void registerAndCreateLeague(UserRegisterAndCreateLeagueDTO dto) {
        if (userDAO.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("A felhasználónév már foglalt!");
        }

        if (leagueDAO.findLeagueByInviteCode(dto.getInviteCode()) != null) {
            throw new RuntimeException("Ez a meghívó kód már használatban van!");
        }

        User newUser = new User();
        newUser.setUsername(dto.getUsername());
        newUser.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        newUser.setRole("user");
        userDAO.saveUser(newUser);

        League newLeague = new League();
        newLeague.setLeagueName(dto.getLeagueName());
        newLeague.setInviteCode(dto.getInviteCode());
        newLeague.setMaxTeams(dto.getMaxTeams());
        newLeague.setScoringType(dto.getScoringType());
        newLeague.setDraftType(dto.getDraftType());
        newLeague.setCreator(newUser);
        leagueDAO.saveLeague(newLeague);

        Team creatorTeam = new Team();
        creatorTeam.setTeamName(dto.getTeamName());
        creatorTeam.setOwner(newUser);
        creatorTeam.setLeague(newLeague);
        creatorTeam.setBudget(defaultBudget);
        creatorTeam.setLosses(0);
        creatorTeam.setWins(0);
        creatorTeam.setWeeklyFantasyPoints(BigDecimal.ZERO);
        creatorTeam.setTotalFantasyPoints(BigDecimal.ZERO);
        teamDAO.saveTeam(creatorTeam);
    }

    /**
     * Retrieves a specific user by their unique identifier.
     *
     * @param id the unique identifier of the user
     * @return the requested {@link User} entity
     * @throws RuntimeException if no user is found with the provided ID
     */
    @Override
    public User findUserById(int id) {
        User user = userDAO.findUserById(id);
        if (user == null) {
            throw new RuntimeException("Nem található felhasználó ezzel az ID-val: " + id);
        }
        return user;
    }

    /**
     * Retrieves a list of all registered users in the system.
     *
     * @return a list of all {@link User} entities
     */
    @Override
    public List<User> findAllUsers() {
        return userDAO.findAllUsers();
    }

    /**
     * Deletes a specific user from the database.
     * It verifies the existence of the user before executing the deletion.
     *
     * @param id the unique identifier of the user to be deleted
     * @throws RuntimeException if the user does not exist
     */
    @Override
    @Transactional
    public void deleteUserById(int id) {
        findUserById(id);
        userDAO.deleteUserById(id);
    }

    /**
     * Updates the authenticated user's profile details (username and/or password).
     * If changes are successfully applied, a new JWT is generated to reflect the updated credentials.
     *
     * @param dto the data transfer object containing the new profile details via {@link UserUpdateProfileDTO}
     * @return a new JWT string reflecting the updated user information
     * @throws RuntimeException if the user is not found, the new username is already taken, or no new data was provided
     */
    @Override
    @Transactional
    public String updateMyProfile(UserUpdateProfileDTO dto) {
        String currentUsername = Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getName();
        User user = userDAO.findUserByUsername(currentUsername);

        if (user == null) {
            throw new RuntimeException("Felhasználó nem található!");
        }

        boolean isChanged = false;

        if (dto.getNewUsername() != null && !dto.getNewUsername().trim().isEmpty()) {
            String newName = dto.getNewUsername().trim();
            if (!user.getUsername().equals(newName)) {
                if (userDAO.existsByUsername(newName)) {
                    throw new RuntimeException("Ez a felhasználónév már foglalt!");
                }
                user.setUsername(newName);
                isChanged = true;
            }
        }

        if (dto.getNewPassword() != null && !dto.getNewPassword().trim().isEmpty()) {
            user.setPasswordHash(passwordEncoder.encode(dto.getNewPassword().trim()));
            isChanged = true;
        }

        if (isChanged) {
            userDAO.updateUser(user);
        } else {
            throw new RuntimeException("Nem adtál meg semmilyen új adatot a frissítéshez!");
        }

        return jwtUtil.generateToken(user.getUsername(), user.getRole());
    }
}