package com.example.moviebooking.repository;
import com.example.moviebooking.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.time.LocalDateTime;


public interface ShowRepository extends JpaRepository<Show, Long> {

    @Query("SELECT s FROM Show s WHERE s.theatre.id = :theatreId AND s.showTime BETWEEN :start AND :end")
    List<Show> findShows(Long theatreId, LocalDateTime start, LocalDateTime end);
}