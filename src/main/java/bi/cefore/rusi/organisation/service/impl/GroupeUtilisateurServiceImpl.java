// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.GroupeUtilisateurRequest;
import bi.cefore.rusi.organisation.dto.response.GroupeUtilisateurResponse;
import bi.cefore.rusi.organisation.entity.GroupeUtilisateur;
import bi.cefore.rusi.organisation.mapper.GroupeUtilisateurMapper;
import bi.cefore.rusi.organisation.repository.GroupeUtilisateurRepository;
import bi.cefore.rusi.organisation.service.GroupeUtilisateurService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de groupes utilisateurs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class GroupeUtilisateurServiceImpl extends AbstractCrudService<GroupeUtilisateur, GroupeUtilisateurRequest, GroupeUtilisateurResponse> implements GroupeUtilisateurService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("groupes_utilisateurs", "organisation", "GROUPES_UTILISATEURS")
            .entite("entiteId")
            .search("code", "nom", "statut")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("nom", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("responsableId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles()
            .build();

    public GroupeUtilisateurServiceImpl(GroupeUtilisateurRepository repository, GroupeUtilisateurMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
