package com.antiscaq.scamdetection.configuration;

import com.antiscaq.scamdetection.common.enums.Role;
import com.antiscaq.scamdetection.common.enums.UserStatus;
import com.antiscaq.scamdetection.domain.User;
import com.antiscaq.scamdetection.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class ApplicationInitConfig {
    PasswordEncoder passwordEncoder;

    @Bean
    ApplicationRunner applicationRunner(UserRepository userRepository) {
        return application -> {
            if (userRepository.findByEmail("admin@gmail.com").isEmpty()) {
                User user = User.builder()
                        .email("admin@gmail.com")
                        .username("admin")
                        .password(passwordEncoder.encode("admin"))
                        .role(Role.ADMIN)
                        .status(UserStatus.ACTIVE)
                        .build();
                userRepository.save(user);
                log.warn("Admin has been created");
            }

            if (userRepository.findByEmail("manager@gmail.com").isEmpty()) {
                User user = User.builder()
                        .email("manager@gmail.com")
                        .username("manager")
                        .password(passwordEncoder.encode("manager"))
                        .role(Role.MANAGER)
                        .status(UserStatus.ACTIVE)
                        .build();
                userRepository.save(user);
                log.warn("Manager has been created");
            }
        };
    }
}
