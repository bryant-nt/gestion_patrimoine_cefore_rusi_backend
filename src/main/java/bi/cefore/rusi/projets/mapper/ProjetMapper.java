// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.mapper;

import bi.cefore.rusi.projets.dto.request.ProjetRequest;
import bi.cefore.rusi.projets.dto.response.ProjetResponse;
import bi.cefore.rusi.projets.entity.Projet;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour projets.
 */
@Component
public class ProjetMapper implements EntityMapper<Projet, ProjetRequest, ProjetResponse> {

    @Override
    public Projet toEntity(ProjetRequest req) {
        Projet e = new Projet();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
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
        if (req.getObjectifGeneral() != null) {
            e.setObjectifGeneral(req.getObjectifGeneral());
        }
        if (req.getObjectifSpecifique() != null) {
            e.setObjectifSpecifique(req.getObjectifSpecifique());
        }
        if (req.getTypeProjet() != null) {
            e.setTypeProjet(req.getTypeProjet());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFinPrevue() != null) {
            e.setDateFinPrevue(req.getDateFinPrevue());
        }
        if (req.getDateFinReelle() != null) {
            e.setDateFinReelle(req.getDateFinReelle());
        }
        if (req.getBudgetInitial() != null) {
            e.setBudgetInitial(req.getBudgetInitial());
        }
        if (req.getBudgetRevise() != null) {
            e.setBudgetRevise(req.getBudgetRevise());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getBailleurPrincipalId() != null) {
            e.setBailleurPrincipalId(req.getBailleurPrincipalId());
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
    public void updateEntity(Projet e, ProjetRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        e.setObjectifGeneral(req.getObjectifGeneral());
        e.setObjectifSpecifique(req.getObjectifSpecifique());
        if (req.getTypeProjet() != null) {
            e.setTypeProjet(req.getTypeProjet());
        }
        e.setDateDebut(req.getDateDebut());
        e.setDateFinPrevue(req.getDateFinPrevue());
        e.setDateFinReelle(req.getDateFinReelle());
        if (req.getBudgetInitial() != null) {
            e.setBudgetInitial(req.getBudgetInitial());
        }
        if (req.getBudgetRevise() != null) {
            e.setBudgetRevise(req.getBudgetRevise());
        }
        e.setDeviseId(req.getDeviseId());
        e.setBailleurPrincipalId(req.getBailleurPrincipalId());
        e.setResponsableId(req.getResponsableId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public ProjetResponse toResponse(Projet e) {
        ProjetResponse r = new ProjetResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setObjectifGeneral(e.getObjectifGeneral());
        r.setObjectifSpecifique(e.getObjectifSpecifique());
        r.setTypeProjet(e.getTypeProjet());
        r.setDateDebut(e.getDateDebut());
        r.setDateFinPrevue(e.getDateFinPrevue());
        r.setDateFinReelle(e.getDateFinReelle());
        r.setBudgetInitial(e.getBudgetInitial());
        r.setBudgetRevise(e.getBudgetRevise());
        r.setDeviseId(e.getDeviseId());
        r.setBailleurPrincipalId(e.getBailleurPrincipalId());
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
    public OptionResponse toOption(Projet e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(Projet e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
    }

    @Override
    public String statutOf(Projet e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Projet e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(Projet e) {
        return e.getEntiteId();
    }
}
