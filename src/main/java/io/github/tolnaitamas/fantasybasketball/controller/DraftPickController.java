package io.github.tolnaitamas.fantasybasketball.controller;

import io.github.tolnaitamas.fantasybasketball.dto.DraftPickRequest;
import io.github.tolnaitamas.fantasybasketball.dto.DraftStatusDTO;
import io.github.tolnaitamas.fantasybasketball.service.impl.DraftPickServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for managing fantasy basketball draft processes.
 * This class provides endpoints for retrieving the current status of a draft
 * and for processing player selections (picks).
 */
@RestController
@RequestMapping("/api/draft")
public class DraftPickController {

    private final DraftPickServiceImpl draftService;

    /**
     * Constructor for instantiating the {@link DraftPickController}.
     *
     * @param draftService the service that implements the business logic of the draft
     */
    public DraftPickController(DraftPickServiceImpl draftService) {
        this.draftService = draftService;
    }

    /**
     * Retrieves the current draft status for a specific league.
     * Returns information such as whose turn it is, the current pick number,
     * and whether the draft process has finished.
     *
     * @param leagueId the unique identifier of the league to be queried
     * @return a {@link ResponseEntity} containing the draft status ({@link DraftStatusDTO}) and an HTTP 200 OK status
     */
    @GetMapping("/status/league/{leagueId}")
    public ResponseEntity<DraftStatusDTO> getStatus(@PathVariable int leagueId) {
        return ResponseEntity.ok(draftService.getDraftStatus(leagueId));
    }

    /**
     * Processes a draft pick request.
     * Validates whether it is the requesting user's turn and if the selected player is still available.
     * If valid, it saves the pick to the database and adds the player to the user's roster.
     *
     * @param request the request payload containing the pick details (league ID, user ID, player ID) via {@link DraftPickRequest}
     * @return an HTTP 200 OK with a success message if the pick was valid;
     * an HTTP 400 Bad Request with an error message if the pick was invalid (e.g., not the user's turn or player already taken)
     */
    @PostMapping("/pick")
    public ResponseEntity<?> makePick(@RequestBody DraftPickRequest request) {
        try {
            draftService.pickPlayer(request);
            return ResponseEntity.ok("Sikeres választás!");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}