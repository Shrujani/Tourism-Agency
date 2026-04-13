package com.tourism.tourismagency.service;
import com.tourism.tourismagency.model.Booking;
import com.tourism.tourismagency.model.Customer;
import com.tourism.tourismagency.model.Hotel;
import com.tourism.tourismagency.model.TourPackage;
import com.tourism.tourismagency.patterns.BookingFactory;
import com.tourism.tourismagency.patterns.BookingObserver;
import com.tourism.tourismagency.repository.BookingRepository;
import com.tourism.tourismagency.repository.CustomerRepository;
import com.tourism.tourismagency.repository.HotelRepository;
import com.tourism.tourismagency.repository.TourPackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

// Design Principle: OCP — new booking behaviours can be added
// via new BookingObserver implementations without modifying this class
@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private TourPackageRepository packageRepository;

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private List<BookingObserver> observers;

    public List<TourPackage> getAvailablePackages() {
        return packageRepository.findByAvailableTrue();
    }

    public List<TourPackage> getAllPackages() {
        return packageRepository.findAll();
    }

    public Booking createBooking(Long customerId, Long packageId, Long hotelId,
                                 LocalDate travelDate, int numberOfPeople) {
        Customer customer = customerRepository.findById(customerId).orElseThrow();
        TourPackage tourPackage = packageRepository.findById(packageId).orElseThrow();
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow();

        Integer availableRooms = hotel.getAvailableRooms();
        if (availableRooms == null || availableRooms < numberOfPeople) {
            throw new IllegalArgumentException("Not enough rooms available for the selected hotel.");
        }

        hotel.setAvailableRooms(availableRooms - numberOfPeople);
        hotelRepository.save(hotel);

        // Using Factory pattern to create the booking object
        Booking booking = BookingFactory.createBooking(
                customer, tourPackage, hotel, travelDate, numberOfPeople);

        booking.setTotalCost(tourPackage.getPrice() * numberOfPeople);

        Booking saved = bookingRepository.save(booking);

        // Using Observer pattern to notify all observers
        observers.forEach(o -> o.onBookingCreated(saved));

        return saved;
    }

    public List<Booking> getBookingsByCustomer(Long customerId) {
        return bookingRepository.findByCustomerId(customerId);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElseThrow();
    }

    public void cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id).orElseThrow();
        if (!"CANCELLED".equals(booking.getStatus())) {
            Hotel hotel = booking.getHotel();
            if (hotel != null && booking.getNumberOfPeople() != null) {
                int roomsToRestore = booking.getNumberOfPeople();
                Integer availableRooms = hotel.getAvailableRooms() == null ? 0 : hotel.getAvailableRooms();
                hotel.setAvailableRooms(availableRooms + roomsToRestore);
                hotelRepository.save(hotel);
            }
            booking.setStatus("CANCELLED");
            bookingRepository.save(booking);
        }
    }

    public List<Hotel> getAvailableHotels() {
        return hotelRepository.findByAvailableRoomsGreaterThan(0);
    }

    public Customer getCustomerByEmail(String email) {
        return customerRepository.findByEmail(email).orElseThrow();
    }
}