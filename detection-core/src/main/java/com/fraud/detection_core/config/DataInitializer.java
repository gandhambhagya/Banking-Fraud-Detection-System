package com.fraud.detection_core.config;

import com.fraud.detection_core.entity.User;
import com.fraud.detection_core.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // Create default users if they don't exist
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("admin123");
            admin.setRole("ADMIN");
            admin.setActive(true);
            userRepository.save(admin);
        }

        if (userRepository.findByUsername("analyst").isEmpty()) {
            User analyst = new User();
            analyst.setUsername("analyst");
            analyst.setPassword("analyst123");
            analyst.setRole("ANALYST");
            analyst.setActive(true);
            userRepository.save(analyst);
        }

        System.out.println("✓ Default users initialized successfully!");
    }
}
