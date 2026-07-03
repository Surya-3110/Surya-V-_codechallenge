package com.cricket.management.controller;

import com.cricket.management.dto.PlayerDTO;
import com.cricket.management.service.PlayerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/players")
@CrossOrigin(origins = "*")    
public class PlayerController {

    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @PostMapping
    public ResponseEntity<PlayerDTO> createPlayer(@Valid @RequestBody PlayerDTO dto) {
        PlayerDTO savedPlayer = playerService.createPlayer(dto);
        return new ResponseEntity<>(savedPlayer, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlayerDTO> updatePlayer(@PathVariable("id") Long playerId, @Valid @RequestBody PlayerDTO dto) {
        PlayerDTO updatedPlayer = playerService.updatePlayer(playerId, dto);
        return ResponseEntity.ok(updatedPlayer);
    }

    @GetMapping
    public ResponseEntity<List<PlayerDTO>> getAllPlayers() {
        return ResponseEntity.ok(playerService.getAllPlayers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlayerDTO> getPlayerById(@PathVariable("id") Long playerId) {
        return ResponseEntity.ok(playerService.getPlayerById(playerId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePlayer(@PathVariable("id") Long playerId) {
        playerService.deletePlayer(playerId);
        return ResponseEntity.ok("Player deleted successfully.");
    }

    @GetMapping("/search")
    public ResponseEntity<List<PlayerDTO>> getPlayersByCountry(@RequestParam("country") String country) {
        List<PlayerDTO> players = playerService.getPlayersByCountry(country);
        return ResponseEntity.ok(players);
    }
}
