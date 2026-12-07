package net.zoungrana.beneficiaryservice.mcp;

import net.zoungrana.beneficiaryservice.query.BeneficiaryRepository;
import net.zoungrana.beneficiaryservice.query.BeneficiaryProjection;
import net.zoungrana.beneficiaryservice.query.BeneficiaryView;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class BeneficiaryMcpTools {
    private final BeneficiaryRepository repository;

    public BeneficiaryMcpTools(BeneficiaryRepository repository) {
        this.repository = repository;
    }

    @McpTool(name = "list_beneficiaries", description = "Liste les bénéficiaires enregistrés. Les RIB sont masqués.")
    public List<BeneficiaryToolView> listBeneficiaries() {
        return repository.findAll().stream()
                .map(BeneficiaryProjection::toView)
                .map(BeneficiaryMcpTools::toToolView)
                .toList();
    }

    @McpTool(name = "get_beneficiary_by_id", description = "Recherche un bénéficiaire par son identifiant. Le RIB est masqué.")
    public BeneficiaryToolView getBeneficiaryById(
            @McpToolParam(description = "Identifiant du bénéficiaire", required = true) String beneficiaryId) {
        return repository.findById(beneficiaryId)
                .map(BeneficiaryProjection::toView)
                .map(BeneficiaryMcpTools::toToolView)
                .orElseThrow(() -> new IllegalArgumentException("Bénéficiaire introuvable : " + beneficiaryId));
    }

    private static BeneficiaryToolView toToolView(BeneficiaryView view) {
        return new BeneficiaryToolView(view.getBeneficiaryId(), view.getFirstName(), view.getLastName(),
                mask(view.getRib()), view.getPersonType() == null ? null : view.getPersonType().name());
    }

    private static String mask(String rib) {
        if (rib == null || rib.length() <= 4) {
            return rib;
        }
        return "*".repeat(rib.length() - 4) + rib.substring(rib.length() - 4);
    }
}

