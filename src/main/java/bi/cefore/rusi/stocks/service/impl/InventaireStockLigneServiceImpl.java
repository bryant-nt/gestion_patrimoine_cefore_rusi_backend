// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.service.impl;

import bi.cefore.rusi.stocks.dto.request.InventaireStockLigneRequest;
import bi.cefore.rusi.stocks.dto.response.InventaireStockLigneResponse;
import bi.cefore.rusi.stocks.entity.InventaireStockLigne;
import bi.cefore.rusi.stocks.mapper.InventaireStockLigneMapper;
import bi.cefore.rusi.stocks.repository.InventaireStockLigneRepository;
import bi.cefore.rusi.stocks.service.InventaireStockLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de inventaires stock lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class InventaireStockLigneServiceImpl extends AbstractCrudService<InventaireStockLigne, InventaireStockLigneRequest, InventaireStockLigneResponse> implements InventaireStockLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("inventaires_stock_lignes", "stocks", "INVENTAIRES_STOCK_LIGNES")
            .field("inventaireStockId", FieldType.LONG)
            .field("articleId", FieldType.LONG)
            .field("emplacementId", FieldType.LONG)
            .field("lotStockId", FieldType.LONG)
            .field("quantiteTheorique", FieldType.DECIMAL)
            .field("quantitePhysique", FieldType.DECIMAL)
            .field("ecartQuantite", FieldType.DECIMAL)
            .field("coutUnitaire", FieldType.DECIMAL)
            .field("montantEcart", FieldType.DECIMAL)
            .field("uniteMesureId", FieldType.LONG)
            .field("comptePar", FieldType.LONG)
            .field("observation", FieldType.STRING)
            .build();

    public InventaireStockLigneServiceImpl(InventaireStockLigneRepository repository, InventaireStockLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
