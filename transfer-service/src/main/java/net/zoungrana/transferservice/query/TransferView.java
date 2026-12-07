package net.zoungrana.transferservice.query;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import net.zoungrana.transferservice.domain.TransferStatus;
import net.zoungrana.transferservice.domain.TransferType;

import java.math.BigDecimal;
import java.time.Instant;

public class TransferView {
    private final String transferId;
    private final String beneficiaryId;
    private final String sourceAccountRib;
    private final BigDecimal amount;
    private final String description;
    private final Instant date;
    private final TransferType type;
    private final TransferStatus status;

    @JsonCreator
    public TransferView(
            @JsonProperty("transferId") String transferId,
            @JsonProperty("beneficiaryId") String beneficiaryId,
            @JsonProperty("sourceAccountRib") String sourceAccountRib,
            @JsonProperty("amount") BigDecimal amount,
            @JsonProperty("description") String description,
            @JsonProperty("date") Instant date,
            @JsonProperty("type") TransferType type,
            @JsonProperty("status") TransferStatus status) {
        this.transferId = transferId;
        this.beneficiaryId = beneficiaryId;
        this.sourceAccountRib = sourceAccountRib;
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.type = type;
        this.status = status;
    }

    public String getTransferId() { return transferId; }
    public String getBeneficiaryId() { return beneficiaryId; }
    public String getSourceAccountRib() { return sourceAccountRib; }
    public BigDecimal getAmount() { return amount; }
    public String getDescription() { return description; }
    public Instant getDate() { return date; }
    public TransferType getType() { return type; }
    public TransferStatus getStatus() { return status; }
}
