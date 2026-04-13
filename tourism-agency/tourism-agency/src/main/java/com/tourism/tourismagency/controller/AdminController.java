package com.tourism.tourismagency.controller;

import com.tourism.tourismagency.model.Hotel;
import com.tourism.tourismagency.model.TourGuide;
import com.tourism.tourismagency.model.TourPackage;
import com.tourism.tourismagency.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/packages")
    public String managePackages(Model model) {
        model.addAttribute("package", new TourPackage());
        model.addAttribute("packages", adminService.getAllPackages());
        return "admin/packages";
    }

    @PostMapping("/packages/save")
    public String savePackage(@ModelAttribute TourPackage tourPackage,
                              RedirectAttributes ra) {
        adminService.savePackage(tourPackage);
        ra.addFlashAttribute("message", "Package saved successfully!");
        return "redirect:/admin/packages";
    }

    @PostMapping("/packages/delete/{id}")
    public String deletePackage(@PathVariable Long id, RedirectAttributes ra) {
        adminService.deletePackage(id);
        ra.addFlashAttribute("message", "Package deleted.");
        return "redirect:/admin/packages";
    }

    @GetMapping("/hotels")
    public String manageHotels(Model model) {
        model.addAttribute("hotel", new Hotel());
        model.addAttribute("hotels", adminService.getAllHotels());
        return "admin/hotels";
    }

    @PostMapping("/hotels/save")
    public String saveHotel(@ModelAttribute Hotel hotel, RedirectAttributes ra) {
        adminService.saveHotel(hotel);
        ra.addFlashAttribute("message", "Hotel saved successfully!");
        return "redirect:/admin/hotels";
    }

    @GetMapping("/reports")
    public String reports(Model model) {
        model.addAttribute("report", adminService.generateReport());
        return "admin/reports";
    }

    @GetMapping("/guides")
    public String manageGuides(Model model) {
        model.addAttribute("guide", new TourGuide());
        model.addAttribute("guides", adminService.getAllTourGuides());
        model.addAttribute("packages", adminService.getAllPackages());
        return "admin/guides.html";
    }

    @PostMapping("/guides/save")
    public String saveGuide(@ModelAttribute TourGuide guide, RedirectAttributes ra) {
        adminService.saveTourGuide(guide);
        ra.addFlashAttribute("message", "Tour Guide saved successfully!");
        return "redirect:/admin/guides";
    }

    @PostMapping("/guides/delete/{id}")
    public String deleteGuide(@PathVariable Long id, RedirectAttributes ra) {
        adminService.deleteTourGuide(id);
        ra.addFlashAttribute("message", "Tour Guide deleted.");
        return "redirect:/admin/guides";
    }
}