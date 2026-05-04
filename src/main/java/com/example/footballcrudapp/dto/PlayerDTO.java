package com.example.footballcrudapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

@Schema(description = "DTO for player response data")
public class PlayerDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "Unique identifier of the player", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Integer playerId;
    
    @Schema(description = "Player full name", example = "Mohamed Salah", required = true)
    private String playerName;
    
    @Schema(description = "Player position on field", example = "FWD", allowableValues = {"GK", "DEF", "MID", "FWD"})
    private String position;
    
    @Schema(description = "Player nationality", example = "Egypt")
    private String nationality;
    
    @Schema(description = "Is the player a team captain?", example = "N", allowableValues = {"Y", "N"})
    private String isCaptain;
    
    @Schema(description = "Team name the player belongs to", example = "Liverpool")
    private String teamName;
    
    @Schema(description = "Team ID the player belongs to", example = "1")
    private Integer teamId;

    public PlayerDTO() {
    }

    public PlayerDTO(Integer playerId, String playerName, String position, String nationality, 
                     String isCaptain, String teamName, Integer teamId) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.position = position;
        this.nationality = nationality;
        this.isCaptain = isCaptain;
        this.teamName = teamName;
        this.teamId = teamId;
    }

    public Integer getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Integer playerId) {
        this.playerId = playerId;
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

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public Integer getTeamId() {
        return teamId;
    }

    public void setTeamId(Integer teamId) {
        this.teamId = teamId;
    }
}

