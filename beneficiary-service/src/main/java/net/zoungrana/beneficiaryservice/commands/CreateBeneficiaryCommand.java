package net.zoungrana.beneficiaryservice.commands;

import net.zoungrana.beneficiaryservice.domain.PersonType;

public record CreateBeneficiaryCommand(
        String beneficiaryId,
        String lastName,
        String firstName,
        String rib,
        PersonType personType) {
}
