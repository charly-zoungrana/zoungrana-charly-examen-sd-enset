package net.zoungrana.transferservice.query;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import net.zoungrana.transferservice.domain.TransferStatus;
import net.zoungrana.transferservice.domain.TransferType;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "transfer_projection")
public class TransferProjection {
    @Id
    private String transferId;
    private String beneficiaryId;
    private String sourceAccountRib;
    @Column(precision = 19, scale = 2)
    private BigDecimal amount;
    private String description;
    private Instant date;
    @Enumerated(EnumType.STRING)
    private TransferType type;
    @Enumerated(EnumType.STRING)
    private TransferStatus status;

    protected TransferProjection() {
    }

    public TransferProjection(String transferId, String beneficiaryId, String sourceAccountRib,
                              BigDecimal amount, String description, Instant date,
                              TransferType type, TransferStatus status) {
        this.transferId = transferId;
        this.beneficiaryId = beneficiaryId;
        this.sourceAccountRib = sourceAccountRib;
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.type = type;
        this.status = status;
    }

    public void changeStatus(TransferStatus status) {
        this.status = status;
    }

    public TransferView toView() {
        return new TransferView(transferId, beneficiaryId, sourceAccountRib, amount,
                description, date, type, status);
    }
}
