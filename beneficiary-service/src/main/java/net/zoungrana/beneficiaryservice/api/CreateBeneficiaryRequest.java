package net.zoungrana.beneficiaryservice.api;

import net.zoungrana.beneficiaryservice.domain.PersonType;

public record CreateBeneficiaryRequest(String lastName, String firstName, String rib, PersonType personType) {
}
