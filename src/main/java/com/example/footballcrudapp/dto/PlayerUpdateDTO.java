package com.example.footballcrudapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(
    description = "Data Transfer Object for updating player information (all fields optional - partial update supported)",
    example = "{\"position\":\"MID\",\"nationality\":\"England\",\"isCaptain\":\"Y\",\"teamId\":2}"
)
public class PlayerUpdateDTO {
    
    @Pattern(regexp = "^(GK|DEF|MID|FWD)$", message = "Position must be one of: GK, DEF, MID, FWD")
    @Schema(description = "Updated player position (optional)", example = "MID", allowableValues = {"GK", "DEF", "MID", "FWD"})
    private String position;
    
    @Size(min = 2, max = 50, message = "Nationality must be between 2 and 50 characters")
    @Schema(description = "Updated player nationality (optional)", example = "England")
    private String nationality;
    
    @Pattern(regexp = "^(Y|N)$", message = "isCaptain must be Y or N")
    @Schema(description = "Update captain status (optional)", example = "Y", allowableValues = {"Y", "N"})
    private String isCaptain;
    
    @Min(value = 1, message = "Team ID must be a positive number")
    @Schema(description = "ID of new team to transfer player to (optional)", example = "2", minimum = "1")
    private Integer teamId;

    public PlayerUpdateDTO() {
    }

    public PlayerUpdateDTO(String position, String nationality, String isCaptain, Integer teamId) {
        this.position = position;
        this.nationality = nationality;
        this.isCaptain = isCaptain;
        this.teamId = teamId;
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
