// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.UtilisateurRequest;
import bi.cefore.rusi.organisation.dto.response.UtilisateurResponse;
import bi.cefore.rusi.organisation.entity.Utilisateur;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour utilisateurs.
 */
@Component
public class UtilisateurMapper implements EntityMapper<Utilisateur, UtilisateurRequest, UtilisateurResponse> {

    @Override
    public Utilisateur toEntity(UtilisateurRequest req) {
        Utilisateur e = new Utilisateur();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getPrenom() != null) {
            e.setPrenom(req.getPrenom());
        }
        if (req.getNomUtilisateur() != null) {
            e.setNomUtilisateur(req.getNomUtilisateur());
        }
        if (req.getEmail() != null) {
            e.setEmail(req.getEmail());
        }
        if (req.getTelephone() != null) {
            e.setTelephone(req.getTelephone());
        }
        if (req.getPhoto() != null) {
            e.setPhoto(req.getPhoto());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getDerniereConnexion() != null) {
            e.setDerniereConnexion(req.getDerniereConnexion());
        }
        if (req.getChangementMotDePasse() != null) {
            e.setChangementMotDePasse(req.getChangementMotDePasse());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getTentativesEchec() != null) {
            e.setTentativesEchec(req.getTentativesEchec());
        }
        if (req.getDateVerrouillage() != null) {
            e.setDateVerrouillage(req.getDateVerrouillage());
        }
        if (req.getMfaActive() != null) {
            e.setMfaActive(req.getMfaActive());
        }
        if (req.getDateChangementMotDePasse() != null) {
            e.setDateChangementMotDePasse(req.getDateChangementMotDePasse());
        }
        if (req.getDateExpirationReinitialisation() != null) {
            e.setDateExpirationReinitialisation(req.getDateExpirationReinitialisation());
        }
        return e;
    }

    @Override
    public void updateEntity(Utilisateur e, UtilisateurRequest req) {
        e.setEntiteId(req.getEntiteId());
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getPrenom() != null) {
            e.setPrenom(req.getPrenom());
        }
        if (req.getNomUtilisateur() != null) {
            e.setNomUtilisateur(req.getNomUtilisateur());
        }
        if (req.getEmail() != null) {
            e.setEmail(req.getEmail());
        }
        e.setTelephone(req.getTelephone());
        e.setPhoto(req.getPhoto());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setDerniereConnexion(req.getDerniereConnexion());
        if (req.getChangementMotDePasse() != null) {
            e.setChangementMotDePasse(req.getChangementMotDePasse());
        }
        e.setEmployeId(req.getEmployeId());
        if (req.getTentativesEchec() != null) {
            e.setTentativesEchec(req.getTentativesEchec());
        }
        e.setDateVerrouillage(req.getDateVerrouillage());
        if (req.getMfaActive() != null) {
            e.setMfaActive(req.getMfaActive());
        }
        e.setDateChangementMotDePasse(req.getDateChangementMotDePasse());
        e.setDateExpirationReinitialisation(req.getDateExpirationReinitialisation());
    }

    @Override
    public UtilisateurResponse toResponse(Utilisateur e) {
        UtilisateurResponse r = new UtilisateurResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setNom(e.getNom());
        r.setPrenom(e.getPrenom());
        r.setNomUtilisateur(e.getNomUtilisateur());
        r.setEmail(e.getEmail());
        r.setTelephone(e.getTelephone());
        r.setPhoto(e.getPhoto());
        r.setStatut(e.getStatut());
        r.setDerniereConnexion(e.getDerniereConnexion());
        r.setChangementMotDePasse(e.getChangementMotDePasse());
        r.setEmployeId(e.getEmployeId());
        r.setTentativesEchec(e.getTentativesEchec());
        r.setDateVerrouillage(e.getDateVerrouillage());
        r.setMfaActive(e.getMfaActive());
        r.setDateChangementMotDePasse(e.getDateChangementMotDePasse());
        r.setDateExpirationReinitialisation(e.getDateExpirationReinitialisation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Utilisateur e) {
        return new OptionResponse(e.getId(), null, (e.getPrenom() == null ? "" : e.getPrenom() + " ") + e.getNom());
    }

    @Override
    public void applyDefaults(Utilisateur e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(Utilisateur e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Utilisateur e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(Utilisateur e) {
        return e.getEntiteId();
    }
}
