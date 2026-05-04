package com.example.footballcrudapp.service;

import com.example.footballcrudapp.dto.TeamCreateDTO;
import com.example.footballcrudapp.dto.TeamDTO;
import com.example.footballcrudapp.dto.TeamUpdateDTO;
import com.example.footballcrudapp.dto.UpdateManagerDTO;
import com.example.footballcrudapp.entity.Team;
import com.example.footballcrudapp.exception.FootballCrudException;
import com.example.footballcrudapp.mapper.TeamMapper;
import com.example.footballcrudapp.repository.TeamRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Slf4j
@Service
public class TeamService {

    private final TeamRepository teamRepository;
    private final TeamMapper teamMapper;

    public TeamService(TeamRepository teamRepository, TeamMapper teamMapper) {
        this.teamRepository = teamRepository;
        this.teamMapper = teamMapper;
    }

    @Cacheable(value = "teams", key = "'all'")
    public List<TeamDTO> getAllTeams() {
        log.debug("[getAllTeams] Fetching all teams");
        List<TeamDTO> result = teamMapper.toDTOList(teamRepository.findAll());
        log.info("[getAllTeams] Returned {} teams", result.size());
        return result;
    }

    @Cacheable(value = "teams", key = "#id")
    public TeamDTO getTeamById(Integer id) {
        log.debug("[getTeamById] Searching for team with id={}", id);
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new FootballCrudException.TeamNotFound(id));
        log.info("[getTeamById] Team found: id={}, name={}", id, team.getTeamName());
        return teamMapper.toDTO(team);
    }

    @Cacheable(value = "teams", key = "'name:' + #teamName")
    public TeamDTO getTeamByName(String teamName) {
        log.debug("[getTeamByName] Searching for team with name={}", teamName);
        Team team = teamRepository.findByTeamName(teamName);
        if (team == null) throw new FootballCrudException.TeamNotFound(teamName);
        log.info("[getTeamByName] Team found: {}", teamName);
        return teamMapper.toDTO(team);
    }

    @Cacheable(value = "teams", key = "'city:' + #city")
    public List<TeamDTO> getTeamsByCity(String city) {
        log.debug("[getTeamsByCity] Searching for teams in city={}", city);
        List<TeamDTO> result = teamMapper.toDTOList(teamRepository.findByCity(city));
        log.info("[getTeamsByCity] Found {} teams in city={}", result.size(), city);
        return result;
    }

    @Cacheable(value = "teams", key = "'stadium:' + #stadium")
    public TeamDTO getTeamByStadium(String stadium) {
        log.debug("[getTeamByStadium] Searching for team with stadium={}", stadium);
        Team team = teamRepository.findByStadium(stadium);
        if (team == null) throw new FootballCrudException.TeamNotFound(stadium);
        log.info("[getTeamByStadium] Team found for stadium={}", stadium);
        return teamMapper.toDTO(team);
    }

    @Cacheable(value = "teams", key = "'manager:' + #managerName")
    public TeamDTO getTeamByManager(String managerName) {
        log.debug("[getTeamByManager] Searching for team with manager={}", managerName);
        Team team = teamRepository.findByManagerName(managerName);
        if (team == null) throw new FootballCrudException.TeamNotFound(managerName);
        log.info("[getTeamByManager] Team found for manager={}", managerName);
        return teamMapper.toDTO(team);
    }

    @Cacheable(value = "teams", key = "'position:' + #position")
    public TeamDTO getTeamByPosition(Integer position) {
        log.debug("[getTeamByPosition] Searching for team at position={}", position);
        Team team = teamRepository.findByLeaguePosition(position);
        if (team == null) throw new FootballCrudException.TeamNotFound("position " + position);
        log.info("[getTeamByPosition] Team found at position={}: {}", position, team.getTeamName());
        return teamMapper.toDTO(team);
    }

    @CacheEvict(value = "teams", allEntries = true)
    @Transactional
    public TeamDTO createTeam(TeamCreateDTO teamCreateDTO) {
        log.info("[createTeam] Creating new team: {}", teamCreateDTO.getTeamName());
        if (teamRepository.findByTeamName(teamCreateDTO.getTeamName()) != null) {
            log.warn("[createTeam] Team already exists with name: {}", teamCreateDTO.getTeamName());
            throw new FootballCrudException.TeamAlreadyExists(teamCreateDTO.getTeamName());
        }
        Team existingWithManager = teamRepository.findByManagerName(teamCreateDTO.getManagerName());
        if (existingWithManager != null) {
            log.warn("[createTeam] Manager '{}' is already assigned to team: {}", teamCreateDTO.getManagerName(), existingWithManager.getTeamName());
            throw new FootballCrudException.ManagerAlreadyAssigned(
                teamCreateDTO.getManagerName(), existingWithManager.getTeamName()
            );
        }
        Team team = teamMapper.toEntity(teamCreateDTO);
        TeamDTO saved = teamMapper.toDTO(teamRepository.save(team));
        log.info("[createTeam] Team created successfully: name={}", saved.getTeamName());
        return saved;
    }

    @CacheEvict(value = "teams", allEntries = true)
    @Transactional
    public TeamDTO updateTeam(Integer id, TeamUpdateDTO teamUpdateDTO) {
        log.info("[updateTeam] Updating team with id={}", id);
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new FootballCrudException.TeamNotFound(id));
        teamMapper.updateEntityFromDTO(team, teamUpdateDTO);
        TeamDTO result = teamMapper.toDTO(teamRepository.save(team));
        log.info("[updateTeam] Team updated successfully: id={}", id);
        return result;
    }

    @CacheEvict(value = "teams", allEntries = true)
    @Transactional
    public TeamDTO updateManager(String teamName, UpdateManagerDTO updateManagerDTO) {
        log.info("[updateManager] Updating manager for team '{}'", teamName);
        Team team = teamRepository.findByTeamName(teamName);
        if (team == null) throw new FootballCrudException.TeamNotFound(teamName);

        Team existingWithManager = teamRepository.findByManagerName(updateManagerDTO.getManagerName());
        if (existingWithManager != null && !existingWithManager.getTeamId().equals(team.getTeamId())) {
            log.warn("[updateManager] Manager '{}' is already assigned to team '{}'", updateManagerDTO.getManagerName(), existingWithManager.getTeamName());
            throw new FootballCrudException.ManagerAlreadyAssigned(
                updateManagerDTO.getManagerName(), existingWithManager.getTeamName()
            );
        }

        teamMapper.updateManager(team, updateManagerDTO.getManagerName());
        TeamDTO result = teamMapper.toDTO(teamRepository.save(team));
        log.info("[updateManager] Manager updated successfully: team='{}', manager='{}'", teamName, updateManagerDTO.getManagerName());
        return result;
    }

    @CacheEvict(value = "teams", allEntries = true)
    @Transactional
    public boolean deleteTeamById(Integer id) {
        log.info("[deleteTeamById] Deleting team with id={}", id);
        if (!teamRepository.existsById(id)) {
            log.warn("[deleteTeamById] Team not found with id={}", id);
            throw new FootballCrudException.TeamNotFound(id);
        }
        teamRepository.deleteById(id);
        log.info("[deleteTeamById] Team deleted successfully: id={}", id);
        return true;
    }

    @CacheEvict(value = "teams", allEntries = true)
    @Transactional
    public boolean deleteTeamByName(String teamName) {
        log.info("[deleteTeamByName] Deleting team with name={}", teamName);
        Team team = teamRepository.findByTeamName(teamName);
        if (team == null) {
            log.warn("[deleteTeamByName] Team not found with name={}", teamName);
            throw new FootballCrudException.TeamNotFound(teamName);
        }
        teamRepository.delete(team);
        log.info("[deleteTeamByName] Team deleted successfully: {}", teamName);
        return true;
    }

    @CacheEvict(value = "teams", allEntries = true)
    @Transactional
    public TeamDTO updateLeaguePositionWithValidation(String teamName, Integer newPosition) {
        log.info("[updateLeaguePosition] Updating position for '{}' -> position {}", teamName, newPosition);
        Team team = teamRepository.findByTeamName(teamName);
        if (team == null) throw new FootballCrudException.TeamNotFound(teamName);

        if (newPosition < 1 || newPosition > 20) {
            log.warn("[updateLeaguePosition] Invalid league position: {}", newPosition);
            throw new FootballCrudException.InvalidLeaguePosition(newPosition);
        }

        if (newPosition <= 4 && team.getStadiumCapacity() < 50000) {
            log.warn("[updateLeaguePosition] Stadium '{}' insufficient for UCL: {} seats (minimum 50000)", team.getStadium(), team.getStadiumCapacity());
            throw new FootballCrudException.StadiumCapacityTooSmall(
                teamName, team.getStadium(), team.getStadiumCapacity()
            );
        }

        Integer oldPosition = team.getLeaguePosition();
        Team existingTeamOnPosition = teamRepository.findByLeaguePosition(newPosition);
        if (existingTeamOnPosition != null && !existingTeamOnPosition.getTeamId().equals(team.getTeamId())) {
            log.debug("[updateLeaguePosition] Swapping positions: '{}' (pos {}) <-> '{}' (pos {})", teamName, newPosition, existingTeamOnPosition.getTeamName(), oldPosition);
            existingTeamOnPosition.setLeaguePosition(oldPosition);
            teamRepository.save(existingTeamOnPosition);
        }

        team.setLeaguePosition(newPosition);
        TeamDTO result = teamMapper.toDTO(teamRepository.save(team));
        log.info("[updateLeaguePosition] Position updated successfully: '{}' at position {}", teamName, newPosition);
        return result;
    }

    @Cacheable(value = "teams", key = "'top:' + #limit")
    public List<TeamDTO> getTopTeamsByCriteria(int limit) {
        log.debug("[getTopTeamsByCriteria] Fetching top {} teams", limit);
        List<TeamDTO> result = teamRepository.findAll().stream()
            .filter(t -> t.getLeaguePosition() != null)
            .filter(t -> t.getStadiumCapacity() != null)
            .filter(t -> t.getManagerName() != null)
            .sorted(Comparator
                .comparing(Team::getLeaguePosition)
                .thenComparing(Comparator.comparing(Team::getStadiumCapacity).reversed()))
            .limit(limit)
            .map(teamMapper::toDTO)
            .toList();
        log.info("[getTopTeamsByCriteria] Returned {} teams from top {}", result.size(), limit);
        return result;
    }
}
