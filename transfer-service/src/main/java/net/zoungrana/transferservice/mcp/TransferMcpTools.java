package net.zoungrana.transferservice.mcp;

import net.zoungrana.transferservice.query.TransferRepository;
import net.zoungrana.transferservice.query.TransferProjection;
import net.zoungrana.transferservice.query.TransferView;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class TransferMcpTools {
    private final TransferRepository repository;

    public TransferMcpTools(TransferRepository repository) {
        this.repository = repository;
    }

    @McpTool(name = "list_transfers", description = "Liste les virements et leur état. Les RIB source sont masqués.")
    public List<TransferToolView> listTransfers() {
        return repository.findAll().stream()
                .map(TransferProjection::toView)
                .map(TransferMcpTools::toToolView)
                .toList();
    }

    @McpTool(name = "get_transfer_by_id", description = "Recherche un virement par son identifiant. Le RIB source est masqué.")
    public TransferToolView getTransferById(
            @McpToolParam(description = "Identifiant du virement", required = true) String transferId) {
        return repository.findById(transferId)
                .map(TransferProjection::toView)
                .map(TransferMcpTools::toToolView)
                .orElseThrow(() -> new IllegalArgumentException("Virement introuvable : " + transferId));
    }

    private static TransferToolView toToolView(TransferView view) {
        return new TransferToolView(view.getTransferId(), view.getBeneficiaryId(),
                mask(view.getSourceAccountRib()), view.getAmount(), view.getDescription(),
                view.getDate(), view.getType() == null ? null : view.getType().name(),
                view.getStatus() == null ? null : view.getStatus().name());
    }

    private static String mask(String rib) {
        if (rib == null || rib.length() <= 4) {
            return rib;
        }
        return "*".repeat(rib.length() - 4) + rib.substring(rib.length() - 4);
    }
}

