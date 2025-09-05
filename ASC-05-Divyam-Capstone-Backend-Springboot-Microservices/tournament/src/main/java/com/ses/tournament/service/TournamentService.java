package com.ses.tournament.service;

import com.ses.tournament.dto.TournamentDTO;

import java.util.List;

public interface TournamentService {
    TournamentDTO createTournament(TournamentDTO tournamentDTO);
    TournamentDTO getTournamentById(String tournamentId);
    List<TournamentDTO> getAllTournaments();
    TournamentDTO updateTournament(String tournamentId, TournamentDTO tournamentDTO);
    void deleteTournament(String tournamentId);
}
