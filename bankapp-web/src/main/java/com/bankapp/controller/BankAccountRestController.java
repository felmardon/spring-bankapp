package com.bankapp.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bankapp.domain.BankAccountDetails;
import com.bankapp.dto.BankAccountRequest;
import com.bankapp.service.BankAccountService;

import jakarta.validation.Valid;

/**
 * REST API for bank account operations.
 *
 * <p>The original book chapters didn't have a dedicated account REST
 * controller — account creation was always done programmatically in
 * {@code BankApp.main()} or test classes. This controller exposes
 * account operations as a proper REST resource.
 */
@RestController
@RequestMapping("/api/accounts")
public class BankAccountRestController {

    private static final Logger log = LoggerFactory.getLogger(BankAccountRestController.class);

    private final BankAccountService bankAccountService;

    public BankAccountRestController(BankAccountService bankAccountService) {
        this.bankAccountService = bankAccountService;
    }

    @GetMapping
    public ResponseEntity<List<BankAccountDetails>> listAll() {
        log.info("GET /api/accounts");
        return ResponseEntity.ok(bankAccountService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BankAccountDetails> getById(@PathVariable Long id) {
        log.info("GET /api/accounts/{}", id);
        return ResponseEntity.ok(
                bankAccountService.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException(
                                "Bank account not found: " + id)));
    }

    @PostMapping
    public ResponseEntity<BankAccountDetails> create(
            @Valid @RequestBody BankAccountRequest request) {

        log.info("POST /api/accounts — initialBalance={}", request.initialBalance());
        BankAccountDetails account = new BankAccountDetails(request.initialBalance());
        BankAccountDetails saved = bankAccountService.createBankAccount(account);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
