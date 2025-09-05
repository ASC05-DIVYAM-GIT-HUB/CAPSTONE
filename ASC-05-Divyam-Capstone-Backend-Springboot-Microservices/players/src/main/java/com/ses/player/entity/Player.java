package com.ses.player.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "players")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Player {

    @Id
    @Column(name = "player_id", nullable = false, unique = true)
    private String playerId;  // Format: P0001, P0002, etc.

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "age", nullable = false)
    private int age;

    @Column(name = "position", nullable = false)
    private String position;

    @Column(name = "team_id", nullable = false)
    private String teamId;  // Foreign key reference to Team

    @Column(name = "status", nullable = false)
    private String status = "ACTIVE"; // ACTIVE / INACTIVE
}
