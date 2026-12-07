package net.zoungrana.beneficiaryservice.commands;

import net.zoungrana.beneficiaryservice.domain.PersonType;
import net.zoungrana.beneficiaryservice.events.BeneficiaryCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class BeneficiaryAggregate {
    @AggregateIdentifier
    private String beneficiaryId;
    private String lastName;
    private String firstName;
    private String rib;
    private PersonType personType;

    protected BeneficiaryAggregate() {
        // Required by Axon when it rebuilds the aggregate from its event stream.
    }

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {
        validate(command);
        AggregateLifecycle.apply(new BeneficiaryCreatedEvent(
                command.getBeneficiaryId().trim(),
                command.getLastName().trim(),
                normalizeOptional(command.getFirstName()),
                command.getRib().trim(),
                command.getPersonType()));
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        beneficiaryId = event.beneficiaryId();
        lastName = event.lastName();
        firstName = event.firstName();
        rib = event.rib();
        personType = event.personType();
    }

    private void validate(CreateBeneficiaryCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("La commande est obligatoire.");
        }
        if (isBlank(command.getBeneficiaryId())) {
            throw new IllegalArgumentException("L'identifiant du bénéficiaire est obligatoire.");
        }
        if (isBlank(command.getLastName())) {
            throw new IllegalArgumentException("Le nom du bénéficiaire est obligatoire.");
        }
        if (command.getPersonType() == null) {
            throw new IllegalArgumentException("Le type de personne est obligatoire.");
        }
//        if (!simulateRibValidation(command.getRib())) {
//            throw new IllegalArgumentException("RIB invalide : le service de validation simulé l'a refusé.");
//        }
    }

    /** POC: simule le service REST bancaire en vérifiant le format marocain à 24 chiffres. */
    private boolean simulateRibValidation(String candidate) {
        return candidate != null && candidate.trim().matches("\\d{24}")
                && !candidate.trim().matches("0{24}");
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private String normalizeOptional(String value) {
        return isBlank(value) ? null : value.trim();
    }
}
