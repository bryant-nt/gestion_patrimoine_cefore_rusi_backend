// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.service.impl;

import bi.cefore.rusi.exercice.dto.request.PreferenceUtilisateurRequest;
import bi.cefore.rusi.exercice.dto.response.PreferenceUtilisateurResponse;
import bi.cefore.rusi.exercice.entity.PreferenceUtilisateur;
import bi.cefore.rusi.exercice.mapper.PreferenceUtilisateurMapper;
import bi.cefore.rusi.exercice.repository.PreferenceUtilisateurRepository;
import bi.cefore.rusi.exercice.service.PreferenceUtilisateurService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de préférences utilisateurs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PreferenceUtilisateurServiceImpl extends AbstractCrudService<PreferenceUtilisateur, PreferenceUtilisateurRequest, PreferenceUtilisateurResponse> implements PreferenceUtilisateurService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("preferences_utilisateurs", "exercice", "PREFERENCES_UTILISATEURS")
            .entite("entiteId")
            .search("theme")
            .field("utilisateurId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("entiteId", FieldType.LONG)
            .field("theme", FieldType.STRING)
            .build();

    public PreferenceUtilisateurServiceImpl(PreferenceUtilisateurRepository repository, PreferenceUtilisateurMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
