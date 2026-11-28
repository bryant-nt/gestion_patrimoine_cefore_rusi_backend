// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.ventes.dto.request.OrdreProductionRequest;
import bi.cefore.rusi.ventes.dto.response.OrdreProductionResponse;
import bi.cefore.rusi.ventes.entity.OrdreProduction;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour ordres production.
 */
@Component
public class OrdreProductionMapper implements EntityMapper<OrdreProduction, OrdreProductionRequest, OrdreProductionResponse> {

    @Override
    public OrdreProduction toEntity(OrdreProductionRequest req) {
        OrdreProduction e = new OrdreProduction();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getActiviteProductionId() != null) {
            e.setActiviteProductionId(req.getActiviteProductionId());
        }
        if (req.getArticleVenduId() != null) {
            e.setArticleVenduId(req.getArticleVenduId());
        }
        if (req.getNumeroOrdre() != null) {
            e.setNumeroOrdre(req.getNumeroOrdre());
        }
        if (req.getDateOrdre() != null) {
            e.setDateOrdre(req.getDateOrdre());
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
        if (req.getQuantitePrevue() != null) {
            e.setQuantitePrevue(req.getQuantitePrevue());
        }
        if (req.getQuantiteProduite() != null) {
            e.setQuantiteProduite(req.getQuantiteProduite());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getCoutPrevisionnel() != null) {
            e.setCoutPrevisionnel(req.getCoutPrevisionnel());
        }
        if (req.getCoutReel() != null) {
            e.setCoutReel(req.getCoutReel());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(OrdreProduction e, OrdreProductionRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getActiviteProductionId() != null) {
            e.setActiviteProductionId(req.getActiviteProductionId());
        }
        e.setArticleVenduId(req.getArticleVenduId());
        if (req.getNumeroOrdre() != null) {
            e.setNumeroOrdre(req.getNumeroOrdre());
        }
        if (req.getDateOrdre() != null) {
            e.setDateOrdre(req.getDateOrdre());
        }
        e.setDateDebutPrevue(req.getDateDebutPrevue());
        e.setDateFinPrevue(req.getDateFinPrevue());
        e.setDateDebutReelle(req.getDateDebutReelle());
        e.setDateFinReelle(req.getDateFinReelle());
        if (req.getQuantitePrevue() != null) {
            e.setQuantitePrevue(req.getQuantitePrevue());
        }
        if (req.getQuantiteProduite() != null) {
            e.setQuantiteProduite(req.getQuantiteProduite());
        }
        e.setUniteMesureId(req.getUniteMesureId());
        if (req.getCoutPrevisionnel() != null) {
            e.setCoutPrevisionnel(req.getCoutPrevisionnel());
        }
        if (req.getCoutReel() != null) {
            e.setCoutReel(req.getCoutReel());
        }
        e.setDeviseId(req.getDeviseId());
        e.setResponsableId(req.getResponsableId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public OrdreProductionResponse toResponse(OrdreProduction e) {
        OrdreProductionResponse r = new OrdreProductionResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setActiviteProductionId(e.getActiviteProductionId());
        r.setArticleVenduId(e.getArticleVenduId());
        r.setNumeroOrdre(e.getNumeroOrdre());
        r.setDateOrdre(e.getDateOrdre());
        r.setDateDebutPrevue(e.getDateDebutPrevue());
        r.setDateFinPrevue(e.getDateFinPrevue());
        r.setDateDebutReelle(e.getDateDebutReelle());
        r.setDateFinReelle(e.getDateFinReelle());
        r.setQuantitePrevue(e.getQuantitePrevue());
        r.setQuantiteProduite(e.getQuantiteProduite());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setCoutPrevisionnel(e.getCoutPrevisionnel());
        r.setCoutReel(e.getCoutReel());
        r.setDeviseId(e.getDeviseId());
        r.setResponsableId(e.getResponsableId());
        r.setStatut(e.getStatut());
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
    public OptionResponse toOption(OrdreProduction e) {
        return new OptionResponse(e.getId(), e.getNumeroOrdre(), e.getNumeroOrdre());
    }

    @Override
    public void applyDefaults(OrdreProduction e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getNumeroOrdre() == null || e.getNumeroOrdre().isBlank()) {
            e.setNumeroOrdre(ctx.prochainNumero("ordres_production"));
        }
    }

    @Override
    public String statutOf(OrdreProduction e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(OrdreProduction e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(OrdreProduction e) {
        return e.getEntiteId();
    }
}
