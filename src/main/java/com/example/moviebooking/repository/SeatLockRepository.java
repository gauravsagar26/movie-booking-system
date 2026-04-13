package com.example.moviebooking.repository;
import com.example.moviebooking.entity.SeatLock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.time.LocalDateTime;


public interface SeatLockRepository extends JpaRepository<SeatLock, Long> {

    @Query("SELECT l FROM SeatLock l WHERE l.showId = :showId AND l.seatId IN :seatIds AND l.expiryTime > :now")
    List<SeatLock> findActiveLocks(Long showId, List<Long> seatIds, LocalDateTime now);
}