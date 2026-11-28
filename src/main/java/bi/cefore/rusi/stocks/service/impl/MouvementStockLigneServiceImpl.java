// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.service.impl;

import bi.cefore.rusi.stocks.dto.request.MouvementStockLigneRequest;
import bi.cefore.rusi.stocks.dto.response.MouvementStockLigneResponse;
import bi.cefore.rusi.stocks.entity.MouvementStockLigne;
import bi.cefore.rusi.stocks.mapper.MouvementStockLigneMapper;
import bi.cefore.rusi.stocks.repository.MouvementStockLigneRepository;
import bi.cefore.rusi.stocks.service.MouvementStockLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de mouvements stock lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class MouvementStockLigneServiceImpl extends AbstractCrudService<MouvementStockLigne, MouvementStockLigneRequest, MouvementStockLigneResponse> implements MouvementStockLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("mouvements_stock_lignes", "stocks", "MOUVEMENTS_STOCK_LIGNES")
            .field("mouvementStockId", FieldType.LONG)
            .field("articleId", FieldType.LONG)
            .field("emplacementSourceId", FieldType.LONG)
            .field("emplacementDestinationId", FieldType.LONG)
            .field("lotStockId", FieldType.LONG)
            .field("quantite", FieldType.DECIMAL)
            .field("uniteMesureId", FieldType.LONG)
            .field("coutUnitaire", FieldType.DECIMAL)
            .field("montantTotal", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("observation", FieldType.STRING)
            .build();

    public MouvementStockLigneServiceImpl(MouvementStockLigneRepository repository, MouvementStockLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
