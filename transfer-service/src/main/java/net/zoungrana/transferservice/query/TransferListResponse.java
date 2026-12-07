package net.zoungrana.transferservice.query;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class TransferListResponse {
    private final List<TransferView> transfers;

    @JsonCreator
    public TransferListResponse(@JsonProperty("transfers") List<TransferView> transfers) {
        this.transfers = transfers == null ? List.of() : List.copyOf(transfers);
    }

    public List<TransferView> getTransfers() {
        return transfers;
    }
}
