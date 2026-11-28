// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.ModeCalculPaieRequest;
import bi.cefore.rusi.paie.dto.response.ModeCalculPaieResponse;
import bi.cefore.rusi.paie.entity.ModeCalculPaie;
import bi.cefore.rusi.paie.mapper.ModeCalculPaieMapper;
import bi.cefore.rusi.paie.repository.ModeCalculPaieRepository;
import bi.cefore.rusi.paie.service.ModeCalculPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de modes calcul paie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ModeCalculPaieServiceImpl extends AbstractCrudService<ModeCalculPaie, ModeCalculPaieRequest, ModeCalculPaieResponse> implements ModeCalculPaieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("modes_calcul_paie", "paie", "MODES_CALCUL_PAIE")
            .entite("entiteId")
            .search("code", "libelle", "typeCalcul")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("typeCalcul", FieldType.STRING)
            .field("parametres", FieldType.STRING)
            .field("estActif", FieldType.BOOLEAN)
            .sensible()
            .build();

    public ModeCalculPaieServiceImpl(ModeCalculPaieRepository repository, ModeCalculPaieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
