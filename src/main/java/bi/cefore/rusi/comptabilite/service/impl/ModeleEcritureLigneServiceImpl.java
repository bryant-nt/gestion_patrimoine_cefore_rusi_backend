// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.ModeleEcritureLigneRequest;
import bi.cefore.rusi.comptabilite.dto.response.ModeleEcritureLigneResponse;
import bi.cefore.rusi.comptabilite.entity.ModeleEcritureLigne;
import bi.cefore.rusi.comptabilite.mapper.ModeleEcritureLigneMapper;
import bi.cefore.rusi.comptabilite.repository.ModeleEcritureLigneRepository;
import bi.cefore.rusi.comptabilite.service.ModeleEcritureLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de modèles écritures lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ModeleEcritureLigneServiceImpl extends AbstractCrudService<ModeleEcritureLigne, ModeleEcritureLigneRequest, ModeleEcritureLigneResponse> implements ModeleEcritureLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("modeles_ecritures_lignes", "comptabilite", "MODELES_ECRITURES_LIGNES")
            .search("sens", "formuleMontant", "libelle")
            .field("modeleEcritureId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("sens", FieldType.STRING)
            .field("formuleMontant", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("ordreLigne", FieldType.INTEGER)
            .build();

    public ModeleEcritureLigneServiceImpl(ModeleEcritureLigneRepository repository, ModeleEcritureLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
