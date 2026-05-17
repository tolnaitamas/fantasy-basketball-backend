package io.github.tolnaitamas.fantasybasketball.service.impl;

import io.github.tolnaitamas.fantasybasketball.dao.*;
import io.github.tolnaitamas.fantasybasketball.entity.*;
import io.github.tolnaitamas.fantasybasketball.dto.*;
import io.github.tolnaitamas.fantasybasketball.service.DraftPickService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Service implementation for managing the fantasy basketball draft process.
 * This class contains the core business logic for initializing a draft (using a snake draft format),
 * checking the current status of an ongoing draft, and processing player selections.
 */
@Service
public class DraftPickServiceImpl implements DraftPickService {

    private final DraftPickDAO draftPickDAO;
    private final TeamDAO teamDAO;
    private final RosterDAO rosterDAO;
    private final NbaPlayerDAO playerDAO;

    /**
     * Constructor for instantiating the {@link DraftPickServiceImpl}.
     *
     * @param draftPickDAO the data access object for draft picks
     * @param teamDAO      the data access object for teams
     * @param rosterDAO    the data access object for team rosters
     * @param playerDAO    the data access object for NBA players
     */
    @Autowired
    public DraftPickServiceImpl(DraftPickDAO draftPickDAO, TeamDAO teamDAO, RosterDAO rosterDAO, NbaPlayerDAO playerDAO) {
        this.draftPickDAO = draftPickDAO;
        this.teamDAO = teamDAO;
        this.rosterDAO = rosterDAO;
        this.playerDAO = playerDAO;
    }

    /**
     * Initializes the draft for a specified league.
     * This method retrieves all teams in the league, shuffles them to create a random initial order,
     * and then generates the draft picks for the specified number of rounds using a "snake draft" format
     * (the picking order reverses in every even round).
     *
     * @param leagueId the unique identifier of the league
     * @param rounds   the total number of draft rounds to be generated
     */
    @Override
    @Transactional
    public void startDraftForLeague(int leagueId, int rounds) {
        List<Team> teams = teamDAO.findTeamsByLeagueId(leagueId);
        Collections.shuffle(teams);

        int pickNum = 1;
        for (int round = 1; round <= rounds; round++) {
            List<Team> currentRoundTeams = new ArrayList<>(teams);

            if (round % 2 == 0) {
                Collections.reverse(currentRoundTeams);
            }

            for (Team team : currentRoundTeams) {
                DraftPick pick = new DraftPick();
                pick.setLeagueId(leagueId);
                pick.setTeamId(team.getId());
                pick.setUserId(team.getOwnerId());
                pick.setPickNumber(pickNum++);
                draftPickDAO.save(pick);
            }
        }
    }

    /**
     * Retrieves the current status of the draft for a specific league.
     * It checks for the next available (unfulfilled) draft pick to determine whose turn it is.
     * If no unfulfilled picks remain, the draft is considered finished.
     *
     * @param leagueId the unique identifier of the league
     * @return a {@link DraftStatusDTO} containing the current turn details or a flag indicating the draft is over
     */
    @Override
    public DraftStatusDTO getDraftStatus(int leagueId) {
        DraftPick currentPick = draftPickDAO.findCurrentPickByLeagueId(leagueId);
        DraftStatusDTO status = new DraftStatusDTO();

        if (currentPick == null) {
            status.setFinished(true);
        } else {
            status.setFinished(false);
            status.setCurrentTurnUserId(currentPick.getUserId());
            status.setCurrentTurnTeamId(currentPick.getTeamId());
            status.setPickNumber(currentPick.getPickNumber());
        }
        return status;
    }

    /**
     * Processes a player selection (draft pick) made by a user.
     * This method validates that the draft is active, that it is the requesting user's turn,
     * and that the selected player is still available in the league.
     * Upon successful validation, the player is assigned to the user's team roster (placed on the "BENCH").
     *
     * @param request the data transfer object containing the league, user, and player IDs via {@link DraftPickRequest}
     * @throws RuntimeException if the draft is over, it is not the user's turn, or the player has already been drafted
     */
    @Override
    @Transactional
    public void pickPlayer(DraftPickRequest request) {
        DraftPick currentPick = draftPickDAO.findCurrentPickByLeagueId(request.getLeagueId());

        if (currentPick == null) {
            throw new RuntimeException("A draft már véget ért!");
        }

        if (currentPick.getUserId() != request.getUserId()) {
            throw new RuntimeException("Még nem te következel!");
        }

        boolean isAvailable = playerDAO.isPlayerAvailableInLeague(request.getLeagueId());
        if (!isAvailable) {
            throw new RuntimeException("Ezt a játékost már elvitték!");
        }

        currentPick.setPlayerId(request.getPlayerId());
        draftPickDAO.update(currentPick);

        Roster newRosterEntry = new Roster();
        newRosterEntry.setTeam(teamDAO.findTeamById(currentPick.getTeamId()));
        newRosterEntry.setPlayer(playerDAO.findNbaPlayerById(request.getPlayerId()));
        newRosterEntry.setRosterPosition("BENCH");
        rosterDAO.saveRoster(newRosterEntry);
    }
}