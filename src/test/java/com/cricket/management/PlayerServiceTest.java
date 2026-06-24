package com.cricket.management;

import com.cricket.management.dto.PlayerDTO;
import com.cricket.management.entity.Player;
import com.cricket.management.repository.PlayerRepository;
import com.cricket.management.service.impl.PlayerServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class PlayerServiceTest {

    @Mock
    private PlayerRepository repository;

    @InjectMocks
    private PlayerServiceImpl service;

    @Test
    public void testGetPlayerById_Success() {
        Player samplePlayer = new Player(7L, "MS Dhoni", 7, "Keeper", 350, "CSK", "India", "Legendary Captain");
        Mockito.when(repository.findById(7L)).thenReturn(Optional.of(samplePlayer));

        PlayerDTO found = service.getPlayerById(7L);

        assertNotNull(found);
        assertEquals("MS Dhoni", found.getPlayerName());
        assertEquals("Keeper", found.getRole());
    }
}