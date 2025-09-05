package com.ses.player.service;

import com.ses.player.dto.PlayerDTO;
import com.ses.player.entity.Player;
import com.ses.player.exception.PlayerNotFoundException;
import com.ses.player.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlayerServiceImpl implements PlayerService {

    private final PlayerRepository playerRepository;
    private static final AtomicInteger counter = new AtomicInteger(1);

    private String generatePlayerId() {
        return String.format("P%04d", counter.getAndIncrement());
    }

    @Override
    public PlayerDTO createPlayer(PlayerDTO playerDTO) {
        String playerId = generatePlayerId();
        Player player = Player.builder()
                .playerId(playerId)
                .name(playerDTO.getName())
                .age(playerDTO.getAge())
                .position(playerDTO.getPosition())
                .teamId(playerDTO.getTeamId())
                .status("ACTIVE")
                .build();
        playerRepository.save(player);
        playerDTO.setPlayerId(playerId);
        return playerDTO;
    }

    @Override
    public PlayerDTO getPlayerById(String playerId) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new PlayerNotFoundException("Player not found with id: " + playerId));
        return mapToDTO(player);
    }

    @Override
    public List<PlayerDTO> getAllPlayers() {
        return playerRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<PlayerDTO> getPlayersByTeam(String teamId) {
        return playerRepository.findByTeamIdAndStatus(teamId, "ACTIVE")
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public PlayerDTO updatePlayer(String playerId, PlayerDTO playerDTO) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new PlayerNotFoundException("Player not found with id: " + playerId));
        player.setName(playerDTO.getName());
        player.setAge(playerDTO.getAge());
        player.setPosition(playerDTO.getPosition());
        player.setTeamId(playerDTO.getTeamId());
        player.setStatus(playerDTO.getStatus());
        playerRepository.save(player);
        return mapToDTO(player);
    }

    @Override
    public void deletePlayer(String playerId) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new PlayerNotFoundException("Player not found with id: " + playerId));
        player.setStatus("INACTIVE");  // soft delete
        playerRepository.save(player);
    }

    private PlayerDTO mapToDTO(Player player) {
        return PlayerDTO.builder()
                .playerId(player.getPlayerId())
                .name(player.getName())
                .age(player.getAge())
                .position(player.getPosition())
                .teamId(player.getTeamId())
                .status(player.getStatus())
                .build();
    }
}
