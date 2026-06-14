package com.bankapp.service;

import java.util.List;

import com.bankapp.domain.FixedDepositDetails;

/**
 * Service contract for fixed-deposit operations.
 *
 * <p>Consolidated from multiple chapter interfaces:
 * <ul>
 *   <li>ch09 — CRUD + query methods (tenure, amount, pagination)</li>
 *   <li>ch10 — cache-aware create / get</li>
 *   <li>ch12–14 — web-facing save / edit / close / list</li>
 * </ul>
 */
public interface FixedDepositService {

    // ── Core CRUD ──

    FixedDepositDetails createFixedDeposit(FixedDepositDetails fdd);

    FixedDepositDetails getFixedDeposit(Long fixedDepositId);

    void editFixedDeposit(FixedDepositDetails fdd);

    void closeFixedDeposit(Long fixedDepositId);

    // ── Queries ──

    List<FixedDepositDetails> getFixedDeposits();

    List<FixedDepositDetails> findByBankAccount(Long accountId);

    List<FixedDepositDetails> findByTenure(int tenure);

    List<FixedDepositDetails> findByTenureLessThan(int tenure);

    List<FixedDepositDetails> findByFdAmountGreaterThan(int fdAmount);

    List<FixedDepositDetails> findByTenureAndFdAmount(int tenure, int fdAmount);

    // ── Aggregate ──

    long count();

    long countByTenure(int tenure);
}
