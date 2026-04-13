package com.tourism.tourismagency.controller;

import com.tourism.tourismagency.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @GetMapping("/new")
    public String showBookingForm(Model model) {
        model.addAttribute("packages", bookingService.getAvailablePackages());
        model.addAttribute("hotels", bookingService.getAvailableHotels());
        return "booking/form";
    }

    @PostMapping("/new")
    public String createBooking(@RequestParam Long packageId,
                                @RequestParam Long hotelId,
                                @RequestParam String travelDate,
                                @RequestParam int numberOfPeople,
                                Authentication authentication,
                                RedirectAttributes ra) {
        // Get logged-in customer by email
        String email = authentication.getName();
        var customer = bookingService.getCustomerByEmail(email);

        bookingService.createBooking(
                customer.getId(),
                packageId,
                hotelId,
                LocalDate.parse(travelDate),
                numberOfPeople
        );

        ra.addFlashAttribute("message", "Booking created successfully!");
        return "redirect:/booking/history";
    }

    @GetMapping("/history")
    public String viewHistory(Model model, Authentication authentication) {
        String email = authentication.getName();
        var customer = bookingService.getCustomerByEmail(email);
        model.addAttribute("bookings",
                bookingService.getBookingsByCustomer(customer.getId()));
        return "booking/history";
    }

    @PostMapping("/cancel/{id}")
    public String cancelBooking(@PathVariable Long id, RedirectAttributes ra) {
        bookingService.cancelBooking(id);
        ra.addFlashAttribute("message", "Booking cancelled.");
        return "redirect:/booking/history";
    }
}