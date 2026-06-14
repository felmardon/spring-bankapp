package com.bankapp.event;

import org.springframework.context.ApplicationEvent;

import com.bankapp.domain.FixedDepositDetails;

/**
 * Published when a new fixed deposit is successfully created.
 *
 * <p>Modernized from ch04's custom {@code Event} interface +
 * {@code FixedDepositCreatedEvent} class. The original used a
 * hand-rolled event system with {@code Map<String, Object>} data
 * and pluggable {@code EventSender} strategies (database, messaging,
 * web service). This version uses Spring's built-in
 * {@link ApplicationEvent} mechanism — any {@code @EventListener}
 * bean can react to it.
 *
 * <p>Usage example:
 * <pre>
 * {@literal @}Component
 * public class DepositNotifier {
 *     {@literal @}EventListener
 *     public void onDeposit(FixedDepositCreatedEvent event) {
 *         // send email, log audit trail, push to JMS, etc.
 *     }
 * }
 * </pre>
 */
public class FixedDepositCreatedEvent extends ApplicationEvent {

    private final FixedDepositDetails fixedDepositDetails;

    public FixedDepositCreatedEvent(Object source, FixedDepositDetails fixedDepositDetails) {
        super(source);
        this.fixedDepositDetails = fixedDepositDetails;
    }

    public FixedDepositDetails getFixedDepositDetails() {
        return fixedDepositDetails;
    }
}
