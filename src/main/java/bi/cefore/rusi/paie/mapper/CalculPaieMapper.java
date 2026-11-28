// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.CalculPaieRequest;
import bi.cefore.rusi.paie.dto.response.CalculPaieResponse;
import bi.cefore.rusi.paie.entity.CalculPaie;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.util.JsonUtils;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour calculs paie.
 */
@Component
public class CalculPaieMapper implements EntityMapper<CalculPaie, CalculPaieRequest, CalculPaieResponse> {

    @Override
    public CalculPaie toEntity(CalculPaieRequest req) {
        CalculPaie e = new CalculPaie();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getLotPaieId() != null) {
            e.setLotPaieId(req.getLotPaieId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getBulletinPaieId() != null) {
            e.setBulletinPaieId(req.getBulletinPaieId());
        }
        if (req.getVersionCalcul() != null) {
            e.setVersionCalcul(req.getVersionCalcul());
        }
        if (req.getDateCalcul() != null) {
            e.setDateCalcul(req.getDateCalcul());
        }
        if (JsonUtils.normaliser(req.getDonneesEntree()) != null) {
            e.setDonneesEntree(JsonUtils.normaliser(req.getDonneesEntree()));
        }
        if (JsonUtils.normaliser(req.getDetailsCalcul()) != null) {
            e.setDetailsCalcul(JsonUtils.normaliser(req.getDetailsCalcul()));
        }
        if (req.getTotalGains() != null) {
            e.setTotalGains(req.getTotalGains());
        }
        if (req.getTotalRetenues() != null) {
            e.setTotalRetenues(req.getTotalRetenues());
        }
        if (req.getNetCalcule() != null) {
            e.setNetCalcule(req.getNetCalcule());
        }
        if (req.getResultat() != null) {
            e.setResultat(req.getResultat());
        }
        if (req.getMessageErreur() != null) {
            e.setMessageErreur(req.getMessageErreur());
        }
        if (req.getCalculePar() != null) {
            e.setCalculePar(req.getCalculePar());
        }
        return e;
    }

    @Override
    public void updateEntity(CalculPaie e, CalculPaieRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getLotPaieId() != null) {
            e.setLotPaieId(req.getLotPaieId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        e.setBulletinPaieId(req.getBulletinPaieId());
        if (req.getVersionCalcul() != null) {
            e.setVersionCalcul(req.getVersionCalcul());
        }
        if (req.getDateCalcul() != null) {
            e.setDateCalcul(req.getDateCalcul());
        }
        e.setDonneesEntree(JsonUtils.normaliser(req.getDonneesEntree()));
        e.setDetailsCalcul(JsonUtils.normaliser(req.getDetailsCalcul()));
        if (req.getTotalGains() != null) {
            e.setTotalGains(req.getTotalGains());
        }
        if (req.getTotalRetenues() != null) {
            e.setTotalRetenues(req.getTotalRetenues());
        }
        if (req.getNetCalcule() != null) {
            e.setNetCalcule(req.getNetCalcule());
        }
        if (req.getResultat() != null) {
            e.setResultat(req.getResultat());
        }
        e.setMessageErreur(req.getMessageErreur());
        e.setCalculePar(req.getCalculePar());
    }

    @Override
    public CalculPaieResponse toResponse(CalculPaie e) {
        CalculPaieResponse r = new CalculPaieResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setLotPaieId(e.getLotPaieId());
        r.setEmployeId(e.getEmployeId());
        r.setBulletinPaieId(e.getBulletinPaieId());
        r.setVersionCalcul(e.getVersionCalcul());
        r.setDateCalcul(e.getDateCalcul());
        r.setDonneesEntree(e.getDonneesEntree());
        r.setDetailsCalcul(e.getDetailsCalcul());
        r.setTotalGains(e.getTotalGains());
        r.setTotalRetenues(e.getTotalRetenues());
        r.setNetCalcule(e.getNetCalcule());
        r.setResultat(e.getResultat());
        r.setMessageErreur(e.getMessageErreur());
        r.setCalculePar(e.getCalculePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(CalculPaie e) {
        return new OptionResponse(e.getId(), null, e.getDonneesEntree());
    }

    @Override
    public void applyDefaults(CalculPaie e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateCalcul() == null) {
            e.setDateCalcul(LocalDateTime.now());
        }
        if (e.getCalculePar() == null) {
            e.setCalculePar(ctx.utilisateurId());
        }
    }

    @Override
    public Long entiteOf(CalculPaie e) {
        return e.getEntiteId();
    }
}
