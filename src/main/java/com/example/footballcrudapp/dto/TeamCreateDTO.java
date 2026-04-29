package com.example.footballcrudapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Schema(description = "DTO for creating a new team")
public class TeamCreateDTO {

    @NotBlank(message = "Team name is required")
    @Size(min = 2, max = 100, message = "Team name must be between 2 and 100 characters")
    @Schema(description = "Team name", example = "Manchester City", required = true)
    private String teamName;

    @NotBlank(message = "City is required")
    @Size(min = 2, max = 100, message = "City must be between 2 and 100 characters")
    @Schema(description = "City where the team is based", example = "Manchester", required = true)
    private String city;

    @NotBlank(message = "Stadium is required")
    @Size(min = 2, max = 100, message = "Stadium name must be between 2 and 100 characters")
    @Schema(description = "Stadium name", example = "Etihad Stadium", required = true)
    private String stadium;

    @NotNull(message = "Stadium capacity is required")
    @Min(value = 1000, message = "Stadium capacity must be at least 1,000")
    @Max(value = 200000, message = "Stadium capacity cannot exceed 200,000")
    @Schema(description = "Stadium capacity", example = "55000", required = true)
    private Integer stadiumCapacity;

    @NotBlank(message = "Manager name is required")
    @Size(min = 2, max = 100, message = "Manager name must be between 2 and 100 characters")
    @Schema(description = "Manager name", example = "Pep Guardiola", required = true)
    private String managerName;

    @NotNull(message = "League position is required")
    @Min(value = 1, message = "League position must be at least 1")
    @Schema(description = "League position (1-20)", example = "1", required = true)
    private Integer leaguePosition;

    public TeamCreateDTO(String teamName, String city, String stadium, Integer stadiumCapacity, String managerName, Integer leaguePosition) {
        this.teamName = teamName;
        this.city = city;
        this.stadium = stadium;
        this.stadiumCapacity = stadiumCapacity;
        this.managerName = managerName;
        this.leaguePosition = leaguePosition;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStadium() {
        return stadium;
    }

    public void setStadium(String stadium) {
        this.stadium = stadium;
    }

    public Integer getStadiumCapacity() {
        return stadiumCapacity;
    }

    public void setStadiumCapacity(Integer stadiumCapacity) {
        this.stadiumCapacity = stadiumCapacity;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public Integer getLeaguePosition() {
        return leaguePosition;
    }

    public void setLeaguePosition(Integer leaguePosition) {
        this.leaguePosition = leaguePosition;
    }
}
