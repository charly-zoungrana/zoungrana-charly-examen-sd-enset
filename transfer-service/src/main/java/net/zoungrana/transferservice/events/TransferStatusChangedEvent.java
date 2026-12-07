package net.zoungrana.transferservice.events;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import net.zoungrana.transferservice.domain.TransferStatus;

import java.util.Objects;

public class TransferStatusChangedEvent {
    private final String transferId;
    private final TransferStatus newStatus;

    @JsonCreator
    public TransferStatusChangedEvent(
            @JsonProperty("transferId") String transferId,
            @JsonProperty("newStatus") TransferStatus newStatus) {
        this.transferId = transferId;
        this.newStatus = newStatus;
    }

    public String getTransferId() { return transferId; }
    public TransferStatus getNewStatus() { return newStatus; }

    @Override
    public boolean equals(Object other) {
        return this == other || other instanceof TransferStatusChangedEvent that
                && Objects.equals(transferId, that.transferId) && newStatus == that.newStatus;
    }

    @Override
    public int hashCode() {
        return Objects.hash(transferId, newStatus);
    }
}
