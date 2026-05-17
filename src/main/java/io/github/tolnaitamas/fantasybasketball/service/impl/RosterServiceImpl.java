package io.github.tolnaitamas.fantasybasketball.service.impl;

import io.github.tolnaitamas.fantasybasketball.dao.PlayerDailyStatDAO;
import io.github.tolnaitamas.fantasybasketball.dao.RosterDAO;
import io.github.tolnaitamas.fantasybasketball.dao.TeamDAO;
import io.github.tolnaitamas.fantasybasketball.dao.UserDAO;
import io.github.tolnaitamas.fantasybasketball.dto.*;
import io.github.tolnaitamas.fantasybasketball.entity.PlayerDailyStat;
import io.github.tolnaitamas.fantasybasketball.entity.Roster;
import io.github.tolnaitamas.fantasybasketball.entity.Team;
import io.github.tolnaitamas.fantasybasketball.entity.User;
import io.github.tolnaitamas.fantasybasketball.service.RosterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Service implementation for managing fantasy basketball team rosters.
 * This class handles the business logic for retrieving a user's starting lineup,
 * fetching complete rosters with associated player statistics, and safely updating
 * player positions while enforcing security and team ownership rules.
 */
@Service
public class RosterServiceImpl implements RosterService {

    private final RosterDAO rosterDAO;
    private final PlayerDailyStatDAO playerDailyStatDAO;
    private final UserDAO userDAO;
    private final TeamDAO teamDAO;

    /**
     * Constructor for instantiating the {@link RosterServiceImpl}.
     *
     * @param userDAO            the data access object for user operations
     * @param playerDailyStatDAO the data access object for player daily statistics
     * @param rosterDAO          the data access object for roster operations
     * @param teamDAO            the data access object for team operations
     */
    @Autowired
    public RosterServiceImpl(UserDAO userDAO, PlayerDailyStatDAO playerDailyStatDAO, RosterDAO rosterDAO,  TeamDAO teamDAO) {
        this.userDAO = userDAO;
        this.playerDailyStatDAO = playerDailyStatDAO;
        this.rosterDAO = rosterDAO;
        this.teamDAO = teamDAO;
    }

    /**
     * Retrieves the starting lineup (active players) for the currently authenticated user.
     * The method extracts the user's username from the security context, fetches their
     * active players, and maps them into a data transfer object.
     *
     * @return a {@link UserTeamRosterDTO} containing the user's starting five players
     * @throws RuntimeException if the user does not have an active starting lineup
     */
    @Override
    public UserTeamRosterDTO getMyStartingFive() {
        String username = Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getName();
        User user = userDAO.findUserByUsername(username);

        List<Roster> rosterList = rosterDAO.findStartingFiveByUserId(user.getId());

        if (rosterList.isEmpty()) {
            throw new RuntimeException("Nincs aktív kezdőcsapatod!");
        }

        List<ActivePlayerDTO> startingFive = rosterList.stream()
                .map(r -> new ActivePlayerDTO(
                        r.getPlayer().getId(),
                        r.getPlayer().getName(),
                        r.getPlayer().getPlayerUrl(),
                        r.getRosterPosition()
                ))
                .collect(Collectors.toList());

        return new UserTeamRosterDTO(startingFive);
    }

    /**
     * Retrieves the complete roster for a specified user, including recent daily statistics
     * for each player on the team.
     *
     * @param userId the unique identifier of the user
     * @return a {@link UserFullRosterDTO} containing the full roster and associated statistics
     * @throws RuntimeException if no roster or team can be found for the specified user
     */
    @Override
    public UserFullRosterDTO getFullRosterWithStatsByUserId(int userId) {

        List<Roster> rosterList = rosterDAO.findAllRosterElementsByUserId(userId);

        if (rosterList.isEmpty()) {
            throw new RuntimeException("Nem található csapat ehhez a felhasználóhoz.");
        }

        List<RosterPlayerDTO> players = rosterList.stream().map(r -> {

            List<PlayerDailyStat> rawStats = playerDailyStatDAO.findStatsByPlayerId(r.getPlayer().getId());

            PlayerDailyStat singleStat = rawStats.stream().findFirst().orElse(null);

            PlayerStatDTO statDTO = null;

            if (singleStat != null) {
                statDTO = new PlayerStatDTO(
                        singleStat.getGameDate(), singleStat.getPts(), singleStat.getFg3m(),
                        singleStat.getFga(), singleStat.getFgm(), singleStat.getFta(),
                        singleStat.getFtm(), singleStat.getReb(), singleStat.getAst(),
                        singleStat.getStl(), singleStat.getBlk(), singleStat.getTov(),
                        singleStat.getFantasyPoints()
                );
            }

            return new RosterPlayerDTO(
                    r.getPlayer().getId(),
                    r.getPlayer().getName(),
                    r.getPlayer().getPlayerUrl(),
                    r.getRosterPosition(),
                    r.getPlayer().getPrimaryPosition(),
                    statDTO
            );
        }).collect(Collectors.toList());

        return new UserFullRosterDTO(players);
    }

    /**
     * Updates the assigned roster position of a specific player on a team.
     * This method enforces strict security checks to ensure that only the authenticated owner
     * of the team can modify their roster. It also validates the existence of the team,
     * the player's presence on the roster, and the provided position string.
     *
     * @param teamId   the unique identifier of the team
     * @param playerId the unique identifier of the player being updated
     * @param dto      the data transfer object containing the new position via {@link RosterUpdatePositionDTO}
     * @throws RuntimeException if the team or roster entry is not found, if the user is unauthorized, or if the new position is empty
     */
    @Override
    @Transactional
    public void updatePlayerPosition(int teamId, int playerId, RosterUpdatePositionDTO dto) {
        String currentUsername = Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getName();
        User user = userDAO.findUserByUsername(currentUsername);

        Team team = teamDAO.findTeamById(teamId);
        if (team == null) {
            throw new RuntimeException("Csapat nem található!");
        }
        if (team.getOwner().getId() != user.getId()) {
            throw new RuntimeException("Nincs jogosultságod módosítani ezt a csapatot!");
        }

        Roster roster = rosterDAO.findRosterEntry(teamId, playerId);
        if (roster == null) {
            throw new RuntimeException("Ez a játékos nem tagja a csapatodnak!");
        }

        if (dto.getNewPosition() == null || dto.getNewPosition().trim().isEmpty()) {
            throw new RuntimeException("A pozíció nem lehet üres!");
        }

        roster.setRosterPosition(dto.getNewPosition().toUpperCase().trim());
        rosterDAO.updateRoster(roster);
    }
}