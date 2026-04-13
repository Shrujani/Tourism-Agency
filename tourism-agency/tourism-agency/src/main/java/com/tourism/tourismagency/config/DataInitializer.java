package com.tourism.tourismagency.config;

import com.tourism.tourismagency.model.Customer;
import com.tourism.tourismagency.model.TourGuide;
import com.tourism.tourismagency.repository.CustomerRepository;
import com.tourism.tourismagency.repository.TourGuideRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(CustomerRepository repository, 
                                      TourGuideRepository guideRepository,
                                      PasswordEncoder encoder) {
        return args -> {
            // Ensure Admin
            var existingAdmin = repository.findByEmail("admin@tourism.com");
            Customer admin = existingAdmin.orElse(new Customer());
            admin.setName("System Admin");
            admin.setEmail("admin@tourism.com");
            admin.setPassword(encoder.encode("adminpassword"));
            admin.setPhone("1234567890");
            admin.setRole("ADMIN");
            repository.save(admin);

            // Ensure Tour Guide
            var existingGuide = repository.findByEmail("guide@tourism.com");
            Customer guide = existingGuide.orElse(new Customer());
            guide.setName("John Guide");
            guide.setEmail("guide@tourism.com");
            guide.setPassword(encoder.encode("guidepassword"));
            guide.setPhone("0987654321");
            guide.setRole("TOUR_GUIDE");
            repository.save(guide);

            // Also ensure the TourGuide PROFILE exists for the dashboard
            if (guideRepository.findByEmail("guide@tourism.com").isEmpty()) {
                TourGuide profile = new TourGuide();
                profile.setName("John Guide");
                profile.setEmail("guide@tourism.com");
                profile.setPhone("0987654321");
                profile.setSpecialization("Historical & Adventure Tours");
                guideRepository.save(profile);
            }

            System.out.println("✅ Default accounts synchronized: admin@tourism.com, guide@tourism.com");
        };
    }
}
