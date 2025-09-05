package com.ses.team.service;

import com.ses.team.dto.TeamDTO;

import java.util.List;

public interface TeamService {
    TeamDTO createTeam(TeamDTO teamDTO);
    TeamDTO getTeamById(String teamId);
    List<TeamDTO> getAllTeams();
    TeamDTO updateTeam(String teamId, TeamDTO teamDTO);
    void deleteTeam(String teamId);
}
