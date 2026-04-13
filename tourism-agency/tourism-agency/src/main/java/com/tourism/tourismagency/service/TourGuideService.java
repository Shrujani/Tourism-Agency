package com.tourism.tourismagency.service;

import com.tourism.tourismagency.model.TourGuide;
import com.tourism.tourismagency.repository.TourGuideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class TourGuideService {

    @Autowired
    private TourGuideRepository tourGuideRepository;

    public Optional<TourGuide> getGuideByEmail(String email) {
        return tourGuideRepository.findByEmail(email);
    }
}
