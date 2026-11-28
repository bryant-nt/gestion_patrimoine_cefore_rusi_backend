// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.service.impl;

import bi.cefore.rusi.stocks.dto.request.SeuilStockRequest;
import bi.cefore.rusi.stocks.dto.response.SeuilStockResponse;
import bi.cefore.rusi.stocks.entity.SeuilStock;
import bi.cefore.rusi.stocks.mapper.SeuilStockMapper;
import bi.cefore.rusi.stocks.repository.SeuilStockRepository;
import bi.cefore.rusi.stocks.service.SeuilStockService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de seuils stock (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class SeuilStockServiceImpl extends AbstractCrudService<SeuilStock, SeuilStockRequest, SeuilStockResponse> implements SeuilStockService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("seuils_stock", "stocks", "SEUILS_STOCK")
            .entite("entiteId")
            .field("entiteId", FieldType.LONG)
            .field("articleId", FieldType.LONG)
            .field("entrepotId", FieldType.LONG)
            .field("quantiteMinimale", FieldType.DECIMAL)
            .field("quantiteMaximale", FieldType.DECIMAL)
            .field("stockSecurite", FieldType.DECIMAL)
            .field("pointCommande", FieldType.DECIMAL)
            .field("quantiteReapprovisionnement", FieldType.DECIMAL)
            .field("delaiApprovisionnement", FieldType.INTEGER)
            .field("estActif", FieldType.BOOLEAN)
            .build();

    public SeuilStockServiceImpl(SeuilStockRepository repository, SeuilStockMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
