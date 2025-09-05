package com.ses.tickets.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketDTO {

    private String ticketId;  // auto-generated

    @NotBlank(message = "Match ID is required")
    private String matchId;

    @NotBlank(message = "Seat number is required")
    private String seatNumber;

    @NotNull(message = "Price is required")
    @Min(value = 0, message = "Price cannot be negative")
    private Double price;

    @NotBlank(message = "Status is required")
    private String status;   // ACTIVE / INACTIVE
}
