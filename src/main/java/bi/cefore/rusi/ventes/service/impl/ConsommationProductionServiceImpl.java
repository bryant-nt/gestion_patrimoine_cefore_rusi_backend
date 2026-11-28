// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.service.impl;

import bi.cefore.rusi.ventes.dto.request.ConsommationProductionRequest;
import bi.cefore.rusi.ventes.dto.response.ConsommationProductionResponse;
import bi.cefore.rusi.ventes.entity.ConsommationProduction;
import bi.cefore.rusi.ventes.mapper.ConsommationProductionMapper;
import bi.cefore.rusi.ventes.repository.ConsommationProductionRepository;
import bi.cefore.rusi.ventes.service.ConsommationProductionService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de consommations production (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ConsommationProductionServiceImpl extends AbstractCrudService<ConsommationProduction, ConsommationProductionRequest, ConsommationProductionResponse> implements ConsommationProductionService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("consommations_production", "ventes", "CONSOMMATIONS_PRODUCTION")
            .entite("entiteId")
            .field("entiteId", FieldType.LONG)
            .field("ordreProductionId", FieldType.LONG)
            .field("articleId", FieldType.LONG)
            .field("mouvementStockId", FieldType.LONG)
            .field("dateConsommation", FieldType.DATETIME)
            .field("quantitePrevue", FieldType.DECIMAL)
            .field("quantiteConsommee", FieldType.DECIMAL)
            .field("uniteMesureId", FieldType.LONG)
            .field("coutUnitaire", FieldType.DECIMAL)
            .field("coutTotal", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("consommePar", FieldType.LONG)
            .field("observation", FieldType.STRING)
            .build();

    public ConsommationProductionServiceImpl(ConsommationProductionRepository repository, ConsommationProductionMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
