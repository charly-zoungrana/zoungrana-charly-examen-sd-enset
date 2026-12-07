package net.zoungrana.transferservice.commands;

import net.zoungrana.transferservice.domain.TransferStatus;
import net.zoungrana.transferservice.domain.TransferType;
import net.zoungrana.transferservice.events.TransferCreatedEvent;
import net.zoungrana.transferservice.events.TransferStatusChangedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;
import java.time.Instant;

@Aggregate
public class TransferAggregate {
    private static final BigDecimal MINIMUM_AMOUNT = new BigDecimal("100.00");

    @AggregateIdentifier
    private String transferId;
    private String beneficiaryId;
    private String sourceAccountRib;
    private BigDecimal amount;
    private String description;
    private Instant date;
    private TransferType type;
    private TransferStatus status;

    protected TransferAggregate() {
        // Required by Axon when replaying this aggregate's event stream.
    }

    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {
        validate(command);
        AggregateLifecycle.apply(new TransferCreatedEvent(
                command.getTransferId().trim(),
                command.getBeneficiaryId().trim(),
                command.getSourceAccountRib().trim(),
                command.getAmount(),
                command.getDescription().trim(),
                command.getDate(),
                command.getType(),
                TransferStatus.PENDING));
    }

    @CommandHandler
    public void handle(ChangeTransferStatusCommand command) {
        if (command == null || command.getNewStatus() == null) {
            throw new IllegalArgumentException("Le nouvel état du virement est obligatoire.");
        }
        if (status != TransferStatus.PENDING) {
            throw new IllegalStateException("Seul un virement PENDING peut changer d'état.");
        }
        if (command.getNewStatus() == TransferStatus.PENDING) {
            throw new IllegalArgumentException("Un virement PENDING ne peut pas revenir à PENDING.");
        }
        AggregateLifecycle.apply(new TransferStatusChangedEvent(transferId, command.getNewStatus()));
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        transferId = event.getTransferId();
        beneficiaryId = event.getBeneficiaryId();
        sourceAccountRib = event.getSourceAccountRib();
        amount = event.getAmount();
        description = event.getDescription();
        date = event.getDate();
        type = event.getType();
        status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(TransferStatusChangedEvent event) {
        status = event.getNewStatus();
    }

    private void validate(CreateTransferCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("La commande de création est obligatoire.");
        }
        if (isBlank(command.getTransferId())) {
            throw new IllegalArgumentException("L'identifiant du virement est obligatoire.");
        }
        if (isBlank(command.getBeneficiaryId())) {
            throw new IllegalArgumentException("L'identifiant du bénéficiaire est obligatoire.");
        }
        if (isBlank(command.getSourceAccountRib())) {
            throw new IllegalArgumentException("Le RIB du compte source est obligatoire.");
        }
        if (command.getAmount() == null || command.getAmount().compareTo(MINIMUM_AMOUNT) <= 0) {
            throw new IllegalArgumentException("Le montant du virement doit être strictement supérieur à 100 DH.");
        }
        if (isBlank(command.getDescription())) {
            throw new IllegalArgumentException("La description du virement est obligatoire.");
        }
        if (command.getDate() == null) {
            throw new IllegalArgumentException("La date du virement est obligatoire.");
        }
        if (command.getType() == null) {
            throw new IllegalArgumentException("Le type du virement est obligatoire.");
        }
        if (command.getAmount().compareTo(simulateSourceBalance(command.getSourceAccountRib())) > 0) {
            throw new IllegalArgumentException("Le solde simulé du compte source est insuffisant.");
        }
    }

    /** POC: simulates a balance service returning 5,000 DH for a well-formed 24-digit RIB. */
    private BigDecimal simulateSourceBalance(String sourceRib) {
//        if (sourceRib == null || !sourceRib.trim().matches("\\d{24}")
//                || sourceRib.trim().matches("0{24}")) {
//            return BigDecimal.ZERO;
//        }
        return new BigDecimal("5000");
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
