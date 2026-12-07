package net.zoungrana.transferservice.mcp;

import java.math.BigDecimal;
import java.time.Instant;

public record TransferToolView(String transferId, String beneficiaryId, String maskedSourceRib,
                               BigDecimal amount, String description, Instant date,
                               String type, String status) {
}
