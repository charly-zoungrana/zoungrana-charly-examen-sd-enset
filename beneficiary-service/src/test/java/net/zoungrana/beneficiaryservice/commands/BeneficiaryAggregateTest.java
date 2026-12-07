package net.zoungrana.beneficiaryservice.commands;

import net.zoungrana.beneficiaryservice.domain.PersonType;
import net.zoungrana.beneficiaryservice.events.BeneficiaryCreatedEvent;
import org.axonframework.test.aggregate.AggregateTestFixture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BeneficiaryAggregateTest {
    private AggregateTestFixture<BeneficiaryAggregate> fixture;

    @BeforeEach
    void setUp() {
        fixture = new AggregateTestFixture<>(BeneficiaryAggregate.class);
    }

    @Test
    void createsBeneficiaryWhenRibIsValid() {
        fixture.givenNoPriorActivity()
                .when(new CreateBeneficiaryCommand("benef-1", "  El Amrani ", " Salma ",
                        "123456789012345678901234", PersonType.PHYSICAL))
                .expectSuccessfulHandlerExecution()
                .expectEvents(new BeneficiaryCreatedEvent("benef-1", "El Amrani", "Salma",
                        "123456789012345678901234", PersonType.PHYSICAL));
    }

    @Test
    void rejectsInvalidRibWithoutPublishingEvent() {
        fixture.givenNoPriorActivity()
                .when(new CreateBeneficiaryCommand("benef-2", "El Amrani", "Salma",
                        "1234", PersonType.PHYSICAL))
                .expectException(IllegalArgumentException.class)
                .expectNoEvents();
    }

    @Test
    void rejectsMissingLastName() {
        fixture.givenNoPriorActivity()
                .when(new CreateBeneficiaryCommand("benef-3", " ", "Salma",
                        "123456789012345678901234", PersonType.PHYSICAL))
                .expectException(IllegalArgumentException.class)
                .expectNoEvents();
    }
}
