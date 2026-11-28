// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.mapper;

import bi.cefore.rusi.projets.dto.request.ActiviteProjetRequest;
import bi.cefore.rusi.projets.dto.response.ActiviteProjetResponse;
import bi.cefore.rusi.projets.entity.ActiviteProjet;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour activités projet.
 */
@Component
public class ActiviteProjetMapper implements EntityMapper<ActiviteProjet, ActiviteProjetRequest, ActiviteProjetResponse> {

    @Override
    public ActiviteProjet toEntity(ActiviteProjetRequest req) {
        ActiviteProjet e = new ActiviteProjet();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProjetId() != null) {
            e.setProjetId(req.getProjetId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getResultatAttendu() != null) {
            e.setResultatAttendu(req.getResultatAttendu());
        }
        if (req.getIndicateur() != null) {
            e.setIndicateur(req.getIndicateur());
        }
        if (req.getCible() != null) {
            e.setCible(req.getCible());
        }
        if (req.getRealisation() != null) {
            e.setRealisation(req.getRealisation());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getDateDebutPrevue() != null) {
            e.setDateDebutPrevue(req.getDateDebutPrevue());
        }
        if (req.getDateFinPrevue() != null) {
            e.setDateFinPrevue(req.getDateFinPrevue());
        }
        if (req.getDateDebutReelle() != null) {
            e.setDateDebutReelle(req.getDateDebutReelle());
        }
        if (req.getDateFinReelle() != null) {
            e.setDateFinReelle(req.getDateFinReelle());
        }
        if (req.getBudgetPrevu() != null) {
            e.setBudgetPrevu(req.getBudgetPrevu());
        }
        if (req.getBudgetExecute() != null) {
            e.setBudgetExecute(req.getBudgetExecute());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(ActiviteProjet e, ActiviteProjetRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProjetId() != null) {
            e.setProjetId(req.getProjetId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        e.setResultatAttendu(req.getResultatAttendu());
        e.setIndicateur(req.getIndicateur());
        e.setCible(req.getCible());
        if (req.getRealisation() != null) {
            e.setRealisation(req.getRealisation());
        }
        e.setUniteMesureId(req.getUniteMesureId());
        e.setDateDebutPrevue(req.getDateDebutPrevue());
        e.setDateFinPrevue(req.getDateFinPrevue());
        e.setDateDebutReelle(req.getDateDebutReelle());
        e.setDateFinReelle(req.getDateFinReelle());
        if (req.getBudgetPrevu() != null) {
            e.setBudgetPrevu(req.getBudgetPrevu());
        }
        if (req.getBudgetExecute() != null) {
            e.setBudgetExecute(req.getBudgetExecute());
        }
        e.setResponsableId(req.getResponsableId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public ActiviteProjetResponse toResponse(ActiviteProjet e) {
        ActiviteProjetResponse r = new ActiviteProjetResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setProjetId(e.getProjetId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setResultatAttendu(e.getResultatAttendu());
        r.setIndicateur(e.getIndicateur());
        r.setCible(e.getCible());
        r.setRealisation(e.getRealisation());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setDateDebutPrevue(e.getDateDebutPrevue());
        r.setDateFinPrevue(e.getDateFinPrevue());
        r.setDateDebutReelle(e.getDateDebutReelle());
        r.setDateFinReelle(e.getDateFinReelle());
        r.setBudgetPrevu(e.getBudgetPrevu());
        r.setBudgetExecute(e.getBudgetExecute());
        r.setResponsableId(e.getResponsableId());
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
    public OptionResponse toOption(ActiviteProjet e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(ActiviteProjet e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(ActiviteProjet e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ActiviteProjet e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "PLANIFIEE";
    }

    @Override
    public Long entiteOf(ActiviteProjet e) {
        return e.getEntiteId();
    }
}
