// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.BaremePaieRequest;
import bi.cefore.rusi.paie.dto.response.BaremePaieResponse;
import bi.cefore.rusi.paie.entity.BaremePaie;
import bi.cefore.rusi.paie.mapper.BaremePaieMapper;
import bi.cefore.rusi.paie.repository.BaremePaieRepository;
import bi.cefore.rusi.paie.service.BaremePaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de barèmes paie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class BaremePaieServiceImpl extends AbstractCrudService<BaremePaie, BaremePaieRequest, BaremePaieResponse> implements BaremePaieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("baremes_paie", "paie", "BAREMES_PAIE")
            .entite("entiteId")
            .search("code", "libelle", "typeBareme", "statut")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("typeBareme", FieldType.STRING)
            .field("deviseId", FieldType.LONG)
            .field("dateDebutApplication", FieldType.DATE)
            .field("dateFinApplication", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles()
            .sensible()
            .build();

    public BaremePaieServiceImpl(BaremePaieRepository repository, BaremePaieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
