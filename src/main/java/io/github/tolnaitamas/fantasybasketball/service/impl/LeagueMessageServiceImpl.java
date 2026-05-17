package io.github.tolnaitamas.fantasybasketball.service.impl;

import io.github.tolnaitamas.fantasybasketball.dao.LeagueDAO;
import io.github.tolnaitamas.fantasybasketball.dao.LeagueMessageDAO;
import io.github.tolnaitamas.fantasybasketball.dao.UserDAO;
import io.github.tolnaitamas.fantasybasketball.dto.LeagueMessageDTO;
import io.github.tolnaitamas.fantasybasketball.dto.LeagueMessageRequestDTO;
import io.github.tolnaitamas.fantasybasketball.entity.League;
import io.github.tolnaitamas.fantasybasketball.entity.LeagueMessage;
import io.github.tolnaitamas.fantasybasketball.entity.User;
import io.github.tolnaitamas.fantasybasketball.service.LeagueMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for managing fantasy basketball league messages.
 * This class handles the business logic for posting new messages, retrieving message history
 * for a specific league, and deleting existing messages.
 */
@Service
public class LeagueMessageServiceImpl implements LeagueMessageService {

    private final LeagueMessageDAO leagueMessageDAO;
    private final LeagueDAO leagueDAO;
    private final UserDAO userDAO;

    /**
     * Constructor for instantiating the {@link LeagueMessageServiceImpl}.
     *
     * @param leagueMessageDAO the data access object for league messages
     * @param leagueDAO        the data access object for leagues
     * @param userDAO          the data access object for users
     */
    @Autowired
    public LeagueMessageServiceImpl(LeagueMessageDAO leagueMessageDAO, LeagueDAO leagueDAO, UserDAO userDAO) {
        this.leagueMessageDAO = leagueMessageDAO;
        this.leagueDAO = leagueDAO;
        this.userDAO = userDAO;
    }

    /**
     * Creates and saves a new message to the league's message board.
     * This method fetches the associated {@link League} and {@link User} (author) entities
     * based on the provided DTO before persisting the message to the database.
     *
     * @param dto the data transfer object containing the message content, author ID, and league ID via {@link LeagueMessageRequestDTO}
     */
    @Override
    @Transactional
    public void saveMessage(LeagueMessageRequestDTO dto) {
        LeagueMessage message = new LeagueMessage();
        message.setContent(dto.getContent());

        League league = leagueDAO.findLeagueById(dto.getLeagueId());
        User author = userDAO.findUserById(dto.getAuthorId());

        message.setLeague(league);
        message.setAuthor(author);

        leagueMessageDAO.save(message);
    }

    /**
     * Retrieves all messages posted in a specific league.
     * The retrieved entities are mapped to {@link LeagueMessageDTO} objects to safely expose
     * the necessary data to the client (e.g., author name, content, creation timestamp).
     *
     * @param leagueId the unique identifier of the league
     * @return a list of {@link LeagueMessageDTO} objects representing the league's message history
     */
    @Override
    public List<LeagueMessageDTO> findMessagesByLeagueId(int leagueId) {
        List<LeagueMessage> messages = leagueMessageDAO.findMessagesByLeagueId(leagueId);

        return messages.stream()
                .map(m -> new LeagueMessageDTO(
                        m.getId(),
                        m.getAuthor().getId(),
                        m.getAuthor().getUsername(),
                        m.getContent(),
                        m.getCreatedAt()
                ))
                .collect(Collectors.toList());
    }
}