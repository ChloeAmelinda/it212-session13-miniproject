package com.example.miniprojectss13.config;

import com.example.miniprojectss13.entity.Role;
import com.example.miniprojectss13.entity.User;
import com.example.miniprojectss13.repository.RoleRepository;
import com.example.miniprojectss13.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.seed.manager-email}")
    private String managerEmail;

    @Value("${app.seed.manager-password}")
    private String managerPassword;

    @Bean
    CommandLineRunner seedDefaultData() {
        return args -> {
            createRoleIfMissing("ROLE_CUSTOMER", "Khách hàng");
            createRoleIfMissing("ROLE_STAFF", "Nhân viên kho");
            Role managerRole = createRoleIfMissing("ROLE_MANAGER", "Quản lý");

            if (!userRepository.existsByEmail(managerEmail)) {
                User manager = User.builder()
                        .fullName("TechNova Manager")
                        .email(managerEmail)
                        .passwordHash(passwordEncoder.encode(managerPassword))
                        .status("ACTIVE")
                        .build();
                manager.getRoles().add(managerRole);
                userRepository.save(manager);
            }
        };
    }

    private Role createRoleIfMissing(String roleName, String description) {
        return roleRepository.findByRoleName(roleName)
                .orElseGet(() -> roleRepository.save(Role.builder()
                        .roleName(roleName)
                        .description(description)
                        .build()));
    }
}
