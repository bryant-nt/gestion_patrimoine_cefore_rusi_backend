// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.JetonRafraichissementRequest;
import bi.cefore.rusi.organisation.dto.response.JetonRafraichissementResponse;
import bi.cefore.rusi.organisation.entity.JetonRafraichissement;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour jetons rafraîchissement.
 */
@Component
public class JetonRafraichissementMapper implements EntityMapper<JetonRafraichissement, JetonRafraichissementRequest, JetonRafraichissementResponse> {

    @Override
    public JetonRafraichissement toEntity(JetonRafraichissementRequest req) {
        JetonRafraichissement e = new JetonRafraichissement();
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getSessionUtilisateurId() != null) {
            e.setSessionUtilisateurId(req.getSessionUtilisateurId());
        }
        if (req.getDateCreation() != null) {
            e.setDateCreation(req.getDateCreation());
        }
        if (req.getDateExpiration() != null) {
            e.setDateExpiration(req.getDateExpiration());
        }
        if (req.getDateRevocation() != null) {
            e.setDateRevocation(req.getDateRevocation());
        }
        if (req.getRemplaceParId() != null) {
            e.setRemplaceParId(req.getRemplaceParId());
        }
        if (req.getAdresseIp() != null) {
            e.setAdresseIp(req.getAdresseIp());
        }
        return e;
    }

    @Override
    public void updateEntity(JetonRafraichissement e, JetonRafraichissementRequest req) {
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getSessionUtilisateurId() != null) {
            e.setSessionUtilisateurId(req.getSessionUtilisateurId());
        }
        if (req.getDateCreation() != null) {
            e.setDateCreation(req.getDateCreation());
        }
        if (req.getDateExpiration() != null) {
            e.setDateExpiration(req.getDateExpiration());
        }
        e.setDateRevocation(req.getDateRevocation());
        e.setRemplaceParId(req.getRemplaceParId());
        e.setAdresseIp(req.getAdresseIp());
    }

    @Override
    public JetonRafraichissementResponse toResponse(JetonRafraichissement e) {
        JetonRafraichissementResponse r = new JetonRafraichissementResponse();
        r.setId(e.getId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setSessionUtilisateurId(e.getSessionUtilisateurId());
        r.setDateCreation(e.getDateCreation());
        r.setDateExpiration(e.getDateExpiration());
        r.setDateRevocation(e.getDateRevocation());
        r.setRemplaceParId(e.getRemplaceParId());
        r.setAdresseIp(e.getAdresseIp());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(JetonRafraichissement e) {
        return new OptionResponse(e.getId(), null, e.getJetonHash());
    }

    @Override
    public void applyDefaults(JetonRafraichissement e, AutoFillContext ctx) {
        if (e.getDateCreation() == null) {
            e.setDateCreation(LocalDateTime.now());
        }
        if (e.getDateExpiration() == null) {
            e.setDateExpiration(LocalDateTime.now());
        }
    }
}
