// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.RetenuePaieRequest;
import bi.cefore.rusi.paie.dto.response.RetenuePaieResponse;
import bi.cefore.rusi.paie.entity.RetenuePaie;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour retenues paie.
 */
@Component
public class RetenuePaieMapper implements EntityMapper<RetenuePaie, RetenuePaieRequest, RetenuePaieResponse> {

    @Override
    public RetenuePaie toEntity(RetenuePaieRequest req) {
        RetenuePaie e = new RetenuePaie();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getBulletinPaieId() != null) {
            e.setBulletinPaieId(req.getBulletinPaieId());
        }
        if (req.getRubriqueId() != null) {
            e.setRubriqueId(req.getRubriqueId());
        }
        if (req.getAvanceSalaireId() != null) {
            e.setAvanceSalaireId(req.getAvanceSalaireId());
        }
        if (req.getRemboursementPretId() != null) {
            e.setRemboursementPretId(req.getRemboursementPretId());
        }
        if (req.getTypeRetenue() != null) {
            e.setTypeRetenue(req.getTypeRetenue());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(RetenuePaie e, RetenuePaieRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getBulletinPaieId() != null) {
            e.setBulletinPaieId(req.getBulletinPaieId());
        }
        if (req.getRubriqueId() != null) {
            e.setRubriqueId(req.getRubriqueId());
        }
        e.setAvanceSalaireId(req.getAvanceSalaireId());
        e.setRemboursementPretId(req.getRemboursementPretId());
        if (req.getTypeRetenue() != null) {
            e.setTypeRetenue(req.getTypeRetenue());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public RetenuePaieResponse toResponse(RetenuePaie e) {
        RetenuePaieResponse r = new RetenuePaieResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setBulletinPaieId(e.getBulletinPaieId());
        r.setRubriqueId(e.getRubriqueId());
        r.setAvanceSalaireId(e.getAvanceSalaireId());
        r.setRemboursementPretId(e.getRemboursementPretId());
        r.setTypeRetenue(e.getTypeRetenue());
        r.setLibelle(e.getLibelle());
        r.setMontant(e.getMontant());
        r.setDeviseId(e.getDeviseId());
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
    public OptionResponse toOption(RetenuePaie e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(RetenuePaie e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(RetenuePaie e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(RetenuePaie e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "CALCULEE";
    }

    @Override
    public Long entiteOf(RetenuePaie e) {
        return e.getEntiteId();
    }
}
