package com.example.moviebooking.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter
@Setter
public class SeatLock {

    @Id @GeneratedValue
    private Long id;

    private Long showId;
    private Long seatId;
    private Long userId;
    private LocalDateTime expiryTime;

}