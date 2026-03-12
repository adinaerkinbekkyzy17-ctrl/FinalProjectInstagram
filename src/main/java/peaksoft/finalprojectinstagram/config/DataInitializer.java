package peaksoft.finalprojectinstagram.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import peaksoft.finalprojectinstagram.entity.User;
import peaksoft.finalprojectinstagram.enams.Role;
import peaksoft.finalprojectinstagram.repository.UserRepository;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner initAdmin() {
        return args -> {

            if (userRepository.findByEmail("admin@gmail.com").isEmpty()) {

                User admin = new User();
                admin.setUsername("admin");
                admin.setEmail("admin@gmail.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setPhoneNumber("+996700000000");
                admin.setRole(Role.ADMIN);

                userRepository.save(admin);

                System.out.println("ADMIN CREATED");
            }
        };
    }}