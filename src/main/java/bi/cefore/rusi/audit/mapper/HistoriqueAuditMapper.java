// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.audit.mapper;

import bi.cefore.rusi.audit.dto.request.HistoriqueAuditRequest;
import bi.cefore.rusi.audit.dto.response.HistoriqueAuditResponse;
import bi.cefore.rusi.audit.entity.HistoriqueAudit;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.util.JsonUtils;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour historique audit.
 */
@Component
public class HistoriqueAuditMapper implements EntityMapper<HistoriqueAudit, HistoriqueAuditRequest, HistoriqueAuditResponse> {

    @Override
    public HistoriqueAudit toEntity(HistoriqueAuditRequest req) {
        HistoriqueAudit e = new HistoriqueAudit();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getSessionId() != null) {
            e.setSessionId(req.getSessionId());
        }
        if (req.getModule() != null) {
            e.setModule(req.getModule());
        }
        if (req.getTableConcernee() != null) {
            e.setTableConcernee(req.getTableConcernee());
        }
        if (req.getEnregistrementId() != null) {
            e.setEnregistrementId(req.getEnregistrementId());
        }
        if (req.getAction() != null) {
            e.setAction(req.getAction());
        }
        if (JsonUtils.normaliser(req.getAncienneValeur()) != null) {
            e.setAncienneValeur(JsonUtils.normaliser(req.getAncienneValeur()));
        }
        if (JsonUtils.normaliser(req.getNouvelleValeur()) != null) {
            e.setNouvelleValeur(JsonUtils.normaliser(req.getNouvelleValeur()));
        }
        if (req.getDescriptionAction() != null) {
            e.setDescriptionAction(req.getDescriptionAction());
        }
        if (req.getAdresseIp() != null) {
            e.setAdresseIp(req.getAdresseIp());
        }
        if (req.getUserAgent() != null) {
            e.setUserAgent(req.getUserAgent());
        }
        if (req.getIdentifiantCorrelation() != null) {
            e.setIdentifiantCorrelation(req.getIdentifiantCorrelation());
        }
        if (req.getDateAction() != null) {
            e.setDateAction(req.getDateAction());
        }
        return e;
    }

    @Override
    public void updateEntity(HistoriqueAudit e, HistoriqueAuditRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setUtilisateurId(req.getUtilisateurId());
        e.setSessionId(req.getSessionId());
        if (req.getModule() != null) {
            e.setModule(req.getModule());
        }
        if (req.getTableConcernee() != null) {
            e.setTableConcernee(req.getTableConcernee());
        }
        e.setEnregistrementId(req.getEnregistrementId());
        if (req.getAction() != null) {
            e.setAction(req.getAction());
        }
        e.setAncienneValeur(JsonUtils.normaliser(req.getAncienneValeur()));
        e.setNouvelleValeur(JsonUtils.normaliser(req.getNouvelleValeur()));
        e.setDescriptionAction(req.getDescriptionAction());
        e.setAdresseIp(req.getAdresseIp());
        e.setUserAgent(req.getUserAgent());
        e.setIdentifiantCorrelation(req.getIdentifiantCorrelation());
        if (req.getDateAction() != null) {
            e.setDateAction(req.getDateAction());
        }
    }

    @Override
    public HistoriqueAuditResponse toResponse(HistoriqueAudit e) {
        HistoriqueAuditResponse r = new HistoriqueAuditResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setSessionId(e.getSessionId());
        r.setModule(e.getModule());
        r.setTableConcernee(e.getTableConcernee());
        r.setEnregistrementId(e.getEnregistrementId());
        r.setAction(e.getAction());
        r.setAncienneValeur(e.getAncienneValeur());
        r.setNouvelleValeur(e.getNouvelleValeur());
        r.setDescriptionAction(e.getDescriptionAction());
        r.setAdresseIp(e.getAdresseIp());
        r.setUserAgent(e.getUserAgent());
        r.setIdentifiantCorrelation(e.getIdentifiantCorrelation());
        r.setDateAction(e.getDateAction());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(HistoriqueAudit e) {
        return new OptionResponse(e.getId(), null, e.getSessionId());
    }

    @Override
    public void applyDefaults(HistoriqueAudit e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateAction() == null) {
            e.setDateAction(LocalDateTime.now());
        }
    }

    @Override
    public Long entiteOf(HistoriqueAudit e) {
        return e.getEntiteId();
    }
}
