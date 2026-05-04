package com.example.footballcrudapp.entity;

import jakarta.persistence.*;
//For git..a commentsdafsdaf
@Entity
@Table(name="PL_PLAYERS")
public class Player {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    @Column(name="player_id")
    private Integer playerId;

    @Column(name="player_name", nullable = false)
    private String playerName;

    @Column(name="position")
    private String position;

    @Column(name="nationality")
    private String nationality;

    @Column(name="is_captain", length = 1)
    private String isCaptain = "N";

    public Player() {
    }

    public Player(Team team, String playerName, String position, String nationality, String isCaptain) {
        this.team = team;
        this.playerName = playerName;
        this.position = position;
        this.nationality = nationality;
        this.isCaptain = isCaptain;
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
    
    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    @ManyToOne
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;
}
