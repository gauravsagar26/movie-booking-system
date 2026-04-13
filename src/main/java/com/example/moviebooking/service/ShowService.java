package com.example.moviebooking.service;

import com.example.moviebooking.entity.Show;
import com.example.moviebooking.repository.ShowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.time.LocalDate;

@Service
public class ShowService {

    @Autowired
    private ShowRepository showRepo;

    public List<Show> getShows(Long theatreId, LocalDate date) {
        return showRepo.findShows(
                theatreId,
                date.atStartOfDay(),
                date.atTime(23, 59)
        );
    }
}
