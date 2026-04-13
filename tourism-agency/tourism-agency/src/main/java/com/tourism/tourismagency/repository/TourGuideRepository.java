package com.tourism.tourismagency.repository;

import com.tourism.tourismagency.model.TourGuide;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface TourGuideRepository extends JpaRepository<TourGuide, Long> {
    Optional<TourGuide> findByEmail(String email);
}