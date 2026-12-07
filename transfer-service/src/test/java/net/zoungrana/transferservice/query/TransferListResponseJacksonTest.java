package net.zoungrana.transferservice.query;

import com.fasterxml.jackson.databind.ObjectMapper;
import net.zoungrana.transferservice.domain.TransferStatus;
import net.zoungrana.transferservice.domain.TransferType;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class TransferListResponseJacksonTest {
    private final ObjectMapper objectMapper = new ObjectMapper().findAndRegisterModules();

    @Test
    void deserializesTypedTransferViewsInsideResponseWrapper() throws Exception {
        TransferView view = new TransferView("transfer-1", "beneficiary-1",
                "123456789012345678901234", new BigDecimal("250.00"),
                "Test transfer", Instant.parse("2026-12-07T10:00:00Z"),
                TransferType.NORMAL, TransferStatus.PENDING);
        TransferListResponse original = new TransferListResponse(List.of(view));

        byte[] json = objectMapper.writeValueAsBytes(original);
        TransferListResponse restored = objectMapper.readValue(json, TransferListResponse.class);

        assertEquals(1, restored.getTransfers().size());
        TransferView restoredView = assertInstanceOf(TransferView.class, restored.getTransfers().getFirst());
        assertEquals("transfer-1", restoredView.getTransferId());
        assertEquals(TransferStatus.PENDING, restoredView.getStatus());
    }
}
