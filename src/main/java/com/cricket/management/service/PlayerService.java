package com.cricket.management.service;

import com.cricket.management.dto.PlayerDTO;
import java.util.List;

public interface PlayerService {
    PlayerDTO createPlayer(PlayerDTO playerDTO);
    List<PlayerDTO> getAllPlayers();
    PlayerDTO getPlayerById(Long playerId);
    PlayerDTO updatePlayer(Long playerId, PlayerDTO playerDTO);
    void deletePlayer(Long playerId);
}