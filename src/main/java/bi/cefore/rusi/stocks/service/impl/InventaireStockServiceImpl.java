// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.service.impl;

import bi.cefore.rusi.stocks.dto.request.InventaireStockRequest;
import bi.cefore.rusi.stocks.dto.response.InventaireStockResponse;
import bi.cefore.rusi.stocks.entity.InventaireStock;
import bi.cefore.rusi.stocks.mapper.InventaireStockMapper;
import bi.cefore.rusi.stocks.repository.InventaireStockRepository;
import bi.cefore.rusi.stocks.service.InventaireStockService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de inventaires stock (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class InventaireStockServiceImpl extends AbstractCrudService<InventaireStock, InventaireStockRequest, InventaireStockResponse> implements InventaireStockService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("inventaires_stock", "stocks", "INVENTAIRES_STOCK")
            .entite("entiteId")
            .search("numeroInventaire", "typeInventaire", "statut")
            .field("entiteId", FieldType.LONG)
            .field("entrepotId", FieldType.LONG)
            .field("numeroInventaire", FieldType.STRING)
            .field("dateDebut", FieldType.DATETIME)
            .field("dateFin", FieldType.DATETIME)
            .field("typeInventaire", FieldType.STRING)
            .field("dateReferenceStock", FieldType.DATETIME)
            .field("responsableId", FieldType.LONG)
            .field("controleurId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("totalEcartsPositifs", FieldType.DECIMAL)
            .field("totalEcartsNegatifs", FieldType.DECIMAL)
            .field("observation", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public InventaireStockServiceImpl(InventaireStockRepository repository, InventaireStockMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
