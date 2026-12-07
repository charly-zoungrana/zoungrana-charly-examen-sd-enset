package net.zoungrana.beneficiaryservice.query;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import net.zoungrana.beneficiaryservice.domain.PersonType;

public class BeneficiaryView {
    private String beneficiaryId;
    private String lastName;
    private String firstName;
    private String rib;
    private PersonType personType;

    public BeneficiaryView() {
        // XStream uses this constructor when it rebuilds Axon query responses.
    }

    @JsonCreator
    public BeneficiaryView(
            @JsonProperty("beneficiaryId") String beneficiaryId,
            @JsonProperty("lastName") String lastName,
            @JsonProperty("firstName") String firstName,
            @JsonProperty("rib") String rib,
            @JsonProperty("personType") PersonType personType) {
        this.beneficiaryId = beneficiaryId;
        this.lastName = lastName;
        this.firstName = firstName;
        this.rib = rib;
        this.personType = personType;
    }

    public String getBeneficiaryId() { return beneficiaryId; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getRib() { return rib; }
    public PersonType getPersonType() { return personType; }
}
