package com.example.footballcrudapp.controller;

import com.example.footballcrudapp.dto.TeamCreateDTO;
import com.example.footballcrudapp.dto.TeamDTO;
import com.example.footballcrudapp.dto.TeamUpdateDTO;
import com.example.footballcrudapp.dto.UpdateManagerDTO;
import com.example.footballcrudapp.service.TeamService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@Tag(name = "Teams", description = "Team management APIs - CRUD operations for football teams")
@RestController
@RequestMapping("api/teams")
public class TeamController {

    private final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    @Operation(summary = "Get all teams", description = "Retrieves a complete list of all football teams")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved list of teams")
    })
    @GetMapping
    public List<TeamDTO> getAllTeams() {
        log.debug("[GET /api/teams] Request to fetch all teams");
        return teamService.getAllTeams();
    }

    @Operation(summary = "Get team by ID", description = "Retrieves a specific team by its unique identifier")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Team found and returned"),
        @ApiResponse(responseCode = "404", description = "Team not found")
    })
    @GetMapping("/{id}")
    public TeamDTO getTeamById(
            @Parameter(description = "ID of the team", example = "1") @PathVariable Integer id) {
        TeamDTO team = teamService.getTeamById(id);
        if (team == null) {
            throw new RuntimeException("Team not found with id: " + id);
        }
        return team;
    }

    @Operation(summary = "Get team by name", description = "Retrieves a specific team by its name")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Team found and returned"),
        @ApiResponse(responseCode = "404", description = "Team not found")
    })
    @GetMapping("/name/{teamName}")
    public TeamDTO getTeamByTeamName(
            @Parameter(description = "Name of the team", example = "Liverpool") @PathVariable String teamName) {
        TeamDTO team = teamService.getTeamByName(teamName);
        if (team == null) {
            throw new RuntimeException("Team not found with name: " + teamName);
        }
        return team;
    }

    @Operation(summary = "Get teams by city", description = "Retrieves all teams based in a specific city")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved teams")
    })
    @GetMapping("/city/{city}")
    public List<TeamDTO> getTeamsByCity(
            @Parameter(description = "City name", example = "London") @PathVariable String city) {
        return teamService.getTeamsByCity(city);
    }

    @Operation(summary = "Get team by stadium", description = "Retrieves the team that plays in a specific stadium")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Team found and returned"),
        @ApiResponse(responseCode = "404", description = "Team not found")
    })
    @GetMapping("/stadium/{stadium}")
    public TeamDTO getTeamByStadium(
            @Parameter(description = "Stadium name", example = "Anfield") @PathVariable String stadium) {
        TeamDTO team = teamService.getTeamByStadium(stadium);
        if (team == null) {
            throw new RuntimeException("Team not found with stadium: " + stadium);
        }
        return team;
    }

    @Operation(summary = "Get team by manager", description = "Retrieves the team managed by a specific manager")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Team found and returned"),
        @ApiResponse(responseCode = "404", description = "Team not found")
    })
    @GetMapping("/manager/{manager}")
    public TeamDTO getTeamByManager(
            @Parameter(description = "Manager name", example = "Arne Slot") @PathVariable String manager) {
        TeamDTO team = teamService.getTeamByManager(manager);
        if (team == null) {
            throw new RuntimeException("Team not found with manager: " + manager);
        }
        return team;
    }

    @Operation(summary = "Get team by league position", description = "Retrieves the team at a specific league position")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Team found and returned"),
        @ApiResponse(responseCode = "404", description = "No team at this position")
    })
    @GetMapping("/position/{position}")
    public TeamDTO getTeamByPosition(
            @Parameter(description = "League position (1-20)", example = "1") @PathVariable Integer position) {
        TeamDTO team = teamService.getTeamByPosition(position);
        if (team == null) {
            throw new RuntimeException("Team not found with position: " + position);
        }
        return team;
    }

    @Operation(summary = "Create a new team", description = "Creates a new football team with the provided details")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Team created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TeamDTO createTeam(@Valid @RequestBody TeamCreateDTO team) {
        log.debug("[POST /api/teams] Request to create team: {}", team.getTeamName());
        return teamService.createTeam(team);
    }

    @Operation(summary = "Update a team", description = "Updates an existing team's details by ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Team updated successfully"),
        @ApiResponse(responseCode = "404", description = "Team not found")
    })
    @PutMapping("/{id}")
    public TeamDTO updateTeam(
            @Parameter(description = "ID of the team to update", example = "1") @PathVariable Integer id, 
            @Valid @RequestBody TeamUpdateDTO teamDetails) {
        TeamDTO updatedTeam = teamService.updateTeam(id, teamDetails);
        if (updatedTeam == null) {
            throw new RuntimeException("Team not found with id: " + id);
        }
        return updatedTeam;
    }
    
    @Operation(summary = "Update team manager", description = "Updates the manager of a team by team name")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Manager updated successfully"),
        @ApiResponse(responseCode = "404", description = "Team not found")
    })
    @PutMapping("/name/{teamName}/manager")
    public TeamDTO updateManagerOfTheTeam(
            @Parameter(description = "Name of the team", example = "Liverpool") @PathVariable String teamName, 
            @RequestBody UpdateManagerDTO updateManagerDTO) {
        TeamDTO updatedTeam = teamService.updateManager(teamName, updateManagerDTO);
        if (updatedTeam == null) {
            throw new RuntimeException("Team not found with name: " + teamName);
        }
        return updatedTeam;
    }

    @Operation(summary = "Update team league position", description = "Updates the league position of a team with Champions League validation")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Position updated successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid position or Champions League stadium requirement not met"),
        @ApiResponse(responseCode = "404", description = "Team not found")
    })
    @PutMapping("/position/{teamName}/{newPosition}")
    public TeamDTO updateTeamPosition(
            @Parameter(description = "Name of the team", example = "Liverpool") @PathVariable String teamName,
            @Parameter(description = "New league position (1-20)", example = "1") @PathVariable Integer newPosition) {
        return teamService.updateLeaguePositionWithValidation(teamName, newPosition);
    }

    @Operation(summary = "Delete a team by ID", description = "Permanently deletes a team from the database by ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Team deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Team not found")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTeam(
            @Parameter(description = "ID of the team to delete", example = "1") @PathVariable Integer id) {
        log.debug("[DELETE /api/teams/{}] Request to delete team", id);
        boolean deleted = teamService.deleteTeamById(id);
        if (!deleted) {
            throw new RuntimeException("Team not found with id: " + id);
        }
    }

    @Operation(summary = "Delete a team by name", description = "Permanently deletes a team from the database by name")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Team deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Team not found")
    })
    @DeleteMapping("/name/{teamName}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTeamByTeamName(
            @Parameter(description = "Name of the team to delete", example = "Liverpool") @PathVariable String teamName) {
        boolean deleted = teamService.deleteTeamByName(teamName);
        if (!deleted) {
            throw new RuntimeException("Team not found with name: " + teamName);
        }
    }

    @Operation(summary = "Get top teams by criteria", description = "Retrieves the top N teams sorted by league position and stadium capacity")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved top teams")
    })
    @GetMapping("/top/{limit}")
    public List<TeamDTO> getTopTeamsByCriteria(
            @Parameter(description = "Number of teams to return", example = "5") @PathVariable Integer limit) {
        return teamService.getTopTeamsByCriteria(limit);
    }
}
