// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.HistoriqueRemunerationRequest;
import bi.cefore.rusi.paie.dto.response.HistoriqueRemunerationResponse;
import bi.cefore.rusi.paie.entity.HistoriqueRemuneration;
import bi.cefore.rusi.paie.mapper.HistoriqueRemunerationMapper;
import bi.cefore.rusi.paie.repository.HistoriqueRemunerationRepository;
import bi.cefore.rusi.paie.service.HistoriqueRemunerationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de historique rémunérations (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class HistoriqueRemunerationServiceImpl extends AbstractCrudService<HistoriqueRemuneration, HistoriqueRemunerationRequest, HistoriqueRemunerationResponse> implements HistoriqueRemunerationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("historique_remunerations", "paie", "HISTORIQUE_REMUNERATIONS")
            .entite("entiteId")
            .search("referenceDecision")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("contratId", FieldType.LONG)
            .field("ancienSalaireBase", FieldType.DECIMAL)
            .field("nouveauSalaireBase", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("dateEffet", FieldType.DATE)
            .field("motif", FieldType.STRING)
            .field("referenceDecision", FieldType.STRING)
            .field("modifiePar", FieldType.LONG)
            .sensible()
            .build();

    public HistoriqueRemunerationServiceImpl(HistoriqueRemunerationRepository repository, HistoriqueRemunerationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
