package com.tourism.tourismagency.controller;

import com.tourism.tourismagency.service.TourGuideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/guide")
public class TourGuideController {

    @Autowired
    private TourGuideService tourGuideService;

    @GetMapping("/dashboard")
    public String showDashboard(Model model, Authentication authentication) {
        String email = authentication.getName();
        var guide = tourGuideService.getGuideByEmail(email);

        if (guide.isPresent()) {
            model.addAttribute("guide", guide.get());
            model.addAttribute("assignedTour", guide.get().getAssignedTour());
        }

        return "guide/dashboard";
    }
}
