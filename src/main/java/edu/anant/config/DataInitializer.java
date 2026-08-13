package edu.anant.config;

import edu.anant.entity.Role;
import edu.anant.entity.User;
import edu.anant.enums.RoleName;
import edu.anant.repository.RoleRepository;
import edu.anant.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        // ==========================
        // Create Roles
        // ==========================
        if (roleRepository.count() == 0) {

            roleRepository.save(
                    Role.builder()
                            .name(RoleName.ROLE_ADMIN)
                            .build());

            roleRepository.save(
                    Role.builder()
                            .name(RoleName.ROLE_CUSTOMER)
                            .build());

            roleRepository.save(
                    Role.builder()
                            .name(RoleName.ROLE_EMPLOYEE)
                            .build());

            System.out.println("Default roles created.");
        }

        // ==========================
        // Create Default Admin
        // ==========================
        if (!userRepository.existsByEmail("admin@bank.com")) {

            Role adminRole = roleRepository.findByName(RoleName.ROLE_ADMIN)
                    .orElseThrow(() ->
                            new RuntimeException("Admin role not found"));

            User admin = User.builder()
                    .firstName("System")
                    .lastName("Admin")
                    .email("admin@bank.com")
                    .phone("9999999999")
                    .password(passwordEncoder.encode("Admin@123"))
                    .dateOfBirth(LocalDate.of(2000, 1, 1))
                    .gender("MALE")
                    .enabled(true)
                    .accountNonLocked(true)
                    .role(adminRole)
                    .build();

            userRepository.save(admin);

            System.out.println("Default admin created.");
        }
    }
}