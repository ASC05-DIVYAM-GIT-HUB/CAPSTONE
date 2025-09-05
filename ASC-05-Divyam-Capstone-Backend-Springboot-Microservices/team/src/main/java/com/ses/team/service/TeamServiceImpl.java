package com.ses.team.service;


import com.ses.team.dto.TeamDTO;
import com.ses.team.entity.Team;
import com.ses.team.exception.TeamNotFoundException;
import com.ses.team.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TeamServiceImpl implements TeamService {

    private final TeamRepository teamRepository;
    private static final AtomicInteger counter = new AtomicInteger(1);

    private String generateTeamId() {
        return String.format("T%04d", counter.getAndIncrement());
    }

    @Override
    public TeamDTO createTeam(TeamDTO teamDTO) {
        String teamId = generateTeamId();
        Team team = Team.builder()
                .teamId(teamId)
                .name(teamDTO.getName())
                .coach(teamDTO.getCoach())
                .country(teamDTO.getCountry())
                .status("ACTIVE")
                .build();
        teamRepository.save(team);
        teamDTO.setTeamId(teamId);
        return teamDTO;
    }

    @Override
    public TeamDTO getTeamById(String teamId) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new TeamNotFoundException("Team not found with id: " + teamId));
        return mapToDTO(team);
    }

    @Override
    public List<TeamDTO> getAllTeams() {
        return teamRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TeamDTO updateTeam(String teamId, TeamDTO teamDTO) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new TeamNotFoundException("Team not found with id: " + teamId));
        team.setName(teamDTO.getName());
        team.setCoach(teamDTO.getCoach());
        team.setCountry(teamDTO.getCountry());
        team.setStatus(teamDTO.getStatus());
        teamRepository.save(team);
        return mapToDTO(team);
    }

    @Override
    public void deleteTeam(String teamId) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new TeamNotFoundException("Team not found with id: " + teamId));
        team.setStatus("INACTIVE"); // soft delete
        teamRepository.save(team);
    }

    private TeamDTO mapToDTO(Team team) {
        return TeamDTO.builder()
                .teamId(team.getTeamId())
                .name(team.getName())
                .coach(team.getCoach())
                .country(team.getCountry())
                .status(team.getStatus())
                .build();
    }
}
