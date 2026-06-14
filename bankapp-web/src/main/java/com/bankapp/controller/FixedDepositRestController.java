package com.bankapp.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bankapp.domain.BankAccountDetails;
import com.bankapp.domain.FixedDepositDetails;
import com.bankapp.dto.FixedDepositRequest;
import com.bankapp.service.BankAccountService;
import com.bankapp.service.FixedDepositService;

import jakarta.validation.Valid;

/**
 * REST API for fixed-deposit operations.
 *
 * <p>Consolidated from:
 * <ul>
 *   <li>ch14 {@code FixedDepositController} — basic REST CRUD</li>
 *   <li>ch14 URI-templates variant — {@code @PathVariable} style</li>
 *   <li>ch12 MVC controller — close / edit / list operations</li>
 * </ul>
 *
 * <p>Key modernizations:
 * <ul>
 *   <li>{@code @RestController} replaces {@code @Controller + @ResponseBody}</li>
 *   <li>{@code @Valid} + Bean Validation replaces the hand-rolled
 *       {@code FixedDepositDetailsValidator}</li>
 *   <li>Request DTO ({@link FixedDepositRequest}) decouples API from entity</li>
 *   <li>Proper HTTP verbs with {@code @PathVariable} IDs</li>
 * </ul>
 */
@RestController
@RequestMapping("/api/fixed-deposits")
public class FixedDepositRestController {

    private static final Logger log = LoggerFactory.getLogger(FixedDepositRestController.class);

    private final FixedDepositService fixedDepositService;
    private final BankAccountService bankAccountService;

    public FixedDepositRestController(FixedDepositService fixedDepositService,
                                      BankAccountService bankAccountService) {
        this.fixedDepositService = fixedDepositService;
        this.bankAccountService = bankAccountService;
    }

    // ── List all ──

    @GetMapping
    public ResponseEntity<List<FixedDepositDetails>> listAll() {
        log.info("GET /api/fixed-deposits");
        return ResponseEntity.ok(fixedDepositService.getFixedDeposits());
    }

    // ── Get by ID ──

    @GetMapping("/{id}")
    public ResponseEntity<FixedDepositDetails> getById(@PathVariable Long id) {
        log.info("GET /api/fixed-deposits/{}", id);
        return ResponseEntity.ok(fixedDepositService.getFixedDeposit(id));
    }

    // ── Create ──

    @PostMapping
    public ResponseEntity<FixedDepositDetails> create(
            @Valid @RequestBody FixedDepositRequest request) {

        log.info("POST /api/fixed-deposits — amount={}, tenure={}, accountId={}",
                request.amount(), request.tenure(), request.accountId());

        BankAccountDetails account = bankAccountService.findById(request.accountId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Bank account not found: " + request.accountId()));

        FixedDepositDetails fd = new FixedDepositDetails(
                request.amount(), request.tenure(), request.email());
        fd.setBankAccount(account);

        FixedDepositDetails saved = fixedDepositService.createFixedDeposit(fd);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // ── Edit ──

    @PutMapping("/{id}")
    public ResponseEntity<FixedDepositDetails> edit(
            @PathVariable Long id,
            @Valid @RequestBody FixedDepositRequest request) {

        log.info("PUT /api/fixed-deposits/{}", id);

        FixedDepositDetails fd = new FixedDepositDetails(
                request.amount(), request.tenure(), request.email());
        fd.setFixedDepositId(id);

        fixedDepositService.editFixedDeposit(fd);
        return ResponseEntity.ok(fixedDepositService.getFixedDeposit(id));
    }

    // ── Close (soft delete) ──

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> close(@PathVariable Long id) {
        log.info("DELETE /api/fixed-deposits/{}", id);
        fixedDepositService.closeFixedDeposit(id);
        return ResponseEntity.noContent().build();
    }

    // ── Query by bank account ──

    @GetMapping("/by-account/{accountId}")
    public ResponseEntity<List<FixedDepositDetails>> byAccount(
            @PathVariable Long accountId) {
        return ResponseEntity.ok(fixedDepositService.findByBankAccount(accountId));
    }

    // ── Query by tenure ──

    @GetMapping("/by-tenure/{tenure}")
    public ResponseEntity<List<FixedDepositDetails>> byTenure(
            @PathVariable int tenure) {
        return ResponseEntity.ok(fixedDepositService.findByTenure(tenure));
    }
}
