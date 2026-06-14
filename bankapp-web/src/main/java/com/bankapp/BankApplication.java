package com.bankapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Spring BankApp.
 *
 * <p>Replaces the dozens of standalone {@code BankApp.java} main classes
 * scattered across the original chapters, each of which manually bootstrapped
 * a {@code ClassPathXmlApplicationContext} or
 * {@code AnnotationConfigApplicationContext}. Spring Boot auto-configuration
 * handles DataSource, JPA, MVC, and embedded Tomcat automatically.
 */
@SpringBootApplication
public class BankApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankApplication.class, args);
    }
}
