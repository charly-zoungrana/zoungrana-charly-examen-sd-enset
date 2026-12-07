package net.zoungrana.beneficiaryservice.query;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class BeneficiaryListResponse {
    private final List<BeneficiaryView> beneficiaries;

    @JsonCreator
    public BeneficiaryListResponse(@JsonProperty("beneficiaries") List<BeneficiaryView> beneficiaries) {
        this.beneficiaries = beneficiaries == null ? List.of() : List.copyOf(beneficiaries);
    }

    public List<BeneficiaryView> getBeneficiaries() {
        return beneficiaries;
    }
}
