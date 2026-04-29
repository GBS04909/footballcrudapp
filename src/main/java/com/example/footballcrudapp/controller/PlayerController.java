package com.example.footballcrudapp.controller;

import com.example.footballcrudapp.dto.PlayerCreateDTO;
import com.example.footballcrudapp.dto.PlayerDTO;
import com.example.footballcrudapp.dto.PlayerUpdateDTO;
import com.example.footballcrudapp.service.PlayerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@Tag(name = "Players", description = "Player management APIs - CRUD operations for football players")
@RestController
@RequestMapping("api/players")
public class PlayerController {

    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @Operation(
        summary = "Get all players",
        description = "Retrieves a complete list of all players in the database with their team information"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved list of players",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = PlayerDTO.class))
        )
    })
    @GetMapping
    public List<PlayerDTO> getAllPlayers() {
        log.debug("[GET /api/players] Request all players");
        return playerService.getAllPlayers();
    }

    @Operation(
        summary = "Get player by ID",
        description = "Retrieves a specific player by their unique identifier"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Player found and returned",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = PlayerDTO.class))
        ),
        @ApiResponse(responseCode = "404", description = "Player not found with the given ID")
    })
    @GetMapping("/{id}")
    public PlayerDTO getPlayerById(
            @Parameter(description = "Unique identifier of the player", example = "1", required = true)
            @PathVariable Integer id) {
        return playerService.getPlayerById(id);
    }

    @Operation(
        summary = "Get all team captains",
        description = "Retrieves a list of all players who are captains of their teams"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved list of captains",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = PlayerDTO.class))
        )
    })
    @GetMapping("/captains")
    public List<PlayerDTO> getCaptains() {
        return playerService.getCaptains();
    }

    @Operation(
        summary = "Get players by position",
        description = "Retrieves all players playing in a specific position (GK, DEF, MID, FWD)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved list of players in the position",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = PlayerDTO.class))
        )
    })
    @GetMapping("/position/{position}")
    public List<PlayerDTO> getPlayersByPosition(
            @Parameter(description = "Player position", example = "FWD", required = true)
            @PathVariable String position) {
        return playerService.getPlayersByPosition(position);
    }

    @Operation(
        summary = "Get players by team name",
        description = "Retrieves all players belonging to a specific team"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved list of players in the team",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = PlayerDTO.class))
        )
    })
    @GetMapping("/team/{teamName}")
    public List<PlayerDTO> getPlayersByTeam(
            @Parameter(description = "Name of the team", example = "Liverpool", required = true)
            @PathVariable String teamName) {
        return playerService.getPlayersByTeam(teamName);
    }

    @Operation(
        summary = "Get captains by position",
        description = "Retrieves all team captains playing in a specific position"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Successfully retrieved list of captains in the position",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = PlayerDTO.class))
        )
    })
    @GetMapping("/position/{position}/captains")
    public List<PlayerDTO> getCaptainsByPosition(
            @Parameter(description = "Player position", example = "DEF", required = true)
            @PathVariable String position) {
        return playerService.getCaptainsByPosition(position);
    }

    @Operation(
        summary = "Create a new player",
        description = "Creates a new player and assigns them to a team. The team must exist in the database."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "201",
            description = "Player created successfully",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = PlayerDTO.class))
        ),
        @ApiResponse(responseCode = "400", description = "Invalid input data"),
        @ApiResponse(responseCode = "404", description = "Team not found")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PlayerDTO createPlayer(@Valid @RequestBody PlayerCreateDTO playerDTO) {
        log.debug("[POST /api/players] Request create player: {}", playerDTO.getPlayerName());
        return playerService.createPlayer(playerDTO);
    }
    
    @Operation(
        summary = "Update player by ID",
        description = "Updates an existing player's details by their ID. Only provided fields will be updated."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Player updated successfully",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = PlayerDTO.class))
        ),
        @ApiResponse(responseCode = "404", description = "Player not found")
    })
    @PutMapping("/{id}")
    public PlayerDTO updatePlayer(
            @Parameter(description = "ID of the player to update", example = "1", required = true)
            @PathVariable Integer id,
            @Valid @RequestBody PlayerUpdateDTO playerDTO) {
        return playerService.updatePlayer(id, playerDTO);
    }

    @Operation(
        summary = "Update player by name",
        description = "Updates an existing player's details by their name. Only provided fields will be updated."
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Player updated successfully",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = PlayerDTO.class))
        ),
        @ApiResponse(responseCode = "404", description = "Player not found")
    })
    @PutMapping("/name/{playerName}")
    public PlayerDTO updatePlayerByName(
            @Parameter(description = "Name of the player to update", example = "Mohamed Salah", required = true)
            @PathVariable String playerName,
            @Valid @RequestBody PlayerUpdateDTO playerDTO) {
        return playerService.updatePlayerByName(playerName, playerDTO);
    }

    @Operation(
        summary = "Delete player by ID",
        description = "Permanently deletes a player from the database by their ID"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Player deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Player not found")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePlayer(
            @Parameter(description = "ID of the player to delete", example = "1", required = true)
            @PathVariable Integer id) {
        log.debug("[DELETE /api/players/{}] Request delete ", id);
        playerService.deletePlayerById(id);
    }

    @Operation(
        summary = "Delete player by name",
        description = "Permanently deletes a player from the database by their name"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Player deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Player not found")
    })
    @DeleteMapping("/name/{playerName}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePlayerByName(
            @Parameter(description = "Name of the player to delete", example = "Mohamed Salah", required = true)
            @PathVariable String playerName) {
        playerService.deletePlayerByName(playerName);
    }
}
