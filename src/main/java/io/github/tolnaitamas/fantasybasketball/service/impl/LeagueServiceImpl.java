package io.github.tolnaitamas.fantasybasketball.service.impl;

import io.github.tolnaitamas.fantasybasketball.dao.LeagueDAO;
import io.github.tolnaitamas.fantasybasketball.dto.LeagueUpdateNameDTO;
import io.github.tolnaitamas.fantasybasketball.entity.League;
import io.github.tolnaitamas.fantasybasketball.service.LeagueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service implementation for managing fantasy basketball leagues.
 * This class handles the core business logic for retrieving league information,
 * deleting leagues, and securely updating league details (such as the league name).
 */
@Service
public class LeagueServiceImpl implements LeagueService {

    private final LeagueDAO leagueDAO;

    /**
     * Constructor for instantiating the {@link LeagueServiceImpl}.
     *
     * @param leagueDAO the data access object for league entities
     */
    @Autowired
    public LeagueServiceImpl(LeagueDAO leagueDAO) {
        this.leagueDAO = leagueDAO;
    }

    /**
     * Retrieves a specific league by its unique identifier.
     *
     * @param id the unique identifier of the league
     * @return the requested {@link League} entity
     * @throws RuntimeException if no league is found with the provided ID
     */
    @Override
    public League findLeagueById(int id) {
        League league = leagueDAO.findLeagueById(id);
        if (league == null) {
            throw new RuntimeException("Nem található liga ezzel az ID-val: " + id);
        }
        return league;
    }

    /**
     * Retrieves a list of all leagues currently existing in the system.
     *
     * @return a list of all {@link League} entities
     */
    @Override
    public List<League> findAllLeagues() {
        return leagueDAO.findAllLeagues();
    }

    /**
     * Deletes a specific league from the database.
     * It first verifies the existence of the league before attempting the deletion.
     *
     * @param id the unique identifier of the league to be deleted
     * @throws RuntimeException if the league does not exist
     */
    @Override
    @Transactional
    public void deleteLeagueById(int id) {
        findLeagueById(id);
        leagueDAO.deleteLeagueById(id);
    }

    /**
     * Updates the name of an existing league.
     * This method enforces several business rules:
     * 1. The league must exist.
     * 2. Only the user who created the league is authorized to change its name.
     * 3. The new name cannot be null or empty.
     * 4. The new name must be unique across the entire system.
     *
     * @param leagueId the unique identifier of the league
     * @param userId   the unique identifier of the user attempting to make the change
     * @param dto      the data transfer object containing the new league name via {@link LeagueUpdateNameDTO}
     * @throws RuntimeException if any validation checks (existence, authorization, format, or uniqueness) fail
     */
    @Override
    @Transactional
    public void updateLeagueName(int leagueId, int userId, LeagueUpdateNameDTO dto) {
        League league = leagueDAO.findLeagueById(leagueId);
        if (league == null) {
            throw new RuntimeException("A liga nem található!");
        }

        if (league.getCreator().getId() != userId) {
            throw new RuntimeException("Csak a liga alapítója módosíthatja a nevet!");
        }

        String newName = dto.getNewLeagueName();

        if (newName == null || newName.trim().isEmpty()) {
            throw new RuntimeException("A liga neve nem lehet üres!");
        }

        if (!league.getLeagueName().equalsIgnoreCase(newName.trim())) {
            if (leagueDAO.existsByLeagueName(newName.trim())) {
                throw new RuntimeException("Ez a liganév már foglalt!");
            }
        }

        league.setLeagueName(newName.trim());
        leagueDAO.updateLeague(league);
    }
}