package net.zoungrana.beneficiaryservice.events;

import net.zoungrana.beneficiaryservice.domain.PersonType;

public record BeneficiaryCreatedEvent(
        String beneficiaryId,
        String lastName,
        String firstName,
        String rib,
        PersonType personType) {
}
