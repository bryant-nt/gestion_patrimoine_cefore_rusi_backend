// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.HistoriquePaieRequest;
import bi.cefore.rusi.paie.dto.response.HistoriquePaieResponse;
import bi.cefore.rusi.paie.entity.HistoriquePaie;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.util.JsonUtils;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour historique paie.
 */
@Component
public class HistoriquePaieMapper implements EntityMapper<HistoriquePaie, HistoriquePaieRequest, HistoriquePaieResponse> {

    @Override
    public HistoriquePaie toEntity(HistoriquePaieRequest req) {
        HistoriquePaie e = new HistoriquePaie();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getPeriodePaieId() != null) {
            e.setPeriodePaieId(req.getPeriodePaieId());
        }
        if (req.getBulletinPaieId() != null) {
            e.setBulletinPaieId(req.getBulletinPaieId());
        }
        if (req.getLotPaieId() != null) {
            e.setLotPaieId(req.getLotPaieId());
        }
        if (req.getTypeOperation() != null) {
            e.setTypeOperation(req.getTypeOperation());
        }
        if (JsonUtils.normaliser(req.getAncienneValeur()) != null) {
            e.setAncienneValeur(JsonUtils.normaliser(req.getAncienneValeur()));
        }
        if (JsonUtils.normaliser(req.getNouvelleValeur()) != null) {
            e.setNouvelleValeur(JsonUtils.normaliser(req.getNouvelleValeur()));
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getAdresseIp() != null) {
            e.setAdresseIp(req.getAdresseIp());
        }
        if (req.getDateOperation() != null) {
            e.setDateOperation(req.getDateOperation());
        }
        return e;
    }

    @Override
    public void updateEntity(HistoriquePaie e, HistoriquePaieRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setEmployeId(req.getEmployeId());
        e.setPeriodePaieId(req.getPeriodePaieId());
        e.setBulletinPaieId(req.getBulletinPaieId());
        e.setLotPaieId(req.getLotPaieId());
        if (req.getTypeOperation() != null) {
            e.setTypeOperation(req.getTypeOperation());
        }
        e.setAncienneValeur(JsonUtils.normaliser(req.getAncienneValeur()));
        e.setNouvelleValeur(JsonUtils.normaliser(req.getNouvelleValeur()));
        e.setMotif(req.getMotif());
        e.setUtilisateurId(req.getUtilisateurId());
        e.setAdresseIp(req.getAdresseIp());
        if (req.getDateOperation() != null) {
            e.setDateOperation(req.getDateOperation());
        }
    }

    @Override
    public HistoriquePaieResponse toResponse(HistoriquePaie e) {
        HistoriquePaieResponse r = new HistoriquePaieResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setPeriodePaieId(e.getPeriodePaieId());
        r.setBulletinPaieId(e.getBulletinPaieId());
        r.setLotPaieId(e.getLotPaieId());
        r.setTypeOperation(e.getTypeOperation());
        r.setAncienneValeur(e.getAncienneValeur());
        r.setNouvelleValeur(e.getNouvelleValeur());
        r.setMotif(e.getMotif());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setAdresseIp(e.getAdresseIp());
        r.setDateOperation(e.getDateOperation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(HistoriquePaie e) {
        return new OptionResponse(e.getId(), null, e.getTypeOperation());
    }

    @Override
    public void applyDefaults(HistoriquePaie e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateOperation() == null) {
            e.setDateOperation(LocalDateTime.now());
        }
    }

    @Override
    public Long entiteOf(HistoriquePaie e) {
        return e.getEntiteId();
    }
}
