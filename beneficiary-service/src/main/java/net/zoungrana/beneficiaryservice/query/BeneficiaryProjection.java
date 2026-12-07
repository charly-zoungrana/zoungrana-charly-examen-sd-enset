package net.zoungrana.beneficiaryservice.query;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import net.zoungrana.beneficiaryservice.domain.PersonType;

@Entity
@Table(name = "beneficiaries")
public class BeneficiaryProjection {
    @Id
    private String beneficiaryId;
    private String lastName;
    private String firstName;
    private String rib;
    @Enumerated(EnumType.STRING)
    private PersonType personType;

    protected BeneficiaryProjection() {
    }

    public BeneficiaryProjection(String beneficiaryId, String lastName, String firstName,
                                 String rib, PersonType personType) {
        this.beneficiaryId = beneficiaryId;
        this.lastName = lastName;
        this.firstName = firstName;
        this.rib = rib;
        this.personType = personType;
    }

    public BeneficiaryView toView() {
        return new BeneficiaryView(beneficiaryId, lastName, firstName, rib, personType);
    }
}
