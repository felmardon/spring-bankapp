package com.bankapp.reactive;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the reactive (WebFlux + MongoDB) variant.
 * From ch19. Runs on port 8081 — separate from the MVC app.
 * Requires a running MongoDB instance (default: localhost:27017).
 */
@SpringBootApplication
public class ReactiveBankApplication {
    public static void main(String[] args) {
        SpringApplication.run(ReactiveBankApplication.class, args);
    }
}
