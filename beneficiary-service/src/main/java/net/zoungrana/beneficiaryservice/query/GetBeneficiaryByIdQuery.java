package net.zoungrana.beneficiaryservice.query;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class GetBeneficiaryByIdQuery {
    private final String beneficiaryId;

    @JsonCreator
    public GetBeneficiaryByIdQuery(@JsonProperty("beneficiaryId") String beneficiaryId) {
        this.beneficiaryId = beneficiaryId;
    }

    public String getBeneficiaryId() {
        return beneficiaryId;
    }
}
