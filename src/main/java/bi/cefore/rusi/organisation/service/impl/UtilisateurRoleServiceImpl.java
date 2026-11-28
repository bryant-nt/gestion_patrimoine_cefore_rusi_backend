// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.UtilisateurRoleRequest;
import bi.cefore.rusi.organisation.dto.response.UtilisateurRoleResponse;
import bi.cefore.rusi.organisation.entity.UtilisateurRole;
import bi.cefore.rusi.organisation.mapper.UtilisateurRoleMapper;
import bi.cefore.rusi.organisation.repository.UtilisateurRoleRepository;
import bi.cefore.rusi.organisation.service.UtilisateurRoleService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de utilisateur roles (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class UtilisateurRoleServiceImpl extends AbstractCrudService<UtilisateurRole, UtilisateurRoleRequest, UtilisateurRoleResponse> implements UtilisateurRoleService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("utilisateur_roles", "organisation", "UTILISATEUR_ROLES")
            .entite("entiteId")
            .field("utilisateurId", FieldType.LONG)
            .field("roleId", FieldType.LONG)
            .field("entiteId", FieldType.LONG)
            .field("dateDebut", FieldType.DATETIME)
            .field("dateFin", FieldType.DATETIME)
            .field("attribuePar", FieldType.LONG)
            .build();

    public UtilisateurRoleServiceImpl(UtilisateurRoleRepository repository, UtilisateurRoleMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
