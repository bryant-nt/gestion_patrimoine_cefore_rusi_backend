// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.service.impl;

import bi.cefore.rusi.ventes.dto.request.CatalogueServiceRequest;
import bi.cefore.rusi.ventes.dto.response.CatalogueServiceResponse;
import bi.cefore.rusi.ventes.entity.CatalogueService;
import bi.cefore.rusi.ventes.mapper.CatalogueServiceMapper;
import bi.cefore.rusi.ventes.repository.CatalogueServiceRepository;
import bi.cefore.rusi.ventes.service.CatalogueServiceService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de catalogues services (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CatalogueServiceServiceImpl extends AbstractCrudService<CatalogueService, CatalogueServiceRequest, CatalogueServiceResponse> implements CatalogueServiceService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("catalogues_services", "ventes", "CATALOGUES_SERVICES")
            .entite("entiteId")
            .search("code", "libelle", "categorie")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("categorie", FieldType.STRING)
            .field("prixUnitaire", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("uniteMesureId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("tauxTaxeId", FieldType.LONG)
            .field("estActif", FieldType.BOOLEAN)
            .field("dateDebutValidite", FieldType.DATE)
            .field("dateFinValidite", FieldType.DATE)
            .build();

    public CatalogueServiceServiceImpl(CatalogueServiceRepository repository, CatalogueServiceMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
