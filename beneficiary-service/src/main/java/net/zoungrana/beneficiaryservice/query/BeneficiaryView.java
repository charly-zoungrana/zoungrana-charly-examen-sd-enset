package net.zoungrana.beneficiaryservice.query;

import net.zoungrana.beneficiaryservice.domain.PersonType;

public record BeneficiaryView(
        String beneficiaryId,
        String lastName,
        String firstName,
        String rib,
        PersonType personType) {
}
