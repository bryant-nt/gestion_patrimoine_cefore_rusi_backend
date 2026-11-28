// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.service.impl;

import bi.cefore.rusi.stocks.dto.request.RequisitionStockLigneRequest;
import bi.cefore.rusi.stocks.dto.response.RequisitionStockLigneResponse;
import bi.cefore.rusi.stocks.entity.RequisitionStockLigne;
import bi.cefore.rusi.stocks.mapper.RequisitionStockLigneMapper;
import bi.cefore.rusi.stocks.repository.RequisitionStockLigneRepository;
import bi.cefore.rusi.stocks.service.RequisitionStockLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de réquisitions stock lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RequisitionStockLigneServiceImpl extends AbstractCrudService<RequisitionStockLigne, RequisitionStockLigneRequest, RequisitionStockLigneResponse> implements RequisitionStockLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("requisitions_stock_lignes", "stocks", "REQUISITIONS_STOCK_LIGNES")
            .field("requisitionStockId", FieldType.LONG)
            .field("articleId", FieldType.LONG)
            .field("quantiteDemandee", FieldType.DECIMAL)
            .field("quantiteDisponible", FieldType.DECIMAL)
            .field("quantiteAccordee", FieldType.DECIMAL)
            .field("quantiteServie", FieldType.DECIMAL)
            .field("uniteMesureId", FieldType.LONG)
            .field("observation", FieldType.STRING)
            .build();

    public RequisitionStockLigneServiceImpl(RequisitionStockLigneRepository repository, RequisitionStockLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
