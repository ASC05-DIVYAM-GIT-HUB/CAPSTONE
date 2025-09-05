package com.ses.matches.dto;


import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

public class MatchDTO {

    private String matchId;   // Auto-generated

    @NotBlank(message = "Home team ID cannot be blank")
    private String homeTeamId;

    @NotBlank(message = "Away team ID cannot be blank")
    private String awayTeamId;

    @NotBlank(message = "Tournament ID cannot be blank")
    private String tournamentId;

    @Future(message = "Match date must be in the future")
    private LocalDateTime matchDate;

    @NotBlank(message = "Venue cannot be blank")
    private String venue;

    private String status;

    // Getters and Setters
    public String getMatchId() {
        return matchId;
    }

    public void setMatchId(String matchId) {
        this.matchId = matchId;
    }

    public String getHomeTeamId() {
        return homeTeamId;
    }

    public void setHomeTeamId(String homeTeamId) {
        this.homeTeamId = homeTeamId;
    }

    public String getAwayTeamId() {
        return awayTeamId;
    }

    public void setAwayTeamId(String awayTeamId) {
        this.awayTeamId = awayTeamId;
    }

    public String getTournamentId() {
        return tournamentId;
    }

    public void setTournamentId(String tournamentId) {
        this.tournamentId = tournamentId;
    }

    public LocalDateTime getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(LocalDateTime matchDate) {
        this.matchDate = matchDate;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
