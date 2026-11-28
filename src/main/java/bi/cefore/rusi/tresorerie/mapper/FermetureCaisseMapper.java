// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.tresorerie.dto.request.FermetureCaisseRequest;
import bi.cefore.rusi.tresorerie.dto.response.FermetureCaisseResponse;
import bi.cefore.rusi.tresorerie.entity.FermetureCaisse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour fermetures caisses.
 */
@Component
public class FermetureCaisseMapper implements EntityMapper<FermetureCaisse, FermetureCaisseRequest, FermetureCaisseResponse> {

    @Override
    public FermetureCaisse toEntity(FermetureCaisseRequest req) {
        FermetureCaisse e = new FermetureCaisse();
        if (req.getOuvertureCaisseId() != null) {
            e.setOuvertureCaisseId(req.getOuvertureCaisseId());
        }
        if (req.getCaisseId() != null) {
            e.setCaisseId(req.getCaisseId());
        }
        if (req.getDateFermeture() != null) {
            e.setDateFermeture(req.getDateFermeture());
        }
        if (req.getSoldeTheorique() != null) {
            e.setSoldeTheorique(req.getSoldeTheorique());
        }
        if (req.getSoldePhysique() != null) {
            e.setSoldePhysique(req.getSoldePhysique());
        }
        if (req.getEcart() != null) {
            e.setEcart(req.getEcart());
        }
        if (req.getTotalEntrees() != null) {
            e.setTotalEntrees(req.getTotalEntrees());
        }
        if (req.getTotalSorties() != null) {
            e.setTotalSorties(req.getTotalSorties());
        }
        if (req.getFermePar() != null) {
            e.setFermePar(req.getFermePar());
        }
        if (req.getControlePar() != null) {
            e.setControlePar(req.getControlePar());
        }
        if (req.getMotifEcart() != null) {
            e.setMotifEcart(req.getMotifEcart());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(FermetureCaisse e, FermetureCaisseRequest req) {
        e.setOuvertureCaisseId(req.getOuvertureCaisseId());
        e.setCaisseId(req.getCaisseId());
        if (req.getDateFermeture() != null) {
            e.setDateFermeture(req.getDateFermeture());
        }
        if (req.getSoldeTheorique() != null) {
            e.setSoldeTheorique(req.getSoldeTheorique());
        }
        if (req.getSoldePhysique() != null) {
            e.setSoldePhysique(req.getSoldePhysique());
        }
        if (req.getEcart() != null) {
            e.setEcart(req.getEcart());
        }
        if (req.getTotalEntrees() != null) {
            e.setTotalEntrees(req.getTotalEntrees());
        }
        if (req.getTotalSorties() != null) {
            e.setTotalSorties(req.getTotalSorties());
        }
        e.setFermePar(req.getFermePar());
        e.setControlePar(req.getControlePar());
        e.setMotifEcart(req.getMotifEcart());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public FermetureCaisseResponse toResponse(FermetureCaisse e) {
        FermetureCaisseResponse r = new FermetureCaisseResponse();
        r.setId(e.getId());
        r.setOuvertureCaisseId(e.getOuvertureCaisseId());
        r.setCaisseId(e.getCaisseId());
        r.setDateFermeture(e.getDateFermeture());
        r.setSoldeTheorique(e.getSoldeTheorique());
        r.setSoldePhysique(e.getSoldePhysique());
        r.setEcart(e.getEcart());
        r.setTotalEntrees(e.getTotalEntrees());
        r.setTotalSorties(e.getTotalSorties());
        r.setFermePar(e.getFermePar());
        r.setControlePar(e.getControlePar());
        r.setMotifEcart(e.getMotifEcart());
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
    public OptionResponse toOption(FermetureCaisse e) {
        return new OptionResponse(e.getId(), null, e.getMotifEcart());
    }

    @Override
    public void applyDefaults(FermetureCaisse e, AutoFillContext ctx) {
        if (e.getDateFermeture() == null) {
            e.setDateFermeture(LocalDateTime.now());
        }
        if (e.getFermePar() == null) {
            e.setFermePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(FermetureCaisse e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(FermetureCaisse e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
