package com.example.footballcrudapp.service;

import com.example.footballcrudapp.dto.PlayerCreateDTO;
import com.example.footballcrudapp.dto.PlayerDTO;
import com.example.footballcrudapp.dto.PlayerUpdateDTO;
import com.example.footballcrudapp.entity.Player;
import com.example.footballcrudapp.entity.Team;
import com.example.footballcrudapp.exception.FootballCrudException;
import com.example.footballcrudapp.mapper.PlayerMapper;
import com.example.footballcrudapp.repository.PlayerRepository;
import com.example.footballcrudapp.repository.TeamRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;
    private final PlayerMapper playerMapper;

    public PlayerService(PlayerRepository playerRepository, TeamRepository teamRepository, PlayerMapper playerMapper) {
        this.playerRepository = playerRepository;
        this.teamRepository = teamRepository;
        this.playerMapper = playerMapper;
    }

    @Cacheable(value="players", key = "'all'")
    public List<PlayerDTO> getAllPlayers() {
        log.debug("[getAllPlayers] Fetching all players");
        List<PlayerDTO> result = playerMapper.toDTOList(playerRepository.findAll());
        log.info("[getAllPlayers] Returned {} players", result.size());
        return result;
    }

    @Cacheable(value="players", key = "#id")
    public PlayerDTO getPlayerById(Integer id) {
        log.debug("[getPlayerById] Searching for player with id={}", id);
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new FootballCrudException.PlayerNotFound(id));
        log.info("[getPlayerById] Player found: id={}, name={}", id, player.getPlayerName());
        return playerMapper.toDTO(player);
    }

    public PlayerDTO getPlayerByName(String playerName) {
        log.debug("[getPlayerByName] Searching for player with name={}", playerName);
        Player player = playerRepository.findByPlayerName(playerName);
        if (player == null) throw new FootballCrudException.PlayerNotFound(playerName);
        log.info("[getPlayerByName] Player found: {}", playerName);
        return playerMapper.toDTO(player);
    }

    @Cacheable(value="players", key = "'captains'")
    public List<PlayerDTO> getCaptains() {
        log.debug("[getCaptains] Fetching all captains");
        List<PlayerDTO> result = playerMapper.toDTOList(playerRepository.findByIsCaptain("Y"));
        log.info("[getCaptains] Returned {} captains", result.size());
        return result;
    }

    @Cacheable(value="players", key = "'position:' + #position")
    public List<PlayerDTO> getPlayersByPosition(String position) {
        log.debug("[getPlayersByPosition] Searching for players at position={}", position);
        List<PlayerDTO> result = playerMapper.toDTOList(playerRepository.findByPosition(position));
        log.info("[getPlayersByPosition] Found {} players at position={}", result.size(), position);
        return result;
    }

    @Cacheable(value = "players", key = "'team:' + #teamName")
    public List<PlayerDTO> getPlayersByTeam(String teamName) {
        log.debug("[getPlayersByTeam] Searching for players in team={}", teamName);
        List<PlayerDTO> result = playerMapper.toDTOList(playerRepository.findByTeam_TeamName(teamName));
        log.info("[getPlayersByTeam] Found {} players in team={}", result.size(), teamName);
        return result;
    }

    @Cacheable(value = "players", key = "'captains:position:' + #position")
    public List<PlayerDTO> getCaptainsByPosition(String position) {
        log.debug("[getCaptainsByPosition] Searching for captains at position={}", position);
        List<Player> players = playerRepository.findByPosition(position).stream()
            .filter(p -> "Y".equalsIgnoreCase(p.getIsCaptain()))
            .toList();
        log.info("[getCaptainsByPosition] Found {} captains at position={}", players.size(), position);
        return playerMapper.toDTOList(players);
    }

    @CacheEvict(value="players", allEntries = true)
    @Transactional
    public PlayerDTO createPlayer(PlayerCreateDTO playerDTO) {
        log.info("[createPlayer] Creating new player: {}", playerDTO.getPlayerName());
        if (playerRepository.findByPlayerName(playerDTO.getPlayerName()) != null) {
            log.warn("[createPlayer] Player already exists with name: {}", playerDTO.getPlayerName());
            throw new FootballCrudException.PlayerAlreadyExists(playerDTO.getPlayerName());
        }
        Team team = teamRepository.findById(playerDTO.getTeamId())
                .orElseThrow(() -> new FootballCrudException.TeamNotFound(playerDTO.getTeamId()));

        Player player = playerMapper.toEntity(playerDTO);
        player.setTeam(team);
        PlayerDTO saved = playerMapper.toDTO(playerRepository.save(player));
        log.info("[createPlayer] Player created successfully: id={}, name={}, team={}", saved.getPlayerId(), saved.getPlayerName(), team.getTeamName());
        return saved;
    }

    @CacheEvict(value = "players", allEntries = true)
    @Transactional
    public PlayerDTO updatePlayer(Integer id, PlayerUpdateDTO playerDTO) {
        log.info("[updatePlayer] Updating player with id={}", id);
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new FootballCrudException.PlayerNotFound(id));

        playerMapper.updateEntityFromDTO(player, playerDTO);

        if (playerDTO.getTeamId() != null) {
            Team team = teamRepository.findById(playerDTO.getTeamId())
                    .orElseThrow(() -> new FootballCrudException.TeamNotFound(playerDTO.getTeamId()));
            player.setTeam(team);
            log.debug("[updatePlayer] Player id={} transferred to team id={}", id, playerDTO.getTeamId());
        }
        PlayerDTO result = playerMapper.toDTO(playerRepository.save(player));
        log.info("[updatePlayer] Player updated successfully: id={}", id);
        return result;
    }

    @CacheEvict(value = "players", allEntries = true)
    @Transactional
    public PlayerDTO updatePlayerByName(String playerName, PlayerUpdateDTO playerDTO) {
        log.info("[updatePlayerByName] Updating player with name={}", playerName);
        Player player = playerRepository.findByPlayerName(playerName);
        if (player == null) throw new FootballCrudException.PlayerNotFound(playerName);

        playerMapper.updateEntityFromDTO(player, playerDTO);

        if (playerDTO.getTeamId() != null) {
            Team team = teamRepository.findById(playerDTO.getTeamId())
                    .orElseThrow(() -> new FootballCrudException.TeamNotFound(playerDTO.getTeamId()));
            player.setTeam(team);
            log.debug("[updatePlayerByName] Player '{}' transferred to team id={}", playerName, playerDTO.getTeamId());
        }
        PlayerDTO result = playerMapper.toDTO(playerRepository.save(player));
        log.info("[updatePlayerByName] Player updated successfully: {}", playerName);
        return result;
    }

    @CacheEvict(value = "players", allEntries = true)
    @Transactional
    public boolean deletePlayerById(Integer id) {
        log.info("[deletePlayerById] Deleting player with id={}", id);
        if (!playerRepository.existsById(id)) {
            log.warn("[deletePlayerById] Player not found with id={}", id);
            throw new FootballCrudException.PlayerNotFound(id);
        }
        playerRepository.deleteById(id);
        log.info("[deletePlayerById] Player deleted successfully: id={}", id);
        return true;
    }

    @CacheEvict(value = "players", allEntries = true)
    @Transactional
    public boolean deletePlayerByName(String playerName) {
        log.info("[deletePlayerByName] Deleting player with name={}", playerName);
        Player player = playerRepository.findByPlayerName(playerName);
        if (player == null) {
            log.warn("[deletePlayerByName] Player not found with name={}", playerName);
            throw new FootballCrudException.PlayerNotFound(playerName);
        }
        playerRepository.delete(player);
        log.info("[deletePlayerByName] Player deleted successfully: {}", playerName);
        return true;
    }
}