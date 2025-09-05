package com.ses.matches.service;
import com.ses.matches.dto.MatchDTO;
import java.util.List;

public interface MatchService {
    MatchDTO createMatch(MatchDTO matchDTO);
    MatchDTO updateMatch(String id, MatchDTO matchDTO);
    void deleteMatch(String id);
    MatchDTO getMatchById(String id);
    List<MatchDTO> getAllMatches();
    boolean existsById(String id);

}
