package com.ses.matches.service;

import com.ses.matches.dto.MatchDTO;
import com.ses.matches.entity.Match;
import com.ses.matches.repository.MatchRepository;
import com.ses.matches.exception.MatchNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class MatchServiceImpl implements MatchService {

    private final MatchRepository matchRepository;
    private static final AtomicInteger counter = new AtomicInteger(0);

    public MatchServiceImpl(MatchRepository matchRepository) {
        this.matchRepository = matchRepository;
    }

    private String generateMatchId() {
        return String.format("M%04d", counter.incrementAndGet());
    }

    private MatchDTO convertToDTO(Match match) {
        MatchDTO dto = new MatchDTO();
        dto.setMatchId(match.getMatchId());
        dto.setHomeTeamId(match.getHomeTeamId());
        dto.setAwayTeamId(match.getAwayTeamId());
        dto.setTournamentId(match.getTournamentId());
        dto.setMatchDate(match.getMatchDate());
        dto.setVenue(match.getVenue());
        dto.setStatus(match.getStatus());
        return dto;
    }

    private Match convertToEntity(MatchDTO dto) {
        Match match = new Match();
        match.setMatchId(dto.getMatchId());
        match.setHomeTeamId(dto.getHomeTeamId());
        match.setAwayTeamId(dto.getAwayTeamId());
        match.setTournamentId(dto.getTournamentId());
        match.setMatchDate(dto.getMatchDate());
        match.setVenue(dto.getVenue());
        match.setStatus(dto.getStatus());
        return match;
    }

    @Override
    public MatchDTO createMatch(MatchDTO matchDTO) {
        Match match = convertToEntity(matchDTO);
        match.setMatchId(generateMatchId());
        match.setStatus("ACTIVE");
        return convertToDTO(matchRepository.save(match));
    }

    @Override
    public MatchDTO updateMatch(String id, MatchDTO updatedDTO) {
        Match match = matchRepository.findById(id)
                .orElseThrow(() -> new MatchNotFoundException("Match not found with id " + id));

        match.setHomeTeamId(updatedDTO.getHomeTeamId());
        match.setAwayTeamId(updatedDTO.getAwayTeamId());
        match.setTournamentId(updatedDTO.getTournamentId());
        match.setMatchDate(updatedDTO.getMatchDate());
        match.setVenue(updatedDTO.getVenue());
        match.setStatus(updatedDTO.getStatus());

        return convertToDTO(matchRepository.save(match));
    }

    @Override
    public void deleteMatch(String id) {
        Match match = matchRepository.findById(id)
                .orElseThrow(() -> new MatchNotFoundException("Match not found with id " + id));
        match.setStatus("INACTIVE"); // Soft delete
        matchRepository.save(match);
    }

    @Override
    public MatchDTO getMatchById(String id) {
        return matchRepository.findById(id)
                .map(this::convertToDTO)
                .orElseThrow(() -> new MatchNotFoundException("Match not found with id " + id));
    }

    @Override
    public List<MatchDTO> getAllMatches() {
        return matchRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    @Override
    public boolean existsById(String id) {
        return matchRepository.existsById(id);
    }

}
