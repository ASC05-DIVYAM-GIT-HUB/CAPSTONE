package com.ses.tournament.service;

import com.ses.tournament.dto.TournamentDTO;
import com.ses.tournament.entity.Tournament;
import com.ses.tournament.exception.TournamentNotFoundException;
import com.ses.tournament.repository.TournamentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TournamentServiceImpl implements TournamentService {

    private final TournamentRepository tournamentRepository;
    private static final AtomicInteger counter = new AtomicInteger(1);

    private String generateTournamentId() {
        return String.format("TN%04d", counter.getAndIncrement());
    }

    @Override
    public TournamentDTO createTournament(TournamentDTO tournamentDTO) {
        String tournamentId = generateTournamentId();
        Tournament tournament = Tournament.builder()
                .tournamentId(tournamentId)
                .name(tournamentDTO.getName())
                .location(tournamentDTO.getLocation())
                .startDate(tournamentDTO.getStartDate())
                .endDate(tournamentDTO.getEndDate())
                .status("ACTIVE")
                .build();
        tournamentRepository.save(tournament);
        tournamentDTO.setTournamentId(tournamentId);
        return tournamentDTO;
    }

    @Override
    public TournamentDTO getTournamentById(String tournamentId) {
        Tournament tournament = tournamentRepository.findById(tournamentId)
                .orElseThrow(() -> new TournamentNotFoundException("Tournament not found with id: " + tournamentId));
        return mapToDTO(tournament);
    }

    @Override
    public List<TournamentDTO> getAllTournaments() {
        return tournamentRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TournamentDTO updateTournament(String tournamentId, TournamentDTO tournamentDTO) {
        Tournament tournament = tournamentRepository.findById(tournamentId)
                .orElseThrow(() -> new TournamentNotFoundException("Tournament not found with id: " + tournamentId));
        tournament.setName(tournamentDTO.getName());
        tournament.setLocation(tournamentDTO.getLocation());
        tournament.setStartDate(tournamentDTO.getStartDate());
        tournament.setEndDate(tournamentDTO.getEndDate());
        tournament.setStatus(tournamentDTO.getStatus());
        tournamentRepository.save(tournament);
        return mapToDTO(tournament);
    }

    @Override
    public void deleteTournament(String tournamentId) {
        Tournament tournament = tournamentRepository.findById(tournamentId)
                .orElseThrow(() -> new TournamentNotFoundException("Tournament not found with id: " + tournamentId));
        tournament.setStatus("INACTIVE");  // soft delete
        tournamentRepository.save(tournament);
    }

    private TournamentDTO mapToDTO(Tournament tournament) {
        return TournamentDTO.builder()
                .tournamentId(tournament.getTournamentId())
                .name(tournament.getName())
                .location(tournament.getLocation())
                .startDate(tournament.getStartDate())
                .endDate(tournament.getEndDate())
                .status(tournament.getStatus())
                .build();
    }
}
