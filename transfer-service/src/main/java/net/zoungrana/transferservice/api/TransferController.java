package net.zoungrana.transferservice.api;

import net.zoungrana.transferservice.commands.ChangeTransferStatusCommand;
import net.zoungrana.transferservice.commands.CreateTransferCommand;
import net.zoungrana.transferservice.query.GetAllTransfersQuery;
import net.zoungrana.transferservice.query.GetTransferByIdQuery;
import net.zoungrana.transferservice.query.TransferListResponse;
import net.zoungrana.transferservice.query.TransferView;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {
    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    public TransferController(CommandGateway commandGateway, QueryGateway queryGateway) {
        this.commandGateway = commandGateway;
        this.queryGateway = queryGateway;
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody CreateTransferRequest request) {
        String id = UUID.randomUUID().toString();
        Instant transferDate = request.date() == null ? Instant.now() : request.date();
        commandGateway.sendAndWait(new CreateTransferCommand(id, request.beneficiaryId(),
                request.sourceAccountRib(), request.amount(), request.description(),
                transferDate, request.type()));
        return ResponseEntity.created(URI.create("/api/transfers/" + id)).body(id);
    }

    @PutMapping("/{transferId}/status")
    public ResponseEntity<Void> changeStatus(@PathVariable String transferId,
                                             @RequestBody ChangeTransferStatusRequest request) {
        commandGateway.sendAndWait(new ChangeTransferStatusCommand(transferId, request.status()));
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<TransferView> findAll() {
        TransferListResponse response = queryGateway.query(new GetAllTransfersQuery(),
                ResponseTypes.instanceOf(TransferListResponse.class)).join();
        return response.getTransfers();
    }

    @GetMapping("/{transferId}")
    public ResponseEntity<TransferView> findById(@PathVariable String transferId) {
        TransferView transfer = queryGateway.query(new GetTransferByIdQuery(transferId),
                ResponseTypes.instanceOf(TransferView.class)).join();
        return ResponseEntity.ofNullable(transfer);
    }
}
