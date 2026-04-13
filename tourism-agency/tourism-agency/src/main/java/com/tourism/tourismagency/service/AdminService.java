package com.tourism.tourismagency.service;

import com.tourism.tourismagency.model.Booking;
import com.tourism.tourismagency.model.Hotel;
import com.tourism.tourismagency.model.TourGuide;
import com.tourism.tourismagency.model.TourPackage;
import com.tourism.tourismagency.repository.BookingRepository;
import com.tourism.tourismagency.repository.CustomerRepository;
import com.tourism.tourismagency.repository.HotelRepository;
import com.tourism.tourismagency.repository.TourGuideRepository;
import com.tourism.tourismagency.repository.TourPackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Design Principle: LSP — all BookingObserver implementations
// are substitutable wherever BookingObserver is expected
@Service
public class AdminService {

    @Autowired
    private TourPackageRepository packageRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private TourGuideRepository tourGuideRepository;

    public TourPackage savePackage(TourPackage tourPackage) {
        return packageRepository.save(tourPackage);
    }

    public List<TourPackage> getAllPackages() {
        return packageRepository.findAll();
    }

    public void deletePackage(Long id) {
        packageRepository.deleteById(id);
    }

    public TourPackage getPackageById(Long id) {
        return packageRepository.findById(id).orElseThrow();
    }

    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    public Hotel saveHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    public Map<String, Object> generateReport() {
        Map<String, Object> report = new HashMap<>();

        List<Booking> allBookings = bookingRepository.findAll();

        report.put("totalBookings", allBookings.size());
        report.put("totalCustomers", customerRepository.count());
        report.put("totalPackages", packageRepository.count());
        report.put("totalRevenue",
                allBookings.stream()
                        .filter(b -> b.getStatus().equals("CONFIRMED"))
                        .mapToDouble(Booking::getTotalCost)
                        .sum());
        report.put("recentBookings",
                bookingRepository.findTop5ByOrderByBookingDateDesc());

        return report;
    }

    public List<TourGuide> getAllTourGuides() {
        return tourGuideRepository.findAll();
    }

    public TourGuide saveTourGuide(TourGuide guide) {
        return tourGuideRepository.save(guide);
    }

    public void deleteTourGuide(Long id) {
        tourGuideRepository.deleteById(id);
    }
}
