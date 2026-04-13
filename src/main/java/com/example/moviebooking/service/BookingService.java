package com.example.moviebooking.service;

import com.example.moviebooking.entity.SeatLock;
import com.example.moviebooking.repository.SeatLockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.time.LocalDateTime;

@Service
public class BookingService {

    @Autowired
    private SeatLockRepository lockRepo;

    @Transactional
    public void lockSeats(Long showId, List<Long> seatIds, Long userId) {

        List<SeatLock> locks =
                lockRepo.findActiveLocks(showId, seatIds, LocalDateTime.now());

        if (!locks.isEmpty()) {
            throw new RuntimeException("Seats already locked");
        }

        for (Long seatId : seatIds) {
            SeatLock lock = new SeatLock();
            lock.setSeatId(seatId);
            lock.setShowId(showId);
            lock.setUserId(userId);
            lock.setExpiryTime(LocalDateTime.now().plusMinutes(5));

            lockRepo.save(lock);
        }
    }
}
