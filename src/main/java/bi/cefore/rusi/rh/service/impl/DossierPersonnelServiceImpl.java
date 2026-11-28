// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.DossierPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.DossierPersonnelResponse;
import bi.cefore.rusi.rh.entity.DossierPersonnel;
import bi.cefore.rusi.rh.mapper.DossierPersonnelMapper;
import bi.cefore.rusi.rh.repository.DossierPersonnelRepository;
import bi.cefore.rusi.rh.service.DossierPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de dossiers personnel (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DossierPersonnelServiceImpl extends AbstractCrudService<DossierPersonnel, DossierPersonnelRequest, DossierPersonnelResponse> implements DossierPersonnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("dossiers_personnel", "rh", "DOSSIERS_PERSONNEL")
            .entite("entiteId")
            .search("numeroDossier", "statut", "emplacementPhysique")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("numeroDossier", FieldType.STRING)
            .field("dateOuverture", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .field("emplacementPhysique", FieldType.STRING)
            .field("observations", FieldType.STRING)
            .field("responsableId", FieldType.LONG)
            .statutsVerrouilles("CLOTURE")
            .sensible()
            .build();

    public DossierPersonnelServiceImpl(DossierPersonnelRepository repository, DossierPersonnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
