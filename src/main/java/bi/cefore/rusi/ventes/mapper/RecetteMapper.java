// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.ventes.dto.request.RecetteRequest;
import bi.cefore.rusi.ventes.dto.response.RecetteResponse;
import bi.cefore.rusi.ventes.entity.Recette;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour recettes.
 */
@Component
public class RecetteMapper implements EntityMapper<Recette, RecetteRequest, RecetteResponse> {

    @Override
    public Recette toEntity(RecetteRequest req) {
        Recette e = new Recette();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getClientId() != null) {
            e.setClientId(req.getClientId());
        }
        if (req.getFactureClientId() != null) {
            e.setFactureClientId(req.getFactureClientId());
        }
        if (req.getEncaissementClientId() != null) {
            e.setEncaissementClientId(req.getEncaissementClientId());
        }
        if (req.getLigneBudgetaireId() != null) {
            e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        }
        if (req.getNumeroRecette() != null) {
            e.setNumeroRecette(req.getNumeroRecette());
        }
        if (req.getDateRecette() != null) {
            e.setDateRecette(req.getDateRecette());
        }
        if (req.getNatureRecette() != null) {
            e.setNatureRecette(req.getNatureRecette());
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
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getSaisiPar() != null) {
            e.setSaisiPar(req.getSaisiPar());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(Recette e, RecetteRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        e.setClientId(req.getClientId());
        e.setFactureClientId(req.getFactureClientId());
        e.setEncaissementClientId(req.getEncaissementClientId());
        e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        if (req.getNumeroRecette() != null) {
            e.setNumeroRecette(req.getNumeroRecette());
        }
        if (req.getDateRecette() != null) {
            e.setDateRecette(req.getDateRecette());
        }
        if (req.getNatureRecette() != null) {
            e.setNatureRecette(req.getNatureRecette());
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
        e.setCompteComptableId(req.getCompteComptableId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getSaisiPar() != null) {
            e.setSaisiPar(req.getSaisiPar());
        }
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
        e.setObservation(req.getObservation());
    }

    @Override
    public RecetteResponse toResponse(Recette e) {
        RecetteResponse r = new RecetteResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setClientId(e.getClientId());
        r.setFactureClientId(e.getFactureClientId());
        r.setEncaissementClientId(e.getEncaissementClientId());
        r.setLigneBudgetaireId(e.getLigneBudgetaireId());
        r.setNumeroRecette(e.getNumeroRecette());
        r.setDateRecette(e.getDateRecette());
        r.setNatureRecette(e.getNatureRecette());
        r.setLibelle(e.getLibelle());
        r.setMontant(e.getMontant());
        r.setDeviseId(e.getDeviseId());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setStatut(e.getStatut());
        r.setSaisiPar(e.getSaisiPar());
        r.setValidePar(e.getValidePar());
        r.setDateValidation(e.getDateValidation());
        r.setObservation(e.getObservation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Recette e) {
        return new OptionResponse(e.getId(), e.getNumeroRecette(), e.getLibelle());
    }

    @Override
    public void applyDefaults(Recette e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
        if (e.getSaisiPar() == null) {
            e.setSaisiPar(ctx.utilisateurId());
        }
        if (e.getNumeroRecette() == null || e.getNumeroRecette().isBlank()) {
            e.setNumeroRecette(ctx.prochainNumero("recettes"));
        }
    }

    @Override
    public String statutOf(Recette e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Recette e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(Recette e) {
        return e.getEntiteId();
    }
}
