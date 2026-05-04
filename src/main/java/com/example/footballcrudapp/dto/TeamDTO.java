package com.example.footballcrudapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

@Schema(
    description = "Data Transfer Object for team response data",
    example = "{\"teamName\":\"Liverpool\",\"city\":\"Liverpool\",\"stadium\":\"Anfield\",\"managerName\":\"Arne Slot\",\"leaguePosition\":1,\"stadiumCapacity\":61276}"
)
public class TeamDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "Name of the football team", example = "Liverpool", accessMode = Schema.AccessMode.READ_ONLY)
    private String teamName;
    
    @Schema(description = "City where the team is based", example = "Liverpool")
    private String city;
    
    @Schema(description = "Name of the team's home stadium", example = "Anfield")
    private String stadium;
    
    @Schema(description = "Name of the team's current manager/coach", example = "Arne Slot")
    private String managerName;
    
    @Schema(description = "Current position in the league table", example = "1", minimum = "1", maximum = "20")
    private Integer leaguePosition;
    
    @Schema(description = "Maximum seating capacity of the stadium", example = "61276", minimum = "0")
    private Integer stadiumCapacity;

    public TeamDTO(){

    }

    public TeamDTO(String teamName, String city, String stadium, String managerName, Integer leaguePosition, Integer stadiumCapacity) {
        this.teamName = teamName;
        this.city = city;
        this.stadium = stadium;
        this.managerName = managerName;
        this.leaguePosition = leaguePosition;
        this.stadiumCapacity = stadiumCapacity;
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

    public Integer getStadiumCapacity() {
        return stadiumCapacity;
    }

    public void setStadiumCapacity(Integer stadiumCapacity) {
        this.stadiumCapacity = stadiumCapacity;
    }
}
