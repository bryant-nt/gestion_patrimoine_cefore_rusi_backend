// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.service.impl;

import bi.cefore.rusi.exercice.dto.request.HistoriqueClotureRequest;
import bi.cefore.rusi.exercice.dto.response.HistoriqueClotureResponse;
import bi.cefore.rusi.exercice.entity.HistoriqueCloture;
import bi.cefore.rusi.exercice.mapper.HistoriqueClotureMapper;
import bi.cefore.rusi.exercice.repository.HistoriqueClotureRepository;
import bi.cefore.rusi.exercice.service.HistoriqueClotureService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de historique clôtures (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class HistoriqueClotureServiceImpl extends AbstractCrudService<HistoriqueCloture, HistoriqueClotureRequest, HistoriqueClotureResponse> implements HistoriqueClotureService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("historique_clotures", "exercice", "HISTORIQUE_CLOTURES")
            .search("action", "ancienStatut", "nouveauStatut", "adresseIp")
            .field("clotureBudgetaireId", FieldType.LONG)
            .field("clotureComptableId", FieldType.LONG)
            .field("utilisateurId", FieldType.LONG)
            .field("action", FieldType.STRING)
            .field("ancienStatut", FieldType.STRING)
            .field("nouveauStatut", FieldType.STRING)
            .field("motif", FieldType.STRING)
            .field("dateAction", FieldType.DATETIME)
            .field("adresseIp", FieldType.STRING)
            .lectureSeule()
            .build();

    public HistoriqueClotureServiceImpl(HistoriqueClotureRepository repository, HistoriqueClotureMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
