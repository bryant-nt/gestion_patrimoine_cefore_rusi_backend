// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.SessionUtilisateurRequest;
import bi.cefore.rusi.organisation.dto.response.SessionUtilisateurResponse;
import bi.cefore.rusi.organisation.entity.SessionUtilisateur;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour sessions utilisateurs.
 */
@Component
public class SessionUtilisateurMapper implements EntityMapper<SessionUtilisateur, SessionUtilisateurRequest, SessionUtilisateurResponse> {

    @Override
    public SessionUtilisateur toEntity(SessionUtilisateurRequest req) {
        SessionUtilisateur e = new SessionUtilisateur();
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getIdentifiantSession() != null) {
            e.setIdentifiantSession(req.getIdentifiantSession());
        }
        if (req.getAdresseIp() != null) {
            e.setAdresseIp(req.getAdresseIp());
        }
        if (req.getUserAgent() != null) {
            e.setUserAgent(req.getUserAgent());
        }
        if (req.getDateConnexion() != null) {
            e.setDateConnexion(req.getDateConnexion());
        }
        if (req.getDateExpiration() != null) {
            e.setDateExpiration(req.getDateExpiration());
        }
        if (req.getDateDeconnexion() != null) {
            e.setDateDeconnexion(req.getDateDeconnexion());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(SessionUtilisateur e, SessionUtilisateurRequest req) {
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getIdentifiantSession() != null) {
            e.setIdentifiantSession(req.getIdentifiantSession());
        }
        e.setAdresseIp(req.getAdresseIp());
        e.setUserAgent(req.getUserAgent());
        if (req.getDateConnexion() != null) {
            e.setDateConnexion(req.getDateConnexion());
        }
        if (req.getDateExpiration() != null) {
            e.setDateExpiration(req.getDateExpiration());
        }
        e.setDateDeconnexion(req.getDateDeconnexion());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public SessionUtilisateurResponse toResponse(SessionUtilisateur e) {
        SessionUtilisateurResponse r = new SessionUtilisateurResponse();
        r.setId(e.getId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setIdentifiantSession(e.getIdentifiantSession());
        r.setAdresseIp(e.getAdresseIp());
        r.setUserAgent(e.getUserAgent());
        r.setDateConnexion(e.getDateConnexion());
        r.setDateExpiration(e.getDateExpiration());
        r.setDateDeconnexion(e.getDateDeconnexion());
        r.setStatut(e.getStatut());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(SessionUtilisateur e) {
        return new OptionResponse(e.getId(), null, e.getIdentifiantSession());
    }

    @Override
    public void applyDefaults(SessionUtilisateur e, AutoFillContext ctx) {
        if (e.getDateConnexion() == null) {
            e.setDateConnexion(LocalDateTime.now());
        }
        if (e.getDateExpiration() == null) {
            e.setDateExpiration(LocalDateTime.now());
        }
    }

    @Override
    public String statutOf(SessionUtilisateur e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(SessionUtilisateur e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIVE";
    }
}
