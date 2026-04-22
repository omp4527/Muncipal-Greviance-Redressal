package com.pams;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * PAMS - Public Asset Management System
 * Main Spring Boot entry point.
 *
 * Uses Spring Data JPA repositories for all database operations.
 * Models are JPA entities; Spring Boot auto-configures scanning.
 */
@SpringBootApplication
public class PamsApplication {

    public static void main(String[] args) {
        SpringApplication.run(PamsApplication.class, args);
    }
}
