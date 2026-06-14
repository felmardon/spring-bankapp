package com.bankapp.reactive.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bankapp.reactive.domain.BankAccountDetails;
import com.bankapp.reactive.service.ReactiveBankAccountService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Reactive REST controller using WebFlux.
 * Consolidated from ch19's BankAccountController.
 *
 * Returns Mono/Flux directly — Spring WebFlux handles
 * the reactive subscription and streaming.
 *
 * The SSE endpoint demonstrates Server-Sent Events (from ch19).
 */
@RestController
@RequestMapping("/api/bankaccount")
public class BankAccountReactiveController {

    private final ReactiveBankAccountService service;

    public BankAccountReactiveController(ReactiveBankAccountService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Mono<String> create(@RequestBody BankAccountDetails account) {
        return service.createBankAccount(account);
    }

    @PostMapping("/save")
    public Mono<BankAccountDetails> save(@RequestBody BankAccountDetails account) {
        return service.saveBankAccount(account);
    }

    @GetMapping("/findOne/{id}")
    public Mono<BankAccountDetails> findOne(@PathVariable String id) {
        return service.findOne(id);
    }

    @GetMapping("/findByBalance/{balance}")
    public Flux<BankAccountDetails> findByBalance(@PathVariable int balance) {
        return service.findByBalance(balance);
    }

    @GetMapping("/findByCustomQuery/{balance}")
    public Flux<BankAccountDetails> findByCustomQuery(@PathVariable int balance) {
        return service.findByCustomQuery(balance);
    }

    /**
     * Server-Sent Events endpoint (from ch19).
     * Streams results one at a time with a 1-second delay.
     */
    @GetMapping(path = "/stream/{balance}", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<BankAccountDetails> streamByBalance(@PathVariable int balance) {
        return service.findByCustomQuery(balance)
                .delayElements(java.time.Duration.ofSeconds(1));
    }

    @PutMapping("/addFixedDeposit/{accountId}/{amount}")
    public Mono<Void> addFixedDeposit(
            @PathVariable String accountId,
            @PathVariable int amount) {
        return service.addFixedDeposit(accountId, amount);
    }
}
