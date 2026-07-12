package com.erp.college.config;

import com.erp.college.entity.Role;
import com.erp.college.entity.User;
import com.erp.college.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Seeds a default Super Admin account on first run so you can log in immediately.
 * Email: admin@college-erp.com
 * Password: Admin@123
 */
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail("admin@college-erp.com")) {
            User admin = User.builder()
                .fullName("Super Admin")
                .email("admin@college-erp.com")
                .password(passwordEncoder.encode("Admin@123"))
                .role(Role.SUPER_ADMIN)
                .build();
            userRepository.save(admin);
            System.out.println(">>> Default Super Admin created: admin@college-erp.com / Admin@123");
        }
    }
}
