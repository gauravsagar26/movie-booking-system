package com.example.moviebooking.service;
import com.example.moviebooking.entity.Theatre;
import com.example.moviebooking.repository.TheatreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TheatreService {

    @Autowired
    private TheatreRepository theatreRepo;

    public List<Theatre> getTheatres(String city) {
        return theatreRepo.findByCity(city);
    }
}