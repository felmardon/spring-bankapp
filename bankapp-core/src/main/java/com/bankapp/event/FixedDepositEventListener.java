package com.bankapp.event;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.bankapp.domain.FixedDepositDetails;

/**
 * Reacts to domain events published by the service layer.
 *
 * <p>Replaces ch04's pluggable {@code EventSender} strategy
 * ({@code DatabaseEventSender}, {@code MessagingEventSender},
 * {@code WebServiceEventSender}) with Spring's declarative
 * {@code @EventListener}. Additional listeners (email, JMS, audit)
 * can be added as separate beans without modifying the service.
 */
@Component
public class FixedDepositEventListener {

    private static final Logger log = LoggerFactory.getLogger(FixedDepositEventListener.class);

    @EventListener
    public void onFixedDepositCreated(FixedDepositCreatedEvent event) {
        FixedDepositDetails fd = event.getFixedDepositDetails();
        log.info("EVENT: Fixed deposit created — id={}, amount={}, email={}",
                fd.getFixedDepositId(), fd.getFdAmount(), fd.getEmail());

        // TODO: Phase 3+ — send confirmation email, push to JMS queue, etc.
    }
}
