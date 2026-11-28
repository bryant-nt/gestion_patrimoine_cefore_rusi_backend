// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.service.impl;

import bi.cefore.rusi.analytique.dto.request.CentreCoutRequest;
import bi.cefore.rusi.analytique.dto.response.CentreCoutResponse;
import bi.cefore.rusi.analytique.entity.CentreCout;
import bi.cefore.rusi.analytique.mapper.CentreCoutMapper;
import bi.cefore.rusi.analytique.repository.CentreCoutRepository;
import bi.cefore.rusi.analytique.service.CentreCoutService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de centres coûts (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CentreCoutServiceImpl extends AbstractCrudService<CentreCout, CentreCoutRequest, CentreCoutResponse> implements CentreCoutService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("centres_couts", "analytique", "CENTRES_COUTS")
            .entite("entiteId")
            .search("code", "libelle")
            .field("entiteId", FieldType.LONG)
            .field("serviceId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("responsableId", FieldType.LONG)
            .field("centreParentId", FieldType.LONG)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("estActif", FieldType.BOOLEAN)
            .build();

    public CentreCoutServiceImpl(CentreCoutRepository repository, CentreCoutMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
