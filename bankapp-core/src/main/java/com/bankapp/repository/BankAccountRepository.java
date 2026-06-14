package com.bankapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bankapp.domain.BankAccountDetails;

/**
 * Spring Data JPA repository for {@link BankAccountDetails}.
 *
 * <p>Consolidated from ch09-springdata-jpa's {@code BankAccountRepository},
 * {@code BankAccountRepositoryCustom}, and {@code BankAccountRepositoryImpl}.
 *
 * <p>The custom {@code subtractFromAccount} method from the original
 * {@code BankAccountRepositoryImpl} has been moved into
 * {@link com.bankapp.service.BankAccountServiceImpl} where it belongs
 * (business logic, not data access). The service uses
 * {@code findById} + balance check + {@code save} instead of raw
 * {@code EntityManager} manipulation.
 */
@Repository
public interface BankAccountRepository extends JpaRepository<BankAccountDetails, Long> {
}
