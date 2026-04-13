package com.example.moviebooking.dto;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingRequest {
    private Long showId;
    private List<Long> seatIds;
    private Long userId;

    // getters & setters
}