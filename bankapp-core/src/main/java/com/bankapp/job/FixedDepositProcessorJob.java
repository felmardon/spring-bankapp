package com.bankapp.job;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.bankapp.domain.FixedDepositDetails;
import com.bankapp.repository.FixedDepositRepository;

/**
 * Periodically processes inactive fixed deposits.
 *
 * <p>From ch10's {@code FixedDepositProcessorJob}. The original used
 * raw JDBC via {@code FixedDepositDaoImpl} and sent actual emails
 * via {@code JavaMailSender}. This version:
 * <ul>
 *   <li>Uses Spring Data repository instead of JDBC</li>
 *   <li>Logs instead of sending real emails (plug in
 *       {@code JavaMailSender} when SMTP is configured)</li>
 * </ul>
 */
@Component
public class FixedDepositProcessorJob {

    private static final Logger log = LoggerFactory.getLogger(FixedDepositProcessorJob.class);

    private final FixedDepositRepository fixedDepositRepository;

    public FixedDepositProcessorJob(FixedDepositRepository fixedDepositRepository) {
        this.fixedDepositRepository = fixedDepositRepository;
    }

    /**
     * Runs every 60 seconds. Finds inactive deposits, "sends" a
     * notification, and marks them active.
     */
    @Scheduled(fixedRate = 60_000, initialDelay = 10_000)
    @Transactional
    public void processInactiveDeposits() {
        List<FixedDepositDetails> inactive = fixedDepositRepository.findInactiveFixedDeposits();

        if (inactive.isEmpty()) {
            return;
        }

        log.info("Found {} inactive fixed deposit(s) to process", inactive.size());

        for (FixedDepositDetails fd : inactive) {
            // TODO: send actual email when JavaMailSender is configured
            log.info("Would send activation email to {} for deposit id={}",
                    fd.getEmail(), fd.getFixedDepositId());

            fd.setActive("Y");
            fixedDepositRepository.save(fd);
        }

        log.info("Processed {} deposit(s)", inactive.size());
    }
}
