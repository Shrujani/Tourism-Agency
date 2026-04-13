package com.tourism.tourismagency.controller;

import com.tourism.tourismagency.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @GetMapping("/{bookingId}")
    public String showPaymentForm(@PathVariable Long bookingId, Model model) {
        model.addAttribute("bookingId", bookingId);
        return "payment/form";
    }

    @PostMapping("/process")
    public String processPayment(@RequestParam Long bookingId,
                                 @RequestParam String method,
                                 RedirectAttributes ra) {
        paymentService.makePayment(bookingId, method);
        ra.addFlashAttribute("message", "Payment successful! Booking confirmed.");
        return "redirect:/booking/history";
    }

    @PostMapping("/refund/{paymentId}")
    public String requestRefund(@PathVariable Long paymentId,
                                RedirectAttributes ra) {
        paymentService.requestRefund(paymentId);
        ra.addFlashAttribute("message", "Refund initiated successfully.");
        return "redirect:/booking/history";
    }
}