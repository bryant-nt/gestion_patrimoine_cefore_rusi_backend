// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.service.impl;

import bi.cefore.rusi.stocks.dto.request.LotStockRequest;
import bi.cefore.rusi.stocks.dto.response.LotStockResponse;
import bi.cefore.rusi.stocks.entity.LotStock;
import bi.cefore.rusi.stocks.mapper.LotStockMapper;
import bi.cefore.rusi.stocks.repository.LotStockRepository;
import bi.cefore.rusi.stocks.service.LotStockService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de lots stock (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class LotStockServiceImpl extends AbstractCrudService<LotStock, LotStockRequest, LotStockResponse> implements LotStockService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("lots_stock", "stocks", "LOTS_STOCK")
            .entite("entiteId")
            .search("numeroLot", "statut")
            .field("entiteId", FieldType.LONG)
            .field("articleId", FieldType.LONG)
            .field("entrepotId", FieldType.LONG)
            .field("emplacementId", FieldType.LONG)
            .field("numeroLot", FieldType.STRING)
            .field("dateFabrication", FieldType.DATE)
            .field("datePeremption", FieldType.DATE)
            .field("dateReception", FieldType.DATE)
            .field("fournisseurId", FieldType.LONG)
            .field("quantiteInitiale", FieldType.DECIMAL)
            .field("quantiteDisponible", FieldType.DECIMAL)
            .field("coutUnitaire", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("observation", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public LotStockServiceImpl(LotStockRepository repository, LotStockMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
