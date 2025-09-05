package com.ses.team.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeamDTO {
    private String teamId;
    private String name;
    private String coach;
    private String country;
    private String status;
}
