// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.ModeleEcritureRequest;
import bi.cefore.rusi.comptabilite.dto.response.ModeleEcritureResponse;
import bi.cefore.rusi.comptabilite.entity.ModeleEcriture;
import bi.cefore.rusi.comptabilite.mapper.ModeleEcritureMapper;
import bi.cefore.rusi.comptabilite.repository.ModeleEcritureRepository;
import bi.cefore.rusi.comptabilite.service.ModeleEcritureService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de modèles écritures (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ModeleEcritureServiceImpl extends AbstractCrudService<ModeleEcriture, ModeleEcritureRequest, ModeleEcritureResponse> implements ModeleEcritureService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("modeles_ecritures", "comptabilite", "MODELES_ECRITURES")
            .entite("entiteId")
            .search("code", "libelle", "typeOperation")
            .field("entiteId", FieldType.LONG)
            .field("journalId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("typeOperation", FieldType.STRING)
            .field("estActif", FieldType.BOOLEAN)
            .field("creePar", FieldType.LONG)
            .build();

    public ModeleEcritureServiceImpl(ModeleEcritureRepository repository, ModeleEcritureMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
