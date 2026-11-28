// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.HistoriqueAffectationPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.HistoriqueAffectationPersonnelResponse;
import bi.cefore.rusi.rh.entity.HistoriqueAffectationPersonnel;
import bi.cefore.rusi.rh.mapper.HistoriqueAffectationPersonnelMapper;
import bi.cefore.rusi.rh.repository.HistoriqueAffectationPersonnelRepository;
import bi.cefore.rusi.rh.service.HistoriqueAffectationPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de historique affectations personnel (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class HistoriqueAffectationPersonnelServiceImpl extends AbstractCrudService<HistoriqueAffectationPersonnel, HistoriqueAffectationPersonnelRequest, HistoriqueAffectationPersonnelResponse> implements HistoriqueAffectationPersonnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("historique_affectations_personnel", "rh", "HISTORIQUE_AFFECTATIONS_PERSONNEL")
            .entite("entiteId")
            .field("entiteId", FieldType.LONG)
            .field("affectationId", FieldType.LONG)
            .field("ancienServiceId", FieldType.LONG)
            .field("nouveauServiceId", FieldType.LONG)
            .field("ancienPosteId", FieldType.LONG)
            .field("nouveauPosteId", FieldType.LONG)
            .field("dateChangement", FieldType.DATETIME)
            .field("motif", FieldType.STRING)
            .field("modifiePar", FieldType.LONG)
            .lectureSeule()
            .sensible()
            .build();

    public HistoriqueAffectationPersonnelServiceImpl(HistoriqueAffectationPersonnelRepository repository, HistoriqueAffectationPersonnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
