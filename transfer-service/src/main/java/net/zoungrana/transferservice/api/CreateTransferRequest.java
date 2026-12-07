package net.zoungrana.transferservice.api;

import net.zoungrana.transferservice.domain.TransferType;

import java.math.BigDecimal;
import java.time.Instant;

public record CreateTransferRequest(
        String beneficiaryId,
        String sourceAccountRib,
        BigDecimal amount,
        String description,
        Instant date,
        TransferType type) {
}
