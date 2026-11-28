// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.service.impl;

import bi.cefore.rusi.stocks.dto.request.RequisitionStockRequest;
import bi.cefore.rusi.stocks.dto.response.RequisitionStockResponse;
import bi.cefore.rusi.stocks.entity.RequisitionStock;
import bi.cefore.rusi.stocks.mapper.RequisitionStockMapper;
import bi.cefore.rusi.stocks.repository.RequisitionStockRepository;
import bi.cefore.rusi.stocks.service.RequisitionStockService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de réquisitions stock (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RequisitionStockServiceImpl extends AbstractCrudService<RequisitionStock, RequisitionStockRequest, RequisitionStockResponse> implements RequisitionStockService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("requisitions_stock", "stocks", "REQUISITIONS_STOCK")
            .entite("entiteId")
            .exercice("exerciceBudgetaireId", false)
            .search("numeroRequisition", "priorite", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("entrepotId", FieldType.LONG)
            .field("serviceId", FieldType.LONG)
            .field("numeroRequisition", FieldType.STRING)
            .field("dateRequisition", FieldType.DATE)
            .field("demandeurId", FieldType.LONG)
            .field("motif", FieldType.STRING)
            .field("priorite", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .field("preparePar", FieldType.LONG)
            .field("datePreparation", FieldType.DATETIME)
            .field("observation", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public RequisitionStockServiceImpl(RequisitionStockRepository repository, RequisitionStockMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
