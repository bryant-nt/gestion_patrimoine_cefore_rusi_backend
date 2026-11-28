// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.RegleCalculPaieRequest;
import bi.cefore.rusi.paie.dto.response.RegleCalculPaieResponse;
import bi.cefore.rusi.paie.entity.RegleCalculPaie;
import bi.cefore.rusi.paie.mapper.RegleCalculPaieMapper;
import bi.cefore.rusi.paie.repository.RegleCalculPaieRepository;
import bi.cefore.rusi.paie.service.RegleCalculPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de règles calcul paie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RegleCalculPaieServiceImpl extends AbstractCrudService<RegleCalculPaie, RegleCalculPaieRequest, RegleCalculPaieResponse> implements RegleCalculPaieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("regles_calcul_paie", "paie", "REGLES_CALCUL_PAIE")
            .entite("entiteId")
            .search("codeRegle", "libelle", "statut")
            .field("entiteId", FieldType.LONG)
            .field("rubriqueId", FieldType.LONG)
            .field("codeRegle", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("formule", FieldType.STRING)
            .field("conditionsApplication", FieldType.STRING)
            .field("priorite", FieldType.INTEGER)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .field("creePar", FieldType.LONG)
            .statutsVerrouilles()
            .sensible()
            .build();

    public RegleCalculPaieServiceImpl(RegleCalculPaieRepository repository, RegleCalculPaieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
