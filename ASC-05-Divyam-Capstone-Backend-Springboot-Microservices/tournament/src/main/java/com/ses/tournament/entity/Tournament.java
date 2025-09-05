package com.ses.tournament.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tournaments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tournament {

    @Id
    @Column(name = "tournament_id", nullable = false, unique = true)
    private String tournamentId;  // Format: TN0001, TN0002, etc.

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "location", nullable = false)
    private String location;

    @Column(name = "start_date", nullable = false)
    private String startDate;  // YYYY-MM-DD

    @Column(name = "end_date", nullable = false)
    private String endDate;    // YYYY-MM-DD

    @Column(name = "status", nullable = false)
    private String status = "ACTIVE"; // ACTIVE / INACTIVE
}
