// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.HistoriqueContratRequest;
import bi.cefore.rusi.rh.dto.response.HistoriqueContratResponse;
import bi.cefore.rusi.rh.entity.HistoriqueContrat;
import bi.cefore.rusi.rh.mapper.HistoriqueContratMapper;
import bi.cefore.rusi.rh.repository.HistoriqueContratRepository;
import bi.cefore.rusi.rh.service.HistoriqueContratService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de historique contrats (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class HistoriqueContratServiceImpl extends AbstractCrudService<HistoriqueContrat, HistoriqueContratRequest, HistoriqueContratResponse> implements HistoriqueContratService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("historique_contrats", "rh", "HISTORIQUE_CONTRATS")
            .entite("entiteId")
            .search("ancienStatut", "nouveauStatut")
            .field("entiteId", FieldType.LONG)
            .field("contratId", FieldType.LONG)
            .field("ancienStatut", FieldType.STRING)
            .field("nouveauStatut", FieldType.STRING)
            .field("ancienneDateFin", FieldType.DATE)
            .field("nouvelleDateFin", FieldType.DATE)
            .field("motif", FieldType.STRING)
            .field("modifiePar", FieldType.LONG)
            .field("dateModification", FieldType.DATETIME)
            .lectureSeule()
            .sensible()
            .build();

    public HistoriqueContratServiceImpl(HistoriqueContratRepository repository, HistoriqueContratMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
