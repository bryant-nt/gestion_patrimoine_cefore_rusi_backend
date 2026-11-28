// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.PeriodeApplicationPaieRequest;
import bi.cefore.rusi.paie.dto.response.PeriodeApplicationPaieResponse;
import bi.cefore.rusi.paie.entity.PeriodeApplicationPaie;
import bi.cefore.rusi.paie.mapper.PeriodeApplicationPaieMapper;
import bi.cefore.rusi.paie.repository.PeriodeApplicationPaieRepository;
import bi.cefore.rusi.paie.service.PeriodeApplicationPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de périodes application paie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PeriodeApplicationPaieServiceImpl extends AbstractCrudService<PeriodeApplicationPaie, PeriodeApplicationPaieRequest, PeriodeApplicationPaieResponse> implements PeriodeApplicationPaieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("periodes_application_paie", "paie", "PERIODES_APPLICATION_PAIE")
            .entite("entiteId")
            .search("typeParametre")
            .field("entiteId", FieldType.LONG)
            .field("typeParametre", FieldType.STRING)
            .field("parametreId", FieldType.LONG)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("commentaire", FieldType.STRING)
            .field("creePar", FieldType.LONG)
            .sensible()
            .build();

    public PeriodeApplicationPaieServiceImpl(PeriodeApplicationPaieRepository repository, PeriodeApplicationPaieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
