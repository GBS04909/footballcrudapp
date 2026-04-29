package com.example.footballcrudapp.mapper;

import com.example.footballcrudapp.dto.TeamCreateDTO;
import com.example.footballcrudapp.dto.TeamDTO;
import com.example.footballcrudapp.dto.TeamUpdateDTO;
import com.example.footballcrudapp.entity.Team;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TeamMapper {

    public TeamDTO toDTO(Team team) {
        if (team == null) {
            return null;
        }
        return new TeamDTO(
                team.getTeamName(),
                team.getCity(),
                team.getStadium(),
                team.getManagerName(),
                team.getLeaguePosition(),
                team.getStadiumCapacity()
        );
    }

    public List<TeamDTO> toDTOList(List<Team> teams) {
        return teams.stream().map(this::toDTO).collect(Collectors.toList());
    }

    public Team toEntity(TeamCreateDTO createDTO) {
        if (createDTO == null) {
            return null;
        }

        Team team = new Team();
        team.setTeamName(createDTO.getTeamName());
        team.setCity(createDTO.getCity());
        team.setStadium(createDTO.getStadium());
        team.setStadiumCapacity(createDTO.getStadiumCapacity());
        team.setManagerName(createDTO.getManagerName());
        team.setLeaguePosition(createDTO.getLeaguePosition());
        return team;
    }


    public Team toEntity(TeamDTO teamDTO) {
        if (teamDTO == null) {
            return null;
        }
        Team team = new Team();
        team.setTeamName(teamDTO.getTeamName());
        team.setCity(teamDTO.getCity());
        team.setStadium(teamDTO.getStadium());
        team.setManagerName(teamDTO.getManagerName());
        team.setLeaguePosition(teamDTO.getLeaguePosition());
        team.setStadiumCapacity(teamDTO.getStadiumCapacity());
        return team;
    }

    public void updateEntityFromDTO(Team team, TeamUpdateDTO updateTeamDTO) {
        if (team == null || updateTeamDTO == null) {
            return;
        }
        if (updateTeamDTO.getTeamName() != null) {
            team.setTeamName(updateTeamDTO.getTeamName());
        }
        if (updateTeamDTO.getCity() != null) {
            team.setCity(updateTeamDTO.getCity());
        }
        if (updateTeamDTO.getStadium() != null) {
            team.setStadium(updateTeamDTO.getStadium());
        }
        if (updateTeamDTO.getStadiumCapacity() != null) {
            team.setStadiumCapacity(updateTeamDTO.getStadiumCapacity());
        }
        if (updateTeamDTO.getManagerName() != null) {
            team.setManagerName(updateTeamDTO.getManagerName());
        }
        if (updateTeamDTO.getLeaguePosition() != null) {
            team.setLeaguePosition(updateTeamDTO.getLeaguePosition());
        }
    }

    public void updateManager(Team team, String managerName) {
        if (team != null && managerName != null) {
            team.setManagerName(managerName);
        }
    }
}
