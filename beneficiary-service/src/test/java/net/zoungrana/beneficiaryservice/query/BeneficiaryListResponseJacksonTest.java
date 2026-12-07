package net.zoungrana.beneficiaryservice.query;

import com.fasterxml.jackson.databind.ObjectMapper;
import net.zoungrana.beneficiaryservice.domain.PersonType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class BeneficiaryListResponseJacksonTest {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void deserializesTypedBeneficiaryViewsInsideResponseWrapper() throws Exception {
        BeneficiaryListResponse original = new BeneficiaryListResponse(List.of(
                new BeneficiaryView("benef-1", "El Amrani", "Salma",
                        "123456789012345678901234", PersonType.PHYSICAL)));

        byte[] json = objectMapper.writeValueAsBytes(original);
        BeneficiaryListResponse restored = objectMapper.readValue(json, BeneficiaryListResponse.class);

        assertEquals(1, restored.getBeneficiaries().size());
        BeneficiaryView view = assertInstanceOf(BeneficiaryView.class, restored.getBeneficiaries().getFirst());
        assertEquals("benef-1", view.getBeneficiaryId());
        assertEquals(PersonType.PHYSICAL, view.getPersonType());
    }
}
