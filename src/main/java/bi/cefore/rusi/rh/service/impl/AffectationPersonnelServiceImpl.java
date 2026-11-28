// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.AffectationPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.AffectationPersonnelResponse;
import bi.cefore.rusi.rh.entity.AffectationPersonnel;
import bi.cefore.rusi.rh.mapper.AffectationPersonnelMapper;
import bi.cefore.rusi.rh.repository.AffectationPersonnelRepository;
import bi.cefore.rusi.rh.service.AffectationPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de affectations personnel (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class AffectationPersonnelServiceImpl extends AbstractCrudService<AffectationPersonnel, AffectationPersonnelRequest, AffectationPersonnelResponse> implements AffectationPersonnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("affectations_personnel", "rh", "AFFECTATIONS_PERSONNEL")
            .entite("entiteId")
            .search("typeAffectation", "statut", "decisionReference", "documentDecision")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("serviceId", FieldType.LONG)
            .field("posteId", FieldType.LONG)
            .field("fonctionPersonnelId", FieldType.LONG)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("typeAffectation", FieldType.STRING)
            .field("motif", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("decisionReference", FieldType.STRING)
            .field("documentDecision", FieldType.STRING)
            .field("affectePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .statutsVerrouilles("TERMINEE")
            .sensible()
            .build();

    public AffectationPersonnelServiceImpl(AffectationPersonnelRepository repository, AffectationPersonnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
