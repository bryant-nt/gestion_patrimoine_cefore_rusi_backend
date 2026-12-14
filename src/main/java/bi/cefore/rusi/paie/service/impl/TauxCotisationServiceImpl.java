// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.TauxCotisationRequest;
import bi.cefore.rusi.paie.dto.response.TauxCotisationResponse;
import bi.cefore.rusi.paie.entity.TauxCotisation;
import bi.cefore.rusi.paie.mapper.TauxCotisationMapper;
import bi.cefore.rusi.paie.repository.TauxCotisationRepository;
import bi.cefore.rusi.paie.service.TauxCotisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de taux cotisations (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TauxCotisationServiceImpl extends AbstractCrudService<TauxCotisation, TauxCotisationRequest, TauxCotisationResponse> implements TauxCotisationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("taux_cotisations", "paie", "TAUX_COTISATIONS")
            .entite("entiteId")
            .search("code", "libelle", "baseCalcul")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("organismeId", FieldType.LONG)
            .field("tauxSalarial", FieldType.DECIMAL)
            .field("tauxPatronal", FieldType.DECIMAL)
            .field("baseCalcul", FieldType.STRING)
            .field("plafond", FieldType.DECIMAL)
            .field("rubriquesExclues", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("estActif", FieldType.BOOLEAN)
            .sensible()
            .build();

    public TauxCotisationServiceImpl(TauxCotisationRepository repository, TauxCotisationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
