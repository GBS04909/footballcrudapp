package com.example.footballcrudapp.mapper;

import com.example.footballcrudapp.dto.PlayerCreateDTO;
import com.example.footballcrudapp.dto.PlayerDTO;
import com.example.footballcrudapp.dto.PlayerUpdateDTO;
import com.example.footballcrudapp.entity.Player;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PlayerMapper {

    public PlayerDTO toDTO(Player player) {
        if (player == null) {
            return null;
        }
        
        String teamName = player.getTeam() != null ? player.getTeam().getTeamName() : null;
        Integer teamId = player.getTeam() != null ? player.getTeam().getTeamId() : null;
        
        return new PlayerDTO(
            player.getPlayerId(),
            player.getPlayerName(),
            player.getPosition(),
            player.getNationality(),
            player.getIsCaptain(),
            teamName,
            teamId
        );
    }

    public List<PlayerDTO> toDTOList(List<Player> players) {
        return players.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public Player toEntity(PlayerCreateDTO createDTO) {
        if (createDTO == null) {
            return null;
        }
        
        Player player = new Player();
        player.setPlayerName(createDTO.getPlayerName());
        player.setPosition(createDTO.getPosition());
        player.setNationality(createDTO.getNationality());
        player.setIsCaptain(createDTO.getIsCaptain());
        // Team will be set by the service layer
        return player;
    }

    public void updateEntityFromDTO(Player player, PlayerUpdateDTO updateDTO) {
        if (player == null || updateDTO == null) {
            return;
        }
        
        if (updateDTO.getPosition() != null) {
            player.setPosition(updateDTO.getPosition());
        }
        if (updateDTO.getNationality() != null) {
            player.setNationality(updateDTO.getNationality());
        }
        if (updateDTO.getIsCaptain() != null) {
            player.setIsCaptain(updateDTO.getIsCaptain());
        }
        // Team will be set by the service layer if teamId is provided
    }
}

