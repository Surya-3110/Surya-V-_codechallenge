package com.cricket.management.service;

import com.cricket.management.dto.PlayerDTO;
import java.util.List;

public interface PlayerService {
    PlayerDTO createPlayer(PlayerDTO dto);
    PlayerDTO updatePlayer(Long playerId, PlayerDTO dto);
    List<PlayerDTO> getAllPlayers();
    PlayerDTO getPlayerById(Long playerId);
    void deletePlayer(Long playerId);
    List<PlayerDTO> getPlayersByCountry(String countryName);
}