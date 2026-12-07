package net.zoungrana.beneficiaryservice.api;

import net.zoungrana.beneficiaryservice.commands.CreateBeneficiaryCommand;
import net.zoungrana.beneficiaryservice.query.BeneficiaryListResponse;
import net.zoungrana.beneficiaryservice.query.BeneficiaryView;
import net.zoungrana.beneficiaryservice.query.GetAllBeneficiariesQuery;
import net.zoungrana.beneficiaryservice.query.GetBeneficiaryByIdQuery;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/beneficiaries")
public class BeneficiaryController {
    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    public BeneficiaryController(CommandGateway commandGateway, QueryGateway queryGateway) {
        this.commandGateway = commandGateway;
        this.queryGateway = queryGateway;
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody CreateBeneficiaryRequest request) {
        String id = UUID.randomUUID().toString();
        commandGateway.sendAndWait(new CreateBeneficiaryCommand(id, request.lastName(),
                request.firstName(), request.rib(), request.personType()));
        return ResponseEntity.created(URI.create("/api/beneficiaries/" + id)).body(id);
    }

    @GetMapping
    public List<BeneficiaryView> findAll() {
        BeneficiaryListResponse response = queryGateway.query(new GetAllBeneficiariesQuery(),
                ResponseTypes.instanceOf(BeneficiaryListResponse.class)).join();
        return response.getBeneficiaries();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BeneficiaryView> findById(@PathVariable String id) {
        BeneficiaryView view = queryGateway.query(new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(BeneficiaryView.class)).join();
        return ResponseEntity.ofNullable(view);
    }
}
