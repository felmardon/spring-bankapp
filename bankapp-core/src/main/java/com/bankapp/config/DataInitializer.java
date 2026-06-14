package com.bankapp.config;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.bankapp.domain.BankAccountDetails;
import com.bankapp.domain.FixedDepositDetails;
import com.bankapp.repository.BankAccountRepository;
import com.bankapp.repository.FixedDepositRepository;

/**
 * Seeds the H2 database with sample data on application startup.
 *
 * <p>Only active in the {@code dev} profile (or when no profile is set,
 * since Spring Boot's default profile is "default"). This replaces the
 * scattered SQL scripts and hardcoded data from chapters 8–10.
 */
@Configuration
@Profile({"dev", "default"})
public class DataInitializer {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    @Bean
    CommandLineRunner seedData(BankAccountRepository accountRepo,
                               FixedDepositRepository fdRepo) {
        return args -> {
            // ── Bank Accounts ──
            BankAccountDetails acct1 = new BankAccountDetails(100_000);
            acct1.setLastTransactionTimestamp(LocalDateTime.now());
            accountRepo.save(acct1);

            BankAccountDetails acct2 = new BankAccountDetails(50_000);
            acct2.setLastTransactionTimestamp(LocalDateTime.now());
            accountRepo.save(acct2);

            // ── Fixed Deposits for account 1 ──
            FixedDepositDetails fd1 = new FixedDepositDetails(10_000, 12, "alice@example.com");
            fd1.setBankAccount(acct1);
            fd1.setFdCreationDate(LocalDate.now().minusMonths(3));
            fd1.setActive("Y");
            fdRepo.save(fd1);

            FixedDepositDetails fd2 = new FixedDepositDetails(25_000, 24, "alice@example.com");
            fd2.setBankAccount(acct1);
            fd2.setFdCreationDate(LocalDate.now().minusMonths(1));
            fd2.setActive("Y");
            fdRepo.save(fd2);

            // ── Fixed Deposit for account 2 (inactive — will be picked up by the job) ──
            FixedDepositDetails fd3 = new FixedDepositDetails(5_000, 6, "bob@example.com");
            fd3.setBankAccount(acct2);
            fd3.setFdCreationDate(LocalDate.now());
            fd3.setActive("N");
            fdRepo.save(fd3);

            log.info("Seeded {} bank accounts and {} fixed deposits",
                    accountRepo.count(), fdRepo.count());
        };
    }
}
