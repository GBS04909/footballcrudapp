package com.example.footballcrudapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(
    description = "Data Transfer Object for creating a new player",
    example = "{\"playerName\":\"Cristiano Ronaldo\",\"position\":\"FWD\",\"nationality\":\"Portugal\",\"isCaptain\":\"N\",\"teamId\":1}"
)
public class PlayerCreateDTO {

    @NotBlank(message = "Player name is required")
    @Size(min = 2, max = 100, message = "Player name must be between 2 and 100 characters")
    @Schema(description = "Full name of the player", example = "Cristiano Ronaldo", required = true, minLength = 2, maxLength = 100)
    private String playerName;

    @NotBlank(message = "Position is required")
    @Pattern(regexp = "^(GK|DEF|MID|FWD)$", message = "Position must be one of: GK, DEF, MID, FWD")
    @Schema(description = "Player's position on the field", example = "FWD", required = true, allowableValues = {"GK", "DEF", "MID", "FWD"})
    private String position;

    @NotBlank(message = "Nationality is required")
    @Size(min = 2, max = 50, message = "Nationality must be between 2 and 50 characters")
    @Schema(description = "Player's nationality/country", example = "Portugal", required = true)
    private String nationality;

    @NotBlank(message = "isCaptain is required")
    @Pattern(regexp = "^(Y|N)$", message = "isCaptain must be Y or N")
    @Schema(description = "Indicates if the player is a team captain", example = "N", required = true, allowableValues = {"Y", "N"})
    private String isCaptain;

    @NotNull(message = "Team ID is required")
    @Min(value = 1, message = "Team ID must be a positive number")
    @Schema(description = "ID of the team to assign the player to", example = "1", required = true, minimum = "1")
    private Integer teamId;

    public PlayerCreateDTO() {
    }

    public PlayerCreateDTO(String playerName, String position, String nationality, String isCaptain, Integer teamId) {
        this.playerName = playerName;
        this.position = position;
        this.nationality = nationality;
        this.isCaptain = isCaptain;
        this.teamId = teamId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getIsCaptain() {
        return isCaptain;
    }

    public void setIsCaptain(String isCaptain) {
        this.isCaptain = isCaptain;
    }

    public Integer getTeamId() {
        return teamId;
    }

    public void setTeamId(Integer teamId) {
        this.teamId = teamId;
    }
}
