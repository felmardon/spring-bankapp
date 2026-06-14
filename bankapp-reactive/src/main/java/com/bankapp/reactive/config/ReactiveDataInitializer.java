package com.bankapp.reactive.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.bankapp.reactive.domain.BankAccountDetails;
import com.bankapp.reactive.domain.FixedDepositDetails;
import com.bankapp.reactive.repository.BankAccountReactiveRepository;

/**
 * Seeds MongoDB with sample data on startup.
 */
@Configuration
public class ReactiveDataInitializer {

    private static final Logger log = LoggerFactory.getLogger(ReactiveDataInitializer.class);

    @Bean
    CommandLineRunner seedReactiveData(BankAccountReactiveRepository repo) {
        return args -> {
            repo.deleteAll().block();

            BankAccountDetails acct1 = new BankAccountDetails(100_000);
            acct1.addFixedDeposit(new FixedDepositDetails(10_000, 12));
            acct1.addFixedDeposit(new FixedDepositDetails(25_000, 24));

            BankAccountDetails acct2 = new BankAccountDetails(50_000);
            acct2.addFixedDeposit(new FixedDepositDetails(5_000, 6));

            repo.save(acct1).block();
            repo.save(acct2).block();

            long count = repo.count().block();
            log.info("Seeded {} reactive bank accounts", count);
        };
    }
}
