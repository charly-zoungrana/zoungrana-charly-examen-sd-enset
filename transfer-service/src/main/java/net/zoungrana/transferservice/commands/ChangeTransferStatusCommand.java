package net.zoungrana.transferservice.commands;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import net.zoungrana.transferservice.domain.TransferStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public class ChangeTransferStatusCommand {
    @TargetAggregateIdentifier
    private final String transferId;
    private final TransferStatus newStatus;

    @JsonCreator
    public ChangeTransferStatusCommand(
            @JsonProperty("transferId") String transferId,
            @JsonProperty("newStatus") TransferStatus newStatus) {
        this.transferId = transferId;
        this.newStatus = newStatus;
    }

    public String getTransferId() { return transferId; }
    public TransferStatus getNewStatus() { return newStatus; }
}
