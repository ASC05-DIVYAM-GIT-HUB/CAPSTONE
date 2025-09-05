package com.ses.player.dto;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlayerDTO {
    private String playerId;
    private String name;
    private int age;
    private String position;
    private String teamId;
    private String status;
}
