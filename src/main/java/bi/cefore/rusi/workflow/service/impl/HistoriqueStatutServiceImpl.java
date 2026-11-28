// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.service.impl;

import bi.cefore.rusi.workflow.dto.request.HistoriqueStatutRequest;
import bi.cefore.rusi.workflow.dto.response.HistoriqueStatutResponse;
import bi.cefore.rusi.workflow.entity.HistoriqueStatut;
import bi.cefore.rusi.workflow.mapper.HistoriqueStatutMapper;
import bi.cefore.rusi.workflow.repository.HistoriqueStatutRepository;
import bi.cefore.rusi.workflow.service.HistoriqueStatutService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de historique statuts (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class HistoriqueStatutServiceImpl extends AbstractCrudService<HistoriqueStatut, HistoriqueStatutRequest, HistoriqueStatutResponse> implements HistoriqueStatutService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("historique_statuts", "workflow", "HISTORIQUE_STATUTS")
            .entite("entiteId")
            .search("moduleSource", "tableSource", "ancienStatut", "nouveauStatut", "adresseIp")
            .field("entiteId", FieldType.LONG)
            .field("moduleSource", FieldType.STRING)
            .field("tableSource", FieldType.STRING)
            .field("enregistrementId", FieldType.LONG)
            .field("ancienStatut", FieldType.STRING)
            .field("nouveauStatut", FieldType.STRING)
            .field("motif", FieldType.STRING)
            .field("modifiePar", FieldType.LONG)
            .field("dateModification", FieldType.DATETIME)
            .field("adresseIp", FieldType.STRING)
            .lectureSeule()
            .build();

    public HistoriqueStatutServiceImpl(HistoriqueStatutRepository repository, HistoriqueStatutMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
