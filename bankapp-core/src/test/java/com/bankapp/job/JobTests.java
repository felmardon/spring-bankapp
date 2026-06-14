package com.bankapp.job;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.bankapp.domain.FixedDepositDetails;
import com.bankapp.repository.FixedDepositRepository;

/**
 * Unit tests for job classes.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Job Tests")
class JobTests {

    @Mock
    private FixedDepositRepository fixedDepositRepository;

    @InjectMocks
    private FixedDepositProcessorJob job;

    private List<FixedDepositDetails> inactiveDeposits;

    @BeforeEach
    void setUp() {
        inactiveDeposits = new ArrayList<>();
        FixedDepositDetails fd1 = new FixedDepositDetails(10_000, 12, "test1@example.com");
        fd1.setFixedDepositId(1L);
        fd1.setActive("N");
        inactiveDeposits.add(fd1);

        FixedDepositDetails fd2 = new FixedDepositDetails(5_000, 6, "test2@example.com");
        fd2.setFixedDepositId(2L);
        fd2.setActive("N");
        inactiveDeposits.add(fd2);
    }

    @Test
    @DisplayName("FixedDepositProcessorJob should be instantiable")
    void testFixedDepositProcessorJobInstantiable() {
        assertNotNull(job);
    }

    @Test
    @DisplayName("FixedDepositProcessorJob should be annotated with @Component")
    void testFixedDepositProcessorJobHasComponentAnnotation() {
        assertTrue(FixedDepositProcessorJob.class.isAnnotationPresent(Component.class));
    }

    @Test
    @DisplayName("FixedDepositProcessorJob should have processInactiveDeposits method")
    void testFixedDepositProcessorJobHasProcessMethod() throws NoSuchMethodException {
        assertNotNull(FixedDepositProcessorJob.class.getMethod("processInactiveDeposits"));
    }

    @Test
    @DisplayName("FixedDepositProcessorJob should have @Scheduled annotation")
    void testFixedDepositProcessorJobHasScheduledAnnotation() throws NoSuchMethodException {
        assertTrue(FixedDepositProcessorJob.class.getMethod("processInactiveDeposits")
                .isAnnotationPresent(Scheduled.class));
    }

    @Test
    @DisplayName("FixedDepositProcessorJob should have @Transactional annotation")
    void testFixedDepositProcessorJobHasTransactionalAnnotation() throws NoSuchMethodException {
        assertTrue(FixedDepositProcessorJob.class.getMethod("processInactiveDeposits")
                .isAnnotationPresent(Transactional.class));
    }

    @Test
    @DisplayName("processInactiveDeposits should handle empty list")
    void testProcessInactiveDepositsEmptyList() {
        when(fixedDepositRepository.findInactiveFixedDeposits()).thenReturn(new ArrayList<>());

        job.processInactiveDeposits();

        verify(fixedDepositRepository, times(1)).findInactiveFixedDeposits();
        verify(fixedDepositRepository, never()).save(any());
    }

    @Test
    @DisplayName("processInactiveDeposits should process inactive deposits")
    void testProcessInactiveDepositsWithItems() {
        when(fixedDepositRepository.findInactiveFixedDeposits()).thenReturn(inactiveDeposits);
        when(fixedDepositRepository.save(any(FixedDepositDetails.class))).thenReturn(inactiveDeposits.get(0));

        job.processInactiveDeposits();

        verify(fixedDepositRepository, times(1)).findInactiveFixedDeposits();
        verify(fixedDepositRepository, times(2)).save(any(FixedDepositDetails.class));
    }

    @Test
    @DisplayName("processInactiveDeposits should set deposits to active")
    void testProcessInactiveDepositsSetsActive() {
        when(fixedDepositRepository.findInactiveFixedDeposits()).thenReturn(inactiveDeposits);
        when(fixedDepositRepository.save(any(FixedDepositDetails.class))).thenReturn(inactiveDeposits.get(0));

        job.processInactiveDeposits();

        assertEquals("Y", inactiveDeposits.get(0).getActive());
        assertEquals("Y", inactiveDeposits.get(1).getActive());
    }
}
