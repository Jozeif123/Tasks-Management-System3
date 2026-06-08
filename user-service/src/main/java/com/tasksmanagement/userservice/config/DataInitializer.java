package com.tasksmanagement.userservice.config;

import com.tasksmanagement.userservice.model.Role;
import com.tasksmanagement.userservice.model.User;
import com.tasksmanagement.userservice.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Seeds the H2 in-memory database with a few demo users so the
 * service has something to return immediately after startup —
 * useful for demos, the recorded video, and Task Service tests.
 */
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedUsers(UserRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            repository.save(new User(
                    "yousef_admin",
                    "yousef@iug.edu.ps",
                    "Yousef Al-Qassabghli",
                    "hashed::demo-password",
                    Role.ADMIN));
            repository.save(new User(
                    "ahmed_pm",
                    "ahmed@iug.edu.ps",
                    "Ahmed Salem",
                    "hashed::demo-password",
                    Role.PROJECT_MANAGER));
            repository.save(new User(
                    "sara_member",
                    "sara@iug.edu.ps",
                    "Sara Hassan",
                    "hashed::demo-password",
                    Role.MEMBER));
        };
    }
}
