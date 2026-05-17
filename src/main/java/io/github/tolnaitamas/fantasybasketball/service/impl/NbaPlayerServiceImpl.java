package io.github.tolnaitamas.fantasybasketball.service.impl;

import io.github.tolnaitamas.fantasybasketball.dao.NbaPlayerDAO;
import io.github.tolnaitamas.fantasybasketball.dao.PlayerDailyStatDAO;
import io.github.tolnaitamas.fantasybasketball.dto.NbaPlayerWithStatDTO;
import io.github.tolnaitamas.fantasybasketball.dto.PlayerStatDTO;
import io.github.tolnaitamas.fantasybasketball.entity.NbaPlayer;
import io.github.tolnaitamas.fantasybasketball.entity.PlayerDailyStat;
import io.github.tolnaitamas.fantasybasketball.service.NbaPlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service implementation for managing NBA players and their associated statistics.
 * This class handles operations such as registering new players, retrieving player details,
 * mapping players to their statistics, and finding available or drafted players in a league.
 */
@Service
public class NbaPlayerServiceImpl implements NbaPlayerService {

    private final NbaPlayerDAO nbaPlayerDAO;
    private final PlayerDailyStatDAO playerDailyStatDAO;

    /**
     * Constructor for instantiating the {@link NbaPlayerServiceImpl}.
     *
     * @param nbaPlayerDAO       the data access object for NBA player entities
     * @param playerDailyStatDAO the data access object for player daily statistics
     */
    @Autowired
    public NbaPlayerServiceImpl(NbaPlayerDAO nbaPlayerDAO, PlayerDailyStatDAO playerDailyStatDAO) {
        this.nbaPlayerDAO = nbaPlayerDAO;
        this.playerDailyStatDAO = playerDailyStatDAO;
    }

    /**
     * Creates and saves a new NBA player to the database.
     * Additionally, it automatically initializes an empty daily statistic record
     * (with all numeric values set to 0 and a default date) to ensure the player
     * has a baseline statistical profile.
     *
     * @param player the {@link NbaPlayer} entity to be saved
     */
    @Override
    @Transactional
    public void saveNbaPlayer(NbaPlayer player) {
        nbaPlayerDAO.saveNbaPlayer(player);

        PlayerDailyStat emptyStat = new PlayerDailyStat();
        emptyStat.setPlayer(player);
        emptyStat.setGameDate(LocalDate.of(2000, 1, 1));

        emptyStat.setPts(0);
        emptyStat.setFg3m(0);
        emptyStat.setFga(0);
        emptyStat.setFgm(0);
        emptyStat.setFta(0);
        emptyStat.setFtm(0);
        emptyStat.setReb(0);
        emptyStat.setAst(0);
        emptyStat.setStl(0);
        emptyStat.setBlk(0);
        emptyStat.setTov(0);
        emptyStat.setFantasyPoints(BigDecimal.ZERO);

        playerDailyStatDAO.savePlayerDailyStat(emptyStat);
    }

    /**
     * Retrieves a specific NBA player by their unique identifier.
     *
     * @param id the unique identifier of the player
     * @return the requested {@link NbaPlayer} entity
     * @throws RuntimeException if no player is found with the provided ID
     */
    @Override
    public NbaPlayer findNbaPlayerById(int id) {
        NbaPlayer player = nbaPlayerDAO.findNbaPlayerById(id);
        if (player == null) {
            throw new RuntimeException("Nem található NBA játékos ezzel az ID-val: " + id);
        }
        return player;
    }

    /**
     * Retrieves a list of all NBA players registered in the system.
     *
     * @return a list of all {@link NbaPlayer} entities
     */
    @Override
    public List<NbaPlayer> findAllNbaPlayers() {
        return nbaPlayerDAO.findAllNbaPlayers();
    }

    /**
     * Updates the details of an existing NBA player.
     *
     * @param tempPlayer the {@link NbaPlayer} entity containing the updated details
     */
    @Override
    @Transactional
    public void updateNbaPlayer(NbaPlayer tempPlayer) {
        nbaPlayerDAO.updateNbaPlayer(tempPlayer);
    }

    /**
     * Deletes a specific NBA player from the database.
     * It first verifies the existence of the player before executing the deletion.
     *
     * @param id the unique identifier of the player to be deleted
     * @throws RuntimeException if the player does not exist
     */
    @Override
    @Transactional
    public void deleteNbaPlayerById(int id) {
        findNbaPlayerById(id);
        nbaPlayerDAO.deleteNbaPlayerById(id);
    }

    /**
     * Retrieves a complete list of all NBA players along with their corresponding statistics.
     * It maps the raw entity data into Data Transfer Objects (DTOs) to optimize the payload
     * structure for the client application.
     *
     * @return a list of {@link NbaPlayerWithStatDTO} objects containing player details and their stats
     */
    @Override
    public List<NbaPlayerWithStatDTO> getAllPlayersWithStat() {
        List<NbaPlayer> allPlayers = nbaPlayerDAO.findAllNbaPlayers();

        List<PlayerDailyStat> allStats = playerDailyStatDAO.findAllPlayerDailyStats();

        Map<Integer, PlayerStatDTO> statByPlayerId = allStats.stream()
                .collect(Collectors.toMap(
                        stat -> stat.getPlayer().getId(),
                        stat -> new PlayerStatDTO(
                                stat.getGameDate(), stat.getPts(), stat.getFg3m(), stat.getFga(),
                                stat.getFgm(), stat.getFta(), stat.getFtm(), stat.getReb(),
                                stat.getAst(), stat.getStl(), stat.getBlk(), stat.getTov(),
                                stat.getFantasyPoints()
                        ),
                        (existing, replacement) -> existing
                ));

        return allPlayers.stream()
                .map(player -> new NbaPlayerWithStatDTO(
                        player.getId(),
                        player.getName(),
                        player.getPlayerUrl(),
                        statByPlayerId.get(player.getId())
                ))
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a list of NBA players currently owned (drafted) by a specific user.
     *
     * @param userId the unique identifier of the user
     * @return a list of {@link NbaPlayer} entities associated with the user's teams
     */
    @Override
    public List<NbaPlayer> getPlayersByUserId(int userId) {
        return nbaPlayerDAO.findPlayersByUserId(userId);
    }

    /**
     * Retrieves a list of NBA players who are still available (undrafted) in a specific league.
     *
     * @param leagueId the unique identifier of the league
     * @return a list of available {@link NbaPlayer} entities
     */
    @Override
    public List<NbaPlayer> getAvailablePlayersByLeagueId(int leagueId) {
        return nbaPlayerDAO.findAvailablePlayersByLeagueId(leagueId);
    }
}