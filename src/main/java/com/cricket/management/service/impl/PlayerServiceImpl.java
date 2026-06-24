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

    private final PlayerRepository playerRepository;

    public PlayerServiceImpl(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Override
    public PlayerDTO createPlayer(PlayerDTO dto) {
        Player player = convertToEntity(dto);
        Player savedPlayer = playerRepository.save(player);
        return convertToDTO(savedPlayer);
    }

    @Override
    public PlayerDTO updatePlayer(Long playerId, PlayerDTO dto) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with id: " + playerId));

        player.setPlayerName(dto.getPlayerName());
        player.setJerseyNumber(dto.getJerseyNumber());
        player.setRole(dto.getRole());
        player.setTotalMatches(dto.getTotalMatches());
        player.setTeamName(dto.getTeamName());
        player.setCountryStateName(dto.getCountryStateName());
        player.setDescription(dto.getDescription());

        Player updatedPlayer = playerRepository.save(player);
        return convertToDTO(updatedPlayer);
    }

    @Override
    public List<PlayerDTO> getAllPlayers() {
        List<Player> players = playerRepository.findAll();
        return players.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Override
    public PlayerDTO getPlayerById(Long playerId) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with id: " + playerId));
        return convertToDTO(player);
    }

    @Override
    public void deletePlayer(Long playerId) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found with id: " + playerId));
        playerRepository.delete(player);
    }

    @Override
    public List<PlayerDTO> getPlayersByCountry(String countryName) {
        List<Player> players = playerRepository.findByCountryStateName(countryName);
        return players.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private PlayerDTO convertToDTO(Player player) {
        return new PlayerDTO(
                player.getPlayerId(),
                player.getPlayerName(),
                player.getJerseyNumber(),
                player.getRole(),
                player.getTotalMatches(),
                player.getTeamName(),
                player.getCountryStateName(),
                player.getDescription()
        );
    }

    private Player convertToEntity(PlayerDTO dto) {
        return new Player(
                dto.getPlayerId(),
                dto.getPlayerName(),
                dto.getJerseyNumber(),
                dto.getRole(),
                dto.getTotalMatches(),
                dto.getTeamName(),
                dto.getCountryStateName(),
                dto.getDescription()
        );
    }
}