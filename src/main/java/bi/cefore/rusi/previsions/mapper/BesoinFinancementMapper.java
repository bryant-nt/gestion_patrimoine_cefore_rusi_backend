// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.BesoinFinancementRequest;
import bi.cefore.rusi.previsions.dto.response.BesoinFinancementResponse;
import bi.cefore.rusi.previsions.entity.BesoinFinancement;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour besoins financement.
 */
@Component
public class BesoinFinancementMapper implements EntityMapper<BesoinFinancement, BesoinFinancementRequest, BesoinFinancementResponse> {

    @Override
    public BesoinFinancement toEntity(BesoinFinancementRequest req) {
        BesoinFinancement e = new BesoinFinancement();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
        }
        if (req.getReference() != null) {
            e.setReference(req.getReference());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getTypeBesoin() != null) {
            e.setTypeBesoin(req.getTypeBesoin());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        if (req.getMontantFinance() != null) {
            e.setMontantFinance(req.getMontantFinance());
        }
        if (req.getMontantRestant() != null) {
            e.setMontantRestant(req.getMontantRestant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDateBesoin() != null) {
            e.setDateBesoin(req.getDateBesoin());
        }
        if (req.getPriorite() != null) {
            e.setPriorite(req.getPriorite());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(BesoinFinancement e, BesoinFinancementRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
        }
        if (req.getReference() != null) {
            e.setReference(req.getReference());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getTypeBesoin() != null) {
            e.setTypeBesoin(req.getTypeBesoin());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        if (req.getMontantFinance() != null) {
            e.setMontantFinance(req.getMontantFinance());
        }
        if (req.getMontantRestant() != null) {
            e.setMontantRestant(req.getMontantRestant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setDateBesoin(req.getDateBesoin());
        if (req.getPriorite() != null) {
            e.setPriorite(req.getPriorite());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public BesoinFinancementResponse toResponse(BesoinFinancement e) {
        BesoinFinancementResponse r = new BesoinFinancementResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setProjetPrevisionId(e.getProjetPrevisionId());
        r.setReference(e.getReference());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setTypeBesoin(e.getTypeBesoin());
        r.setMontantTotal(e.getMontantTotal());
        r.setMontantFinance(e.getMontantFinance());
        r.setMontantRestant(e.getMontantRestant());
        r.setDeviseId(e.getDeviseId());
        r.setDateBesoin(e.getDateBesoin());
        r.setPriorite(e.getPriorite());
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
    public OptionResponse toOption(BesoinFinancement e) {
        return new OptionResponse(e.getId(), e.getReference(), e.getLibelle());
    }

    @Override
    public void applyDefaults(BesoinFinancement e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(BesoinFinancement e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(BesoinFinancement e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "A_FINANCER";
    }

    @Override
    public Long entiteOf(BesoinFinancement e) {
        return e.getEntiteId();
    }
}
