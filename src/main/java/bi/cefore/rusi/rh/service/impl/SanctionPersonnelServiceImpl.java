// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.SanctionPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.SanctionPersonnelResponse;
import bi.cefore.rusi.rh.entity.SanctionPersonnel;
import bi.cefore.rusi.rh.mapper.SanctionPersonnelMapper;
import bi.cefore.rusi.rh.repository.SanctionPersonnelRepository;
import bi.cefore.rusi.rh.service.SanctionPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de sanctions personnel (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class SanctionPersonnelServiceImpl extends AbstractCrudService<SanctionPersonnel, SanctionPersonnelRequest, SanctionPersonnelResponse> implements SanctionPersonnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("sanctions_personnel", "rh", "SANCTIONS_PERSONNEL")
            .entite("entiteId")
            .search("referenceSanction", "typeSanction", "autoriteDecision", "documentDecision", "statut")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("referenceSanction", FieldType.STRING)
            .field("typeSanction", FieldType.STRING)
            .field("dateFaits", FieldType.DATE)
            .field("dateSanction", FieldType.DATE)
            .field("motif", FieldType.STRING)
            .field("dureeJours", FieldType.INTEGER)
            .field("dateDebutEffet", FieldType.DATE)
            .field("dateFinEffet", FieldType.DATE)
            .field("autoriteDecision", FieldType.STRING)
            .field("documentDecision", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("enregistrePar", FieldType.LONG)
            .field("approuvePar", FieldType.LONG)
            .statutsVerrouilles("APPROUVEE", "EXECUTEE")
            .sensible()
            .build();

    public SanctionPersonnelServiceImpl(SanctionPersonnelRepository repository, SanctionPersonnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
