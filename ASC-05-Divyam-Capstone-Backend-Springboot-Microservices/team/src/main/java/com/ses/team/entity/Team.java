package com.ses.team.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "teams")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Team {

    @Id
    @Column(name = "team_id", nullable = false, unique = true)
    private String teamId;  // Format: T0001, T0002 etc.

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @Column(name = "coach", nullable = false)
    private String coach;

    @Column(name = "country", nullable = false)
    private String country;

    @Column(name = "status", nullable = false)
    private String status = "ACTIVE"; // ACTIVE / INACTIVE
}
