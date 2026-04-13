package com.example.moviebooking.service;

import com.example.moviebooking.entity.Seat;
import com.example.moviebooking.entity.SeatLock;
import com.example.moviebooking.repository.SeatRepository;
import com.example.moviebooking.repository.SeatLockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.time.LocalDateTime;


@Service
public class SeatService {

    @Autowired
    private SeatRepository seatRepo;

    @Autowired
    private SeatLockRepository lockRepo;

    public List<Seat> getAvailableSeats(Long showId) {

        List<Seat> seats = seatRepo.findByShowId(showId);

        List<Long> lockedSeatIds = lockRepo
                .findActiveLocks(showId, seats.stream().map(Seat::getId).toList(), LocalDateTime.now())
                .stream()
                .map(SeatLock::getSeatId)
                .toList();

        return seats.stream()
                .filter(s -> !s.isBooked() && !lockedSeatIds.contains(s.getId()))
                .toList();
    }
}
