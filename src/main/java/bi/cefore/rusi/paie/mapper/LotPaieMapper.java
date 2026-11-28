// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.LotPaieRequest;
import bi.cefore.rusi.paie.dto.response.LotPaieResponse;
import bi.cefore.rusi.paie.entity.LotPaie;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour lots paie.
 */
@Component
public class LotPaieMapper implements EntityMapper<LotPaie, LotPaieRequest, LotPaieResponse> {

    @Override
    public LotPaie toEntity(LotPaieRequest req) {
        LotPaie e = new LotPaie();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getPeriodePaieId() != null) {
            e.setPeriodePaieId(req.getPeriodePaieId());
        }
        if (req.getNumeroLot() != null) {
            e.setNumeroLot(req.getNumeroLot());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeLot() != null) {
            e.setTypeLot(req.getTypeLot());
        }
        if (req.getNombreEmployes() != null) {
            e.setNombreEmployes(req.getNombreEmployes());
        }
        if (req.getTotalBrut() != null) {
            e.setTotalBrut(req.getTotalBrut());
        }
        if (req.getTotalRetenues() != null) {
            e.setTotalRetenues(req.getTotalRetenues());
        }
        if (req.getTotalNet() != null) {
            e.setTotalNet(req.getTotalNet());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        return e;
    }

    @Override
    public void updateEntity(LotPaie e, LotPaieRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getPeriodePaieId() != null) {
            e.setPeriodePaieId(req.getPeriodePaieId());
        }
        if (req.getNumeroLot() != null) {
            e.setNumeroLot(req.getNumeroLot());
        }
        e.setLibelle(req.getLibelle());
        if (req.getTypeLot() != null) {
            e.setTypeLot(req.getTypeLot());
        }
        if (req.getNombreEmployes() != null) {
            e.setNombreEmployes(req.getNombreEmployes());
        }
        if (req.getTotalBrut() != null) {
            e.setTotalBrut(req.getTotalBrut());
        }
        if (req.getTotalRetenues() != null) {
            e.setTotalRetenues(req.getTotalRetenues());
        }
        if (req.getTotalNet() != null) {
            e.setTotalNet(req.getTotalNet());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setCreePar(req.getCreePar());
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
    }

    @Override
    public LotPaieResponse toResponse(LotPaie e) {
        LotPaieResponse r = new LotPaieResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setPeriodePaieId(e.getPeriodePaieId());
        r.setNumeroLot(e.getNumeroLot());
        r.setLibelle(e.getLibelle());
        r.setTypeLot(e.getTypeLot());
        r.setNombreEmployes(e.getNombreEmployes());
        r.setTotalBrut(e.getTotalBrut());
        r.setTotalRetenues(e.getTotalRetenues());
        r.setTotalNet(e.getTotalNet());
        r.setDeviseId(e.getDeviseId());
        r.setStatut(e.getStatut());
        r.setCreePar(e.getCreePar());
        r.setValidePar(e.getValidePar());
        r.setDateValidation(e.getDateValidation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(LotPaie e) {
        return new OptionResponse(e.getId(), e.getNumeroLot(), e.getLibelle());
    }

    @Override
    public void applyDefaults(LotPaie e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
        if (e.getNumeroLot() == null || e.getNumeroLot().isBlank()) {
            e.setNumeroLot(ctx.prochainNumero("lots_paie"));
        }
    }

    @Override
    public String statutOf(LotPaie e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(LotPaie e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(LotPaie e) {
        return e.getEntiteId();
    }
}
