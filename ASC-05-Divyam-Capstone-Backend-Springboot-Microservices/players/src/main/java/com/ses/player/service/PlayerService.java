package com.ses.player.service;

import com.ses.player.dto.PlayerDTO;

import java.util.List;

public interface PlayerService {
    PlayerDTO createPlayer(PlayerDTO playerDTO);
    PlayerDTO getPlayerById(String playerId);
    List<PlayerDTO> getAllPlayers();
    List<PlayerDTO> getPlayersByTeam(String teamId);
    PlayerDTO updatePlayer(String playerId, PlayerDTO playerDTO);
    void deletePlayer(String playerId);
}
