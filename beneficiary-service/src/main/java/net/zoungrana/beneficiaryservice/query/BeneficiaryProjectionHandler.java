package net.zoungrana.beneficiaryservice.query;

import net.zoungrana.beneficiaryservice.events.BeneficiaryCreatedEvent;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class BeneficiaryProjectionHandler {
    private final BeneficiaryRepository repository;

    public BeneficiaryProjectionHandler(BeneficiaryRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {
        repository.save(new BeneficiaryProjection(event.beneficiaryId(), event.lastName(),
                event.firstName(), event.rib(), event.personType()));
    }

    @QueryHandler
    public BeneficiaryListResponse handle(GetAllBeneficiariesQuery query) {
        List<BeneficiaryView> views = repository.findAll().stream()
                .map(BeneficiaryProjection::toView)
                .toList();
        return new BeneficiaryListResponse(views);
    }

    @QueryHandler
    public BeneficiaryView handle(GetBeneficiaryByIdQuery query) {
        return repository.findById(query.getBeneficiaryId())
                .map(BeneficiaryProjection::toView)
                .orElse(null);
    }
}
