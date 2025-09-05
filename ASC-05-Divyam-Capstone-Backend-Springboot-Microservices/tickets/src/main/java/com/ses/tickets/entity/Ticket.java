package com.ses.tickets.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "tickets")
@Data
public class Ticket {

    @Id
    private String ticketId;  // e.g., C0001

    @NotBlank(message = "Match ID is required")
    private String matchId;

    @NotBlank(message = "Seat number is required")
    private String seatNumber;

    @NotNull(message = "Price is required")
    @Min(value = 1, message = "Price must be greater than 0")
    private Double price;

    @NotBlank(message = "Status is required")
    private String status;  // BOOKED, CANCELLED
}
