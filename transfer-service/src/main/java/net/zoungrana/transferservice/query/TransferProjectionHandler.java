package net.zoungrana.transferservice.query;

import net.zoungrana.transferservice.events.TransferCreatedEvent;
import net.zoungrana.transferservice.events.TransferStatusChangedEvent;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TransferProjectionHandler {
    private final TransferRepository repository;

    public TransferProjectionHandler(TransferRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(TransferCreatedEvent event) {
        repository.save(new TransferProjection(event.getTransferId(), event.getBeneficiaryId(),
                event.getSourceAccountRib(), event.getAmount(), event.getDescription(),
                event.getDate(), event.getType(), event.getStatus()));
    }

    @EventHandler
    public void on(TransferStatusChangedEvent event) {
        repository.findById(event.getTransferId()).ifPresent(projection -> {
            projection.changeStatus(event.getNewStatus());
            repository.save(projection);
        });
    }

    @QueryHandler
    public TransferListResponse handle(GetAllTransfersQuery query) {
        List<TransferView> transfers = repository.findAll().stream()
                .map(TransferProjection::toView)
                .toList();
        return new TransferListResponse(transfers);
    }

    @QueryHandler
    public TransferView handle(GetTransferByIdQuery query) {
        return repository.findById(query.getTransferId())
                .map(TransferProjection::toView)
                .orElse(null);
    }
}
