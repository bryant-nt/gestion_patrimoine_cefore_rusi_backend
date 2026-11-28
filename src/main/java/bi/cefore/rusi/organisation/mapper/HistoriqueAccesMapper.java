// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.HistoriqueAccesRequest;
import bi.cefore.rusi.organisation.dto.response.HistoriqueAccesResponse;
import bi.cefore.rusi.organisation.entity.HistoriqueAcces;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour historique accès.
 */
@Component
public class HistoriqueAccesMapper implements EntityMapper<HistoriqueAcces, HistoriqueAccesRequest, HistoriqueAccesResponse> {

    @Override
    public HistoriqueAcces toEntity(HistoriqueAccesRequest req) {
        HistoriqueAcces e = new HistoriqueAcces();
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getSessionUtilisateurId() != null) {
            e.setSessionUtilisateurId(req.getSessionUtilisateurId());
        }
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getTypeEvenement() != null) {
            e.setTypeEvenement(req.getTypeEvenement());
        }
        if (req.getAdresseIp() != null) {
            e.setAdresseIp(req.getAdresseIp());
        }
        if (req.getUserAgent() != null) {
            e.setUserAgent(req.getUserAgent());
        }
        if (req.getDateEvenement() != null) {
            e.setDateEvenement(req.getDateEvenement());
        }
        if (req.getResultat() != null) {
            e.setResultat(req.getResultat());
        }
        if (req.getDetails() != null) {
            e.setDetails(req.getDetails());
        }
        return e;
    }

    @Override
    public void updateEntity(HistoriqueAcces e, HistoriqueAccesRequest req) {
        e.setUtilisateurId(req.getUtilisateurId());
        e.setSessionUtilisateurId(req.getSessionUtilisateurId());
        e.setEntiteId(req.getEntiteId());
        if (req.getTypeEvenement() != null) {
            e.setTypeEvenement(req.getTypeEvenement());
        }
        e.setAdresseIp(req.getAdresseIp());
        e.setUserAgent(req.getUserAgent());
        if (req.getDateEvenement() != null) {
            e.setDateEvenement(req.getDateEvenement());
        }
        if (req.getResultat() != null) {
            e.setResultat(req.getResultat());
        }
        e.setDetails(req.getDetails());
    }

    @Override
    public HistoriqueAccesResponse toResponse(HistoriqueAcces e) {
        HistoriqueAccesResponse r = new HistoriqueAccesResponse();
        r.setId(e.getId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setSessionUtilisateurId(e.getSessionUtilisateurId());
        r.setEntiteId(e.getEntiteId());
        r.setTypeEvenement(e.getTypeEvenement());
        r.setAdresseIp(e.getAdresseIp());
        r.setUserAgent(e.getUserAgent());
        r.setDateEvenement(e.getDateEvenement());
        r.setResultat(e.getResultat());
        r.setDetails(e.getDetails());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(HistoriqueAcces e) {
        return new OptionResponse(e.getId(), null, e.getTypeEvenement());
    }

    @Override
    public void applyDefaults(HistoriqueAcces e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateEvenement() == null) {
            e.setDateEvenement(LocalDateTime.now());
        }
    }

    @Override
    public Long entiteOf(HistoriqueAcces e) {
        return e.getEntiteId();
    }
}
