package io.github.tolnaitamas.fantasybasketball.service.impl;

import io.github.tolnaitamas.fantasybasketball.dao.DraftPickDAO;
import io.github.tolnaitamas.fantasybasketball.dao.MatchupDAO;
import io.github.tolnaitamas.fantasybasketball.dao.RosterDAO;
import io.github.tolnaitamas.fantasybasketball.dao.TeamDAO;
import io.github.tolnaitamas.fantasybasketball.dto.*;
import io.github.tolnaitamas.fantasybasketball.dto.TeamSummaryDTO;
import io.github.tolnaitamas.fantasybasketball.entity.*;
import io.github.tolnaitamas.fantasybasketball.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for managing fantasy basketball teams.
 * This class handles the core business logic for team retrieval, standings summary generation,
 * secure team name updates, and comprehensive system resets.
 */
@Service
public class TeamServiceImpl implements TeamService {

    private final TeamDAO teamDAO;
    private final MatchupDAO matchupDAO;
    private final RosterDAO rosterDAO;
    private final DraftPickDAO draftPickDAO;

    /**
     * Constructor for instantiating the {@link TeamServiceImpl}.
     *
     * @param teamDAO      the data access object for team operations
     * @param matchupDAO   the data access object for matchup operations
     * @param rosterDAO    the data access object for roster operations
     * @param draftPickDAO the data access object for draft pick operations
     */
    @Autowired
    public TeamServiceImpl(TeamDAO teamDAO, MatchupDAO matchupDAO,  RosterDAO rosterDAO,  DraftPickDAO draftPickDAO) {
        this.teamDAO = teamDAO;
        this.matchupDAO  = matchupDAO;
        this.rosterDAO = rosterDAO;
        this.draftPickDAO = draftPickDAO;
    }

    /**
     * Retrieves a specific team by its unique identifier.
     *
     * @param id the unique identifier of the team
     * @return the requested {@link Team} entity
     * @throws RuntimeException if no team is found with the provided ID
     */
    @Override
    public Team findTeamById(int id) {
        Team team = teamDAO.findTeamById(id);
        if (team == null) {
            throw new RuntimeException("Nem található csapat ezzel az ID-val: " + id);
        }
        return team;
    }

    /**
     * Retrieves a list of all teams currently existing in the system.
     *
     * @return a list of all {@link Team} entities
     */
    @Override
    public List<Team> findAllTeams() {
        return teamDAO.findAllTeams();
    }

    /**
     * Deletes a specific team from the database.
     * It verifies the existence of the team before executing the deletion.
     *
     * @param id the unique identifier of the team to be deleted
     * @throws RuntimeException if the team does not exist
     */
    @Override
    @Transactional
    public void deleteTeamById(int id) {
        findTeamById(id);
        teamDAO.deleteTeamById(id);
    }

    /**
     * Retrieves a summarized list of all teams participating in a specific league.
     * The raw team entities are mapped to {@link TeamSummaryDTO} objects, which include
     * aggregated data such as wins, losses, and total fantasy points, making it ideal for leaderboards.
     *
     * @param leagueId the unique identifier of the league
     * @return a list of {@link TeamSummaryDTO} objects representing the league standings
     */
    @Override
    public List<TeamSummaryDTO> findAllTeamsSummary(int leagueId) {
        List<Team> teams = teamDAO.findTeamsByLeagueId(leagueId);

        return teams.stream()
                .map(t -> new TeamSummaryDTO(
                        t.getId(),
                        t.getTeamName(),
                        t.getOwner().getUsername(),
                        t.getWins(),
                        t.getLosses(),
                        t.getWeeklyFantasyPoints(),
                        t.getTotalFantasyPoints()
                ))
                .collect(Collectors.toList());
    }

    /**
     * Updates the name of a specific team within a league.
     * This method enforces several strict validation rules:
     * 1. The team must exist.
     * 2. The team must belong to the specified league.
     * 3. The new team name cannot be null or empty.
     * 4. The new team name must be unique among all teams currently in that specific league.
     *
     * @param leagueId the unique identifier of the league
     * @param teamId   the unique identifier of the team whose name is being updated
     * @param dto      the data transfer object containing the new team name via {@link TeamUpdateNameDTO}
     * @throws RuntimeException if any validation checks (existence, league association, format, or uniqueness) fail
     */
    @Override
    @Transactional
    public void updateTeamName(int leagueId, int teamId, TeamUpdateNameDTO dto) {
        Team team = teamDAO.findTeamById(teamId);

        if (team == null) {
            throw new RuntimeException("Nem található csapat ezzel az ID-val: " + teamId);
        }

        if (team.getLeague().getId() != leagueId) {
            throw new RuntimeException("A csapat nem tartozik a megadott ligához!");
        }

        String newName = dto.getNewTeamName();

        if (newName == null || newName.trim().isEmpty()) {
            throw new RuntimeException("A csapatnév nem lehet üres!");
        }

        if (!team.getTeamName().equalsIgnoreCase(newName.trim())) {
            boolean isNameTaken = teamDAO.existsByTeamNameInLeague(newName.trim(), leagueId);
            if (isNameTaken) {
                throw new RuntimeException("Ez a csapatnév már foglalt ebben a ligában!");
            }
        }

        team.setTeamName(newName.trim());
        teamDAO.updateTeam(team);
    }

    /**
     * Performs a comprehensive system reset across all teams and associated gameplay data.
     * It resets the base team statistics (e.g., points, wins, losses) to default values,
     * and permanently deletes all matchups, team rosters, and draft pick histories.
     * This is typically used to clear out mock data or to restart a league for a new season.
     */
    @Override
    @Transactional
    public void resetAllTeams() {
        teamDAO.resetAllTeams();
        matchupDAO.deleteAllMatchups();
        rosterDAO.deleteAllRosters();
        draftPickDAO.deleteAllDraftPicks();
    }
}