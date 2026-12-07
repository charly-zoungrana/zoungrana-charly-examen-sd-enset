package net.zoungrana.transferservice.query;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class GetTransferByIdQuery {
    private final String transferId;

    @JsonCreator
    public GetTransferByIdQuery(@JsonProperty("transferId") String transferId) {
        this.transferId = transferId;
    }

    public String getTransferId() {
        return transferId;
    }
}
