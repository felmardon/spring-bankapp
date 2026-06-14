package com.bankapp.event;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.context.ApplicationEvent;
import org.springframework.stereotype.Component;

import com.bankapp.domain.FixedDepositDetails;

/**
 * Unit tests for event classes.
 */
@DisplayName("Event Tests")
class EventTests {

    @Test
    @DisplayName("FixedDepositCreatedEvent should be instantiable")
    void testFixedDepositCreatedEventInstantiable() {
        FixedDepositDetails fd = new FixedDepositDetails(10_000, 12, "test@example.com");
        FixedDepositCreatedEvent event = new FixedDepositCreatedEvent(this, fd);
        
        assertNotNull(event);
    }

    @Test
    @DisplayName("FixedDepositCreatedEvent should extend ApplicationEvent")
    void testFixedDepositCreatedEventExtendsApplicationEvent() {
        assertTrue(ApplicationEvent.class.isAssignableFrom(FixedDepositCreatedEvent.class));
    }

    @Test
    @DisplayName("FixedDepositCreatedEvent should store fixed deposit details")
    void testFixedDepositCreatedEventStoresDetails() {
        FixedDepositDetails fd = new FixedDepositDetails(10_000, 12, "test@example.com");
        fd.setFixedDepositId(1L);
        
        FixedDepositCreatedEvent event = new FixedDepositCreatedEvent(this, fd);
        
        assertEquals(fd, event.getFixedDepositDetails());
        assertEquals(1L, event.getFixedDepositDetails().getFixedDepositId());
    }

    @Test
    @DisplayName("FixedDepositCreatedEvent should store source")
    void testFixedDepositCreatedEventStoresSource() {
        FixedDepositDetails fd = new FixedDepositDetails(10_000, 12, "test@example.com");
        Object source = new Object();
        
        FixedDepositCreatedEvent event = new FixedDepositCreatedEvent(source, fd);
        
        assertEquals(source, event.getSource());
    }

    @Test
    @DisplayName("FixedDepositEventListener should be instantiable")
    void testFixedDepositEventListenerInstantiable() {
        FixedDepositEventListener listener = new FixedDepositEventListener();
        assertNotNull(listener);
    }

    @Test
    @DisplayName("FixedDepositEventListener should be annotated with @Component")
    void testFixedDepositEventListenerHasComponentAnnotation() {
        assertTrue(FixedDepositEventListener.class.isAnnotationPresent(Component.class));
    }

    @Test
    @DisplayName("FixedDepositEventListener should have onFixedDepositCreated method")
    void testFixedDepositEventListenerHasEventHandlerMethod() throws NoSuchMethodException {
        assertNotNull(FixedDepositEventListener.class.getMethod("onFixedDepositCreated", FixedDepositCreatedEvent.class));
    }
}
