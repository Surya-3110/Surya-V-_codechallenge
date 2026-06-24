package com.cricket.management.service.impl;

import com.cricket.management.dto.PlayerDTO;
import com.cricket.management.entity.Player;
import com.cricket.management.exception.ResourceNotFoundException;
import com.cricket.management.repository.PlayerRepository;
import com.cricket.management.service.PlayerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlayerServiceImpl implements PlayerService {

    private final PlayerRepository repository;

    public PlayerServiceImpl(PlayerRepository repository) {
        this.repository = repository;
    }

    @Override
    public PlayerDTO createPlayer(PlayerDTO dto) {
        Player player = new Player();
        player.setPlayerId(dto.getPlayerId());
        player.setPlayerName(dto.getPlayerName());
        player.setJerseyNumber(dto.getJerseyNumber());
        player.setRole(dto.getRole());
        player.setTotalMatches(dto.getTotalMatches());
        player.setTeamName(dto.getTeamName());
        player.setCountryStateName(dto.getCountryStateName());
        player.setDescription(dto.getDescription());

        Player saved = repository.save(player);
        return convertToDTO(saved);
    }

    @Override
    public List<PlayerDTO> getAllPlayers() {
        return repository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PlayerDTO getPlayerById(Long playerId) {
        Player player = repository.findById(playerId)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with ID: " + playerId));
        return convertToDTO(player);
    }

    @Override
    public PlayerDTO updatePlayer(Long playerId, PlayerDTO dto) {
        Player player = repository.findById(playerId)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with ID: " + playerId));
        
        player.setPlayerName(dto.getPlayerName());
        player.setJerseyNumber(dto.getJerseyNumber());
        player.setRole(dto.getRole());
        player.setTotalMatches(dto.getTotalMatches());
        player.setTeamName(dto.getTeamName());
        player.setCountryStateName(dto.getCountryStateName());
        player.setDescription(dto.getDescription());

        Player updated = repository.save(player);
        return convertToDTO(updated);
    }

    @Override
    public void deletePlayer(Long playerId) {
        Player player = repository.findById(playerId)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with ID: " + playerId));
        repository.delete(player);
    }

    private PlayerDTO convertToDTO(Player player) {
        PlayerDTO dto = new PlayerDTO();
        dto.setPlayerId(player.getPlayerId());
        dto.setPlayerName(player.getPlayerName());
        dto.setJerseyNumber(player.getJerseyNumber());
        dto.setRole(player.getRole());
        dto.setTotalMatches(player.getTotalMatches());
        dto.setTeamName(player.getTeamName());
        dto.setCountryStateName(player.getCountryStateName());
        dto.setDescription(player.getDescription());
        return dto;
    }
}