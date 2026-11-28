// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.UtilisateurRequest;
import bi.cefore.rusi.organisation.dto.response.UtilisateurResponse;
import bi.cefore.rusi.organisation.entity.Utilisateur;
import bi.cefore.rusi.organisation.mapper.UtilisateurMapper;
import bi.cefore.rusi.organisation.repository.UtilisateurRepository;
import bi.cefore.rusi.organisation.service.UtilisateurService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import bi.cefore.rusi.security.password.PasswordService;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de utilisateurs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class UtilisateurServiceImpl extends AbstractCrudService<Utilisateur, UtilisateurRequest, UtilisateurResponse> implements UtilisateurService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("utilisateurs", "organisation", "UTILISATEURS")
            .entite("entiteId")
            .search("nom", "prenom", "nomUtilisateur", "email", "telephone", "photo", "statut")
            .field("entiteId", FieldType.LONG)
            .field("nom", FieldType.STRING)
            .field("prenom", FieldType.STRING)
            .field("nomUtilisateur", FieldType.STRING)
            .field("email", FieldType.STRING)
            .field("telephone", FieldType.STRING)
            .field("motDePasseHash", FieldType.STRING)
            .field("photo", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("derniereConnexion", FieldType.DATETIME)
            .field("changementMotDePasse", FieldType.BOOLEAN)
            .field("employeId", FieldType.LONG)
            .field("tentativesEchec", FieldType.INTEGER)
            .field("dateVerrouillage", FieldType.DATETIME)
            .field("mfaActive", FieldType.BOOLEAN)
            .field("mfaSecret", FieldType.STRING)
            .field("dateChangementMotDePasse", FieldType.DATETIME)
            .field("jetonReinitialisationHash", FieldType.STRING)
            .field("dateExpirationReinitialisation", FieldType.DATETIME)
            .statutGereParLeMetier()
            .statutsVerrouilles()
            .sensible()
            .build();

    private final PasswordService passwordService;

    public UtilisateurServiceImpl(UtilisateurRepository repository, UtilisateurMapper mapper, CrudSupport support, PasswordService passwordService) {
        super(repository, mapper, support, DESCRIPTOR);
        this.passwordService = passwordService;
    }

    @Override
    protected void beforeCreate(Utilisateur entity, UtilisateurRequest request) {
        String mdp = request.getMotDePasse() == null || request.getMotDePasse().isBlank()
                ? passwordService.genererMotDePasseTemporaire() : request.getMotDePasse();
        passwordService.validerPolitique(mdp);
        entity.setMotDePasseHash(passwordService.encoder(mdp));
        entity.setChangementMotDePasse(Boolean.TRUE);
    }

    @Override
    protected void beforeUpdate(Utilisateur entity, UtilisateurRequest request) {
        if (request.getMotDePasse() != null && !request.getMotDePasse().isBlank()) {
            passwordService.validerPolitique(request.getMotDePasse());
            entity.setMotDePasseHash(passwordService.encoder(request.getMotDePasse()));
        }
    }
}
