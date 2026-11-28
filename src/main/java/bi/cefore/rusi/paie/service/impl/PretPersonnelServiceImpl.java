// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.PretPersonnelRequest;
import bi.cefore.rusi.paie.dto.response.PretPersonnelResponse;
import bi.cefore.rusi.paie.entity.PretPersonnel;
import bi.cefore.rusi.paie.mapper.PretPersonnelMapper;
import bi.cefore.rusi.paie.repository.PretPersonnelRepository;
import bi.cefore.rusi.paie.service.PretPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de prêts personnel (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PretPersonnelServiceImpl extends AbstractCrudService<PretPersonnel, PretPersonnelRequest, PretPersonnelResponse> implements PretPersonnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("prets_personnel", "paie", "PRETS_PERSONNEL")
            .entite("entiteId")
            .search("numeroPret", "statut")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("numeroPret", FieldType.STRING)
            .field("dateDemande", FieldType.DATE)
            .field("dateAccord", FieldType.DATE)
            .field("montantDemande", FieldType.DECIMAL)
            .field("montantAccorde", FieldType.DECIMAL)
            .field("tauxInteret", FieldType.DECIMAL)
            .field("montantInterets", FieldType.DECIMAL)
            .field("montantTotal", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("nombreEcheances", FieldType.INTEGER)
            .field("datePremiereEcheance", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .field("approuvePar", FieldType.LONG)
            .statutsVerrouilles("APPROUVE", "SOLDE")
            .sensible()
            .build();

    public PretPersonnelServiceImpl(PretPersonnelRepository repository, PretPersonnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
