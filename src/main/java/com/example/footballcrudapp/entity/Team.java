package com.example.footballcrudapp.entity;

import jakarta.persistence.*;
//dfasfdsa
@Entity
@Table(name="PL_TEAMS")
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="team_id")
    private Integer teamId;

    @Column(name="team_name", nullable = false)
    private String teamName;

    @Column(name="city")
    private String city;

    @Column(name="stadium")
    private String stadium;

    @Column(name="stadium_capacity")
    private Integer stadiumCapacity;

    @Column(name="manager_name")
    private String managerName;

    @Column(name="league_position")
    private Integer leaguePosition;

    public Team() {
    }

    public Team(String teamName, String city, String stadiumName, Integer stadiumCapacity, String managerName, Integer leaguePosition) {
        this.teamName = teamName;
        this.city = city;
        this.stadium = stadiumName;
        this.stadiumCapacity = stadiumCapacity;
        this.managerName = managerName;
        this.leaguePosition = leaguePosition;
    }

    public Integer getTeamId() {
        return teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public void setTeamId(Integer teamId) {
        this.teamId = teamId;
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
