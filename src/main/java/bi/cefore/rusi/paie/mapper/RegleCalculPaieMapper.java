// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.RegleCalculPaieRequest;
import bi.cefore.rusi.paie.dto.response.RegleCalculPaieResponse;
import bi.cefore.rusi.paie.entity.RegleCalculPaie;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.util.JsonUtils;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour règles calcul paie.
 */
@Component
public class RegleCalculPaieMapper implements EntityMapper<RegleCalculPaie, RegleCalculPaieRequest, RegleCalculPaieResponse> {

    @Override
    public RegleCalculPaie toEntity(RegleCalculPaieRequest req) {
        RegleCalculPaie e = new RegleCalculPaie();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getRubriqueId() != null) {
            e.setRubriqueId(req.getRubriqueId());
        }
        if (req.getCodeRegle() != null) {
            e.setCodeRegle(req.getCodeRegle());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getFormule() != null) {
            e.setFormule(req.getFormule());
        }
        if (JsonUtils.normaliser(req.getConditionsApplication()) != null) {
            e.setConditionsApplication(JsonUtils.normaliser(req.getConditionsApplication()));
        }
        if (req.getPriorite() != null) {
            e.setPriorite(req.getPriorite());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        return e;
    }

    @Override
    public void updateEntity(RegleCalculPaie e, RegleCalculPaieRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getRubriqueId() != null) {
            e.setRubriqueId(req.getRubriqueId());
        }
        if (req.getCodeRegle() != null) {
            e.setCodeRegle(req.getCodeRegle());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getFormule() != null) {
            e.setFormule(req.getFormule());
        }
        e.setConditionsApplication(JsonUtils.normaliser(req.getConditionsApplication()));
        if (req.getPriorite() != null) {
            e.setPriorite(req.getPriorite());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setCreePar(req.getCreePar());
    }

    @Override
    public RegleCalculPaieResponse toResponse(RegleCalculPaie e) {
        RegleCalculPaieResponse r = new RegleCalculPaieResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setRubriqueId(e.getRubriqueId());
        r.setCodeRegle(e.getCodeRegle());
        r.setLibelle(e.getLibelle());
        r.setFormule(e.getFormule());
        r.setConditionsApplication(e.getConditionsApplication());
        r.setPriorite(e.getPriorite());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setStatut(e.getStatut());
        r.setCreePar(e.getCreePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(RegleCalculPaie e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(RegleCalculPaie e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(RegleCalculPaie e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(RegleCalculPaie e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIVE";
    }

    @Override
    public Long entiteOf(RegleCalculPaie e) {
        return e.getEntiteId();
    }
}
