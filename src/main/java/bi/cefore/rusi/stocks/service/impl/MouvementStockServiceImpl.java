// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.service.impl;

import bi.cefore.rusi.stocks.dto.request.MouvementStockRequest;
import bi.cefore.rusi.stocks.dto.response.MouvementStockResponse;
import bi.cefore.rusi.stocks.entity.MouvementStock;
import bi.cefore.rusi.stocks.mapper.MouvementStockMapper;
import bi.cefore.rusi.stocks.repository.MouvementStockRepository;
import bi.cefore.rusi.stocks.service.MouvementStockService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de mouvements stock (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class MouvementStockServiceImpl extends AbstractCrudService<MouvementStock, MouvementStockRequest, MouvementStockResponse> implements MouvementStockService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("mouvements_stock", "stocks", "MOUVEMENTS_STOCK")
            .entite("entiteId")
            .exercice("exerciceComptableId", true)
            .exercice("exerciceBudgetaireId", false)
            .search("numeroMouvement", "typeMouvement", "referenceDocument", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("numeroMouvement", FieldType.STRING)
            .field("typeMouvement", FieldType.STRING)
            .field("dateMouvement", FieldType.DATETIME)
            .field("entrepotSourceId", FieldType.LONG)
            .field("entrepotDestinationId", FieldType.LONG)
            .field("referenceDocument", FieldType.STRING)
            .field("fournisseurId", FieldType.LONG)
            .field("tiersId", FieldType.LONG)
            .field("demandeurId", FieldType.LONG)
            .field("motif", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("preparePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .field("executePar", FieldType.LONG)
            .field("dateExecution", FieldType.DATETIME)
            .field("pieceComptableId", FieldType.LONG)
            .field("observation", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public MouvementStockServiceImpl(MouvementStockRepository repository, MouvementStockMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
