package com.bankapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.bankapp.domain.FixedDepositDetails;

/**
 * Spring Data JPA repository for {@link FixedDepositDetails}.
 *
 * <p>Consolidated from ch09-springdata-jpa's {@code FixedDepositRepository}
 * and {@code FixedDepositRepositoryCustom}. Extends {@link JpaRepository}
 * instead of the bare {@code Repository} marker used in the original, which
 * gives us {@code save}, {@code findById}, {@code findAll}, {@code delete},
 * {@code count}, etc. for free.
 *
 * <p>QueryDsl support ({@code QuerydslPredicateExecutor}) and
 * Query-by-Example ({@code QueryByExampleExecutor}) from the original
 * are intentionally omitted to keep the build simple. If needed later,
 * add the {@code querydsl-apt} annotation processor to the POM.
 */
@Repository
public interface FixedDepositRepository extends JpaRepository<FixedDepositDetails, Long> {

    // ── Derived query methods (Spring Data generates the SQL) ──

    long countByTenure(int tenure);

    List<FixedDepositDetails> findByTenure(int tenure);

    List<FixedDepositDetails> findByTenureLessThan(int tenure);

    List<FixedDepositDetails> findByFdAmountGreaterThan(int fdAmount);

    List<FixedDepositDetails> findTop2ByOrderByFdCreationDateDesc();

    List<FixedDepositDetails> findTop2ByTenure(int tenure);

    List<FixedDepositDetails> findByTenureAndFdAmount(int tenure, int fdAmount);

    List<FixedDepositDetails> findByActive(String active);

    List<FixedDepositDetails> findByBankAccountAccountId(Long accountId);

    List<FixedDepositDetails> removeByTenure(int tenure);

    // ── Custom JPQL (from ch09 FixedDepositRepositoryCustom + @Query) ──

    @Query("SELECT fd FROM FixedDepositDetails fd WHERE fd.tenure = :tenure " +
           "AND fd.fdAmount <= :fdAmount AND fd.active = :active")
    List<FixedDepositDetails> findByCustomQuery(int tenure, int fdAmount, String active);

    @Query("SELECT fd FROM FixedDepositDetails fd WHERE fd.active = 'N'")
    List<FixedDepositDetails> findInactiveFixedDeposits();
}
