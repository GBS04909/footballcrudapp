package com.example.footballcrudapp.repository;

import com.example.footballcrudapp.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamRepository extends JpaRepository<Team, Integer> {

    Team findByTeamName(String teamName);
    List<Team> findByCity(String city);
    Team findByStadium(String stadium);
    Team findByManagerName(String manager);
    Team findByLeaguePosition(Integer leaguePosition);

}