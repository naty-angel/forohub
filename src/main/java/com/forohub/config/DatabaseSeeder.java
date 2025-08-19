package com.forohub.config;

import com.forohub.model.Role;
import com.forohub.model.User;
import com.forohub.model.enums.RoleName;
import com.forohub.repository.RoleRepository;
import com.forohub.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DatabaseSeeder {

    @Bean
    CommandLineRunner seed(RoleRepository roleRepo, UserRepository userRepo, PasswordEncoder encoder) {
        return args -> {
            Role userRole = roleRepo.findByName(RoleName.ROLE_USER).orElseGet(() -> roleRepo.save(new Role(RoleName.ROLE_USER)));
            Role adminRole = roleRepo.findByName(RoleName.ROLE_ADMIN).orElseGet(() -> roleRepo.save(new Role(RoleName.ROLE_ADMIN)));

            if (userRepo.findByUsername("admin").isEmpty()) {
                User admin = new User("admin", encoder.encode("admin123"));
                admin.getRoles().add(adminRole);
                userRepo.save(admin);
            }
        };
    }
}
