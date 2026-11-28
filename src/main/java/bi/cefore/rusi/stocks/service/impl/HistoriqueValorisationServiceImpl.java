// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.service.impl;

import bi.cefore.rusi.stocks.dto.request.HistoriqueValorisationRequest;
import bi.cefore.rusi.stocks.dto.response.HistoriqueValorisationResponse;
import bi.cefore.rusi.stocks.entity.HistoriqueValorisation;
import bi.cefore.rusi.stocks.mapper.HistoriqueValorisationMapper;
import bi.cefore.rusi.stocks.repository.HistoriqueValorisationRepository;
import bi.cefore.rusi.stocks.service.HistoriqueValorisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de historique valorisation (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class HistoriqueValorisationServiceImpl extends AbstractCrudService<HistoriqueValorisation, HistoriqueValorisationRequest, HistoriqueValorisationResponse> implements HistoriqueValorisationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("historique_valorisation", "stocks", "HISTORIQUE_VALORISATION")
            .entite("entiteId")
            .exercice("exerciceComptableId", true)
            .search("referenceOperation")
            .field("entiteId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("articleId", FieldType.LONG)
            .field("entrepotId", FieldType.LONG)
            .field("methodeValorisationId", FieldType.LONG)
            .field("dateValorisation", FieldType.DATETIME)
            .field("quantiteStock", FieldType.DECIMAL)
            .field("coutUnitaire", FieldType.DECIMAL)
            .field("valeurTotale", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("referenceOperation", FieldType.STRING)
            .field("calculePar", FieldType.LONG)
            .field("observation", FieldType.STRING)
            .lectureSeule()
            .build();

    public HistoriqueValorisationServiceImpl(HistoriqueValorisationRepository repository, HistoriqueValorisationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
