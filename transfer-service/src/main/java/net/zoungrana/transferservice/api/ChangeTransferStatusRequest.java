package net.zoungrana.transferservice.api;

import net.zoungrana.transferservice.domain.TransferStatus;

public record ChangeTransferStatusRequest(TransferStatus status) {
}
