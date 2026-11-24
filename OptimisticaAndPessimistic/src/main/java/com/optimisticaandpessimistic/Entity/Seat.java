package com.optimisticaandpessimistic.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long seatId;
    private boolean isBooked;
    private String movieName;
    @Version
    private int count;
}
