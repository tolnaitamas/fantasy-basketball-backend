package io.github.tolnaitamas.fantasybasketball.controller;

import io.github.tolnaitamas.fantasybasketball.dto.LeagueMessageDTO;
import io.github.tolnaitamas.fantasybasketball.dto.LeagueMessageRequestDTO;
import io.github.tolnaitamas.fantasybasketball.service.LeagueMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for managing league messages in fantasy basketball.
 * This class provides endpoints for saving new messages to a league's message board
 * and retrieving all messages associated with a specific league.
 */
@RestController
@RequestMapping("/api/messages")
public class LeagueMessageController {

    private final LeagueMessageService leagueMessageService;

    /**
     * Constructor for instantiating the {@link LeagueMessageController}.
     *
     * @param leagueMessageService the service that implements the business logic for league messages
     */
    @Autowired
    public LeagueMessageController(LeagueMessageService leagueMessageService) {
        this.leagueMessageService = leagueMessageService;
    }

    /**
     * Processes a request to save a new message to the league's message board.
     *
     * @param messageDTO the data transfer object containing the message details (e.g., league ID, author ID, content) via {@link LeagueMessageRequestDTO}
     * @return an HTTP 200 OK with a success message upon successful save
     */
    @PostMapping("/save")
    public ResponseEntity<String> saveMessage(@RequestBody LeagueMessageRequestDTO messageDTO) {
        leagueMessageService.saveMessage(messageDTO);
        return ResponseEntity.ok("Üzenet sikeresen elmentve!");
    }

    /**
     * Retrieves all messages associated with a specific league.
     *
     * @param leagueId the unique identifier of the league whose messages are to be retrieved
     * @return a {@link ResponseEntity} containing a list of {@link LeagueMessageDTO} objects and an HTTP 200 OK status
     */
    @GetMapping("/league/{leagueId}")
    public ResponseEntity<List<LeagueMessageDTO>> findMessagesByLeagueId(@PathVariable int leagueId) {
        List<LeagueMessageDTO> messages = leagueMessageService.findMessagesByLeagueId(leagueId);
        return ResponseEntity.ok(messages);
    }
}