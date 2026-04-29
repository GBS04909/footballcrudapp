package com.example.footballcrudapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Schema(description = "DTO for updating team information (all fields optional)")
public class TeamUpdateDTO {

    @Size(min = 2, max = 100, message = "Team name must be between 2 and 100 characters")
    @Schema(description = "Team name (optional)", example = "Chelsea FC")
    private String teamName;

    @Size(min = 2, max = 100, message = "City must be between 2 and 100 characters")
    @Schema(description = "City (optional)", example = "London")
    private String city;

    @Size(min = 2, max = 100, message = "Stadium name must be between 2 and 100 characters")
    @Schema(description = "Stadium name (optional)", example = "Stamford Bridge")
    private String stadium;

    @Min(value = 1000, message = "Stadium capacity must be at least 1,000")
    @Max(value = 200000, message = "Stadium capacity cannot exceed 200,000")
    @Schema(description = "Stadium capacity (optional)", example = "40341")
    private Integer stadiumCapacity;

    @Size(min = 2, max = 100, message = "Manager name must be between 2 and 100 characters")
    @Schema(description = "Manager name (optional)", example = "Mauricio Pochettino")
    private String managerName;

    @Min(value = 1, message = "League position must be at least 1")
    //@Max(value = 20, message = "League position cannot exceed 20")// Assuming a league with 20 teams..it is commented out to allow forflexibility in case of league expansion in the future
    @Schema(description = "League position 1-20 (optional)", example = "6")
    private Integer leaguePosition;

    public TeamUpdateDTO(String teamName, String city, String stadium, Integer stadiumCapacity, String managerName, Integer leaguePosition) {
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
