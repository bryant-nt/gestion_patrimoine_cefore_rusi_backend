// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.PeriodePaieRequest;
import bi.cefore.rusi.paie.dto.response.PeriodePaieResponse;
import bi.cefore.rusi.paie.entity.PeriodePaie;
import bi.cefore.rusi.paie.mapper.PeriodePaieMapper;
import bi.cefore.rusi.paie.repository.PeriodePaieRepository;
import bi.cefore.rusi.paie.service.PeriodePaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de périodes paie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PeriodePaieServiceImpl extends AbstractCrudService<PeriodePaie, PeriodePaieRequest, PeriodePaieResponse> implements PeriodePaieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("periodes_paie", "paie", "PERIODES_PAIE")
            .entite("entiteId")
            .search("code", "libelle", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("mois", FieldType.INTEGER)
            .field("annee", FieldType.INTEGER)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("dateLimiteSaisie", FieldType.DATE)
            .field("datePaiementPrevue", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .field("ouvertePar", FieldType.LONG)
            .field("clotureePar", FieldType.LONG)
            .field("dateCloture", FieldType.DATETIME)
            .statutsVerrouilles("VALIDEE", "CLOTUREE")
            .sensible()
            .build();

    public PeriodePaieServiceImpl(PeriodePaieRepository repository, PeriodePaieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
