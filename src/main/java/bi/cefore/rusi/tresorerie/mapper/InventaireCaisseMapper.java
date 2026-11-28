// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.tresorerie.dto.request.InventaireCaisseRequest;
import bi.cefore.rusi.tresorerie.dto.response.InventaireCaisseResponse;
import bi.cefore.rusi.tresorerie.entity.InventaireCaisse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour inventaires caisses.
 */
@Component
public class InventaireCaisseMapper implements EntityMapper<InventaireCaisse, InventaireCaisseRequest, InventaireCaisseResponse> {

    @Override
    public InventaireCaisse toEntity(InventaireCaisseRequest req) {
        InventaireCaisse e = new InventaireCaisse();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCaisseId() != null) {
            e.setCaisseId(req.getCaisseId());
        }
        if (req.getFermetureCaisseId() != null) {
            e.setFermetureCaisseId(req.getFermetureCaisseId());
        }
        if (req.getDateInventaire() != null) {
            e.setDateInventaire(req.getDateInventaire());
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
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getInventoriePar() != null) {
            e.setInventoriePar(req.getInventoriePar());
        }
        if (req.getControlePar() != null) {
            e.setControlePar(req.getControlePar());
        }
        if (req.getObservations() != null) {
            e.setObservations(req.getObservations());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(InventaireCaisse e, InventaireCaisseRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setCaisseId(req.getCaisseId());
        e.setFermetureCaisseId(req.getFermetureCaisseId());
        if (req.getDateInventaire() != null) {
            e.setDateInventaire(req.getDateInventaire());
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
        e.setDeviseId(req.getDeviseId());
        e.setInventoriePar(req.getInventoriePar());
        e.setControlePar(req.getControlePar());
        e.setObservations(req.getObservations());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public InventaireCaisseResponse toResponse(InventaireCaisse e) {
        InventaireCaisseResponse r = new InventaireCaisseResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCaisseId(e.getCaisseId());
        r.setFermetureCaisseId(e.getFermetureCaisseId());
        r.setDateInventaire(e.getDateInventaire());
        r.setSoldeTheorique(e.getSoldeTheorique());
        r.setSoldePhysique(e.getSoldePhysique());
        r.setEcart(e.getEcart());
        r.setDeviseId(e.getDeviseId());
        r.setInventoriePar(e.getInventoriePar());
        r.setControlePar(e.getControlePar());
        r.setObservations(e.getObservations());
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
    public OptionResponse toOption(InventaireCaisse e) {
        return new OptionResponse(e.getId(), null, e.getObservations());
    }

    @Override
    public void applyDefaults(InventaireCaisse e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateInventaire() == null) {
            e.setDateInventaire(LocalDateTime.now());
        }
        if (e.getInventoriePar() == null) {
            e.setInventoriePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(InventaireCaisse e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(InventaireCaisse e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(InventaireCaisse e) {
        return e.getEntiteId();
    }
}
