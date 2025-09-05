package com.ses.tournament.dto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TournamentDTO {
    private String tournamentId;
    private String name;
    private String location;
    private String startDate;
    private String endDate;
    private String status;
}
