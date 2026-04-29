package com.example.footballcrudapp.repository;

import com.example.footballcrudapp.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayerRepository extends JpaRepository <Player, Integer> {
    
    List<Player> findByIsCaptain(String isCaptain);
    List<Player> findByPosition(String position);
    List<Player> findByTeam_TeamName(String teamName);
    Player findByTeam_TeamNameAndIsCaptain(String teamName, String isCaptain);
    Player findByPlayerName(String playerName);
}
