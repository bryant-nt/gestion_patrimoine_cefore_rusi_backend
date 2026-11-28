// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.AttributionResponsabiliteRequest;
import bi.cefore.rusi.organisation.dto.response.AttributionResponsabiliteResponse;
import bi.cefore.rusi.organisation.entity.AttributionResponsabilite;
import bi.cefore.rusi.organisation.mapper.AttributionResponsabiliteMapper;
import bi.cefore.rusi.organisation.repository.AttributionResponsabiliteRepository;
import bi.cefore.rusi.organisation.service.AttributionResponsabiliteService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de attributions responsabilités (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class AttributionResponsabiliteServiceImpl extends AbstractCrudService<AttributionResponsabilite, AttributionResponsabiliteRequest, AttributionResponsabiliteResponse> implements AttributionResponsabiliteService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("attributions_responsabilites", "organisation", "ATTRIBUTIONS_RESPONSABILITES")
            .entite("entiteId")
            .search("statut")
            .field("responsabiliteId", FieldType.LONG)
            .field("utilisateurId", FieldType.LONG)
            .field("entiteId", FieldType.LONG)
            .field("serviceId", FieldType.LONG)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("attribuePar", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("TERMINEE")
            .build();

    public AttributionResponsabiliteServiceImpl(AttributionResponsabiliteRepository repository, AttributionResponsabiliteMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
