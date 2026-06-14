package com.bankapp.service;

import java.time.LocalDate;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bankapp.domain.BankAccountDetails;
import com.bankapp.domain.FixedDepositDetails;
import com.bankapp.event.FixedDepositCreatedEvent;
import com.bankapp.exception.NoFixedDepositFoundException;
import com.bankapp.exception.NotEnoughBalanceException;
import com.bankapp.repository.BankAccountRepository;
import com.bankapp.repository.FixedDepositRepository;

/**
 * Business logic for fixed deposits.
 *
 * <p>Consolidated from:
 * <ul>
 *   <li>ch09 {@code FixedDepositServiceImpl} — transactional CRUD,
 *       balance subtraction, Spring Data queries</li>
 *   <li>ch10 {@code FixedDepositServiceImpl} — {@code @Cacheable} /
 *       {@code @CacheEvict} annotations</li>
 *   <li>ch12–14 web service impls — save / edit / close / list</li>
 *   <li>ch04 event publishing — application event on create</li>
 * </ul>
 */
@Service
@Transactional
public class FixedDepositServiceImpl implements FixedDepositService {

    private static final Logger log = LoggerFactory.getLogger(FixedDepositServiceImpl.class);

    private final FixedDepositRepository fixedDepositRepository;
    private final BankAccountRepository bankAccountRepository;
    private final ApplicationEventPublisher eventPublisher;

    public FixedDepositServiceImpl(FixedDepositRepository fixedDepositRepository,
                                   BankAccountRepository bankAccountRepository,
                                   ApplicationEventPublisher eventPublisher) {
        this.fixedDepositRepository = fixedDepositRepository;
        this.bankAccountRepository = bankAccountRepository;
        this.eventPublisher = eventPublisher;
    }

    // ── Core CRUD ──

    @Override
    @CacheEvict(value = "fixedDepositList", allEntries = true)
    public FixedDepositDetails createFixedDeposit(FixedDepositDetails fdd) {
        log.info("Creating fixed deposit: amount={}, tenure={}", fdd.getFdAmount(), fdd.getTenure());

        // Subtract from bank account (from ch9 BankAccountRepositoryImpl logic)
        BankAccountDetails account = fdd.getBankAccount();
        if (account != null && account.getAccountId() != null) {
            BankAccountDetails managed = bankAccountRepository.findById(account.getAccountId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Bank account not found: " + account.getAccountId()));

            if (managed.getBalanceAmount() < fdd.getFdAmount()) {
                throw new NotEnoughBalanceException(
                        managed.getAccountId(), fdd.getFdAmount(), managed.getBalanceAmount());
            }
            managed.setBalanceAmount(managed.getBalanceAmount() - fdd.getFdAmount());
            bankAccountRepository.save(managed);
            fdd.setBankAccount(managed);
        }

        // Set defaults
        if (fdd.getFdCreationDate() == null) {
            fdd.setFdCreationDate(LocalDate.now());
        }
        if (fdd.getActive() == null) {
            fdd.setActive("Y");
        }

        FixedDepositDetails saved = fixedDepositRepository.save(fdd);

        // Publish event (from ch4 event system, modernized)
        eventPublisher.publishEvent(new FixedDepositCreatedEvent(this, saved));

        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    @CachePut(value = "fixedDeposit", key = "#fixedDepositId")
    public FixedDepositDetails getFixedDeposit(Long fixedDepositId) {
        log.info("Fetching fixed deposit id={}", fixedDepositId);
        return fixedDepositRepository.findById(fixedDepositId)
                .orElseThrow(() -> new NoFixedDepositFoundException(fixedDepositId));
    }

    @Override
    @CacheEvict(value = {"fixedDeposit", "fixedDepositList"}, allEntries = true)
    public void editFixedDeposit(FixedDepositDetails fdd) {
        log.info("Editing fixed deposit id={}", fdd.getFixedDepositId());
        FixedDepositDetails existing = fixedDepositRepository.findById(fdd.getFixedDepositId())
                .orElseThrow(() -> new NoFixedDepositFoundException(fdd.getFixedDepositId()));

        existing.setFdAmount(fdd.getFdAmount());
        existing.setTenure(fdd.getTenure());
        existing.setEmail(fdd.getEmail());
        existing.setMaturityDate(fdd.getMaturityDate());
        fixedDepositRepository.save(existing);
    }

    @Override
    @CacheEvict(value = {"fixedDeposit", "fixedDepositList"}, allEntries = true)
    public void closeFixedDeposit(Long fixedDepositId) {
        log.info("Closing fixed deposit id={}", fixedDepositId);
        FixedDepositDetails fd = fixedDepositRepository.findById(fixedDepositId)
                .orElseThrow(() -> new NoFixedDepositFoundException(fixedDepositId));

        fd.setActive("N");
        fixedDepositRepository.save(fd);
    }

    // ── Queries ──

    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "fixedDepositList")
    public List<FixedDepositDetails> getFixedDeposits() {
        log.info("Listing all fixed deposits");
        return fixedDepositRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FixedDepositDetails> findByBankAccount(Long accountId) {
        return fixedDepositRepository.findByBankAccountAccountId(accountId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FixedDepositDetails> findByTenure(int tenure) {
        return fixedDepositRepository.findByTenure(tenure);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FixedDepositDetails> findByTenureLessThan(int tenure) {
        return fixedDepositRepository.findByTenureLessThan(tenure);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FixedDepositDetails> findByFdAmountGreaterThan(int fdAmount) {
        return fixedDepositRepository.findByFdAmountGreaterThan(fdAmount);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FixedDepositDetails> findByTenureAndFdAmount(int tenure, int fdAmount) {
        return fixedDepositRepository.findByTenureAndFdAmount(tenure, fdAmount);
    }

    // ── Aggregate ──

    @Override
    @Transactional(readOnly = true)
    public long count() {
        return fixedDepositRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public long countByTenure(int tenure) {
        return fixedDepositRepository.countByTenure(tenure);
    }
}
