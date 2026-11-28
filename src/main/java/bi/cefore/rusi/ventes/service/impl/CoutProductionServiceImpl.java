// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.service.impl;

import bi.cefore.rusi.ventes.dto.request.CoutProductionRequest;
import bi.cefore.rusi.ventes.dto.response.CoutProductionResponse;
import bi.cefore.rusi.ventes.entity.CoutProduction;
import bi.cefore.rusi.ventes.mapper.CoutProductionMapper;
import bi.cefore.rusi.ventes.repository.CoutProductionRepository;
import bi.cefore.rusi.ventes.service.CoutProductionService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de coûts production (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CoutProductionServiceImpl extends AbstractCrudService<CoutProduction, CoutProductionRequest, CoutProductionResponse> implements CoutProductionService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("couts_production", "ventes", "COUTS_PRODUCTION")
            .entite("entiteId")
            .search("categorieCout", "libelle", "referenceExterne")
            .field("entiteId", FieldType.LONG)
            .field("ordreProductionId", FieldType.LONG)
            .field("categorieCout", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("dateCout", FieldType.DATE)
            .field("quantite", FieldType.DECIMAL)
            .field("coutUnitaire", FieldType.DECIMAL)
            .field("montant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("pieceComptableId", FieldType.LONG)
            .field("referenceExterne", FieldType.STRING)
            .field("observation", FieldType.STRING)
            .build();

    public CoutProductionServiceImpl(CoutProductionRepository repository, CoutProductionMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
