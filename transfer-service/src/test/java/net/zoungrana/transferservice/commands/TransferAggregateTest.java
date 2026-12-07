package net.zoungrana.transferservice.commands;

import net.zoungrana.transferservice.domain.TransferStatus;
import net.zoungrana.transferservice.domain.TransferType;
import net.zoungrana.transferservice.events.TransferCreatedEvent;
import net.zoungrana.transferservice.events.TransferStatusChangedEvent;
import org.axonframework.test.aggregate.AggregateTestFixture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.math.BigDecimal;
import java.time.Instant;

class TransferAggregateTest {
    private static final Instant DATE = Instant.parse("2026-12-07T10:00:00Z");
    private AggregateTestFixture<TransferAggregate> fixture;

    @BeforeEach
    void setUp() {
        fixture = new AggregateTestFixture<>(TransferAggregate.class);
    }

    @Test
    void createsTransferWithPendingStatusWhenAmountAndBalanceAreValid() {
        fixture.givenNoPriorActivity()
                .when(validCreateCommand("transfer-1", "250.00"))
                .expectSuccessfulHandlerExecution()
                .expectEvents(createdEvent("transfer-1", "250.00"));
    }

    @Test
    void rejectsAmountEqualToOneHundredDh() {
        fixture.givenNoPriorActivity()
                .when(validCreateCommand("transfer-2", "100.00"))
                .expectException(IllegalArgumentException.class)
                .expectNoEvents();
    }

    @Test
    void rejectsTransferAboveSimulatedSourceBalance() {
        fixture.givenNoPriorActivity()
                .when(validCreateCommand("transfer-3", "5000.01"))
                .expectException(IllegalArgumentException.class)
                .expectNoEvents();
    }

    @ParameterizedTest
    @EnumSource(value = TransferStatus.class, names = {"EXECUTED", "REJECTED", "CANCELED"})
    void allowsEachTerminalTransitionFromPending(TransferStatus nextStatus) {
        fixture.given(createdEvent("transfer-4", "300.00"))
                .when(new ChangeTransferStatusCommand("transfer-4", nextStatus))
                .expectSuccessfulHandlerExecution()
                .expectEvents(new TransferStatusChangedEvent("transfer-4", nextStatus));
    }

    @Test
    void doesNotAllowASecondTransitionAfterTransferIsTerminal() {
        fixture.given(createdEvent("transfer-5", "300.00"),
                        new TransferStatusChangedEvent("transfer-5", TransferStatus.EXECUTED))
                .when(new ChangeTransferStatusCommand("transfer-5", TransferStatus.CANCELED))
                .expectException(IllegalStateException.class)
                .expectNoEvents();
    }

    @Test
    void doesNotAllowTransitionBackToPending() {
        fixture.given(createdEvent("transfer-6", "300.00"))
                .when(new ChangeTransferStatusCommand("transfer-6", TransferStatus.PENDING))
                .expectException(IllegalArgumentException.class)
                .expectNoEvents();
    }

    private CreateTransferCommand validCreateCommand(String id, String amount) {
        return new CreateTransferCommand(id, "beneficiary-1", "123456789012345678901234",
                new BigDecimal(amount), "Test transfer", DATE, TransferType.NORMAL);
    }

    private TransferCreatedEvent createdEvent(String id, String amount) {
        return new TransferCreatedEvent(id, "beneficiary-1", "123456789012345678901234",
                new BigDecimal(amount), "Test transfer", DATE, TransferType.NORMAL,
                TransferStatus.PENDING);
    }
}
