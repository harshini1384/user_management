package com.example.spring_boot_demo.config;

import com.example.spring_boot_demo.entity.userentity;
import com.example.spring_boot_demo.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminConfig {

    @Bean
    CommandLineRunner run(UserRepository repo, PasswordEncoder encoder) {
        return args -> {

            if (repo.findByEmail("admin@gmail.com").isEmpty()) {

                userentity admin = new userentity();
                admin.setName("Admin");
                admin.setEmail("admin@gmail.com");
                admin.setPassword(encoder.encode("1234"));
                admin.setRole("ADMIN");

                repo.save(admin);

                System.out.println("ADMIN USER CREATED");
            }
        };
    }
}
