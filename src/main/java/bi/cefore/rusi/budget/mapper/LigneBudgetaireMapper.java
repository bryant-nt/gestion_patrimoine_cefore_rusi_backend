// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.mapper;

import bi.cefore.rusi.budget.dto.request.LigneBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.LigneBudgetaireResponse;
import bi.cefore.rusi.budget.entity.LigneBudgetaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour lignes budgétaires.
 */
@Component
public class LigneBudgetaireMapper implements EntityMapper<LigneBudgetaire, LigneBudgetaireRequest, LigneBudgetaireResponse> {

    @Override
    public LigneBudgetaire toEntity(LigneBudgetaireRequest req) {
        LigneBudgetaire e = new LigneBudgetaire();
        if (req.getBudgetId() != null) {
            e.setBudgetId(req.getBudgetId());
        }
        if (req.getActivitePtbaId() != null) {
            e.setActivitePtbaId(req.getActivitePtbaId());
        }
        if (req.getProgrammeBudgetaireId() != null) {
            e.setProgrammeBudgetaireId(req.getProgrammeBudgetaireId());
        }
        if (req.getClassificationEconomiqueId() != null) {
            e.setClassificationEconomiqueId(req.getClassificationEconomiqueId());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getQuantitePrevue() != null) {
            e.setQuantitePrevue(req.getQuantitePrevue());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getMontantInitial() != null) {
            e.setMontantInitial(req.getMontantInitial());
        }
        if (req.getMontantRevise() != null) {
            e.setMontantRevise(req.getMontantRevise());
        }
        if (req.getMontantEngage() != null) {
            e.setMontantEngage(req.getMontantEngage());
        }
        if (req.getMontantLiquide() != null) {
            e.setMontantLiquide(req.getMontantLiquide());
        }
        if (req.getMontantOrdonnance() != null) {
            e.setMontantOrdonnance(req.getMontantOrdonnance());
        }
        if (req.getMontantPaye() != null) {
            e.setMontantPaye(req.getMontantPaye());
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
    public void updateEntity(LigneBudgetaire e, LigneBudgetaireRequest req) {
        e.setBudgetId(req.getBudgetId());
        e.setActivitePtbaId(req.getActivitePtbaId());
        e.setProgrammeBudgetaireId(req.getProgrammeBudgetaireId());
        e.setClassificationEconomiqueId(req.getClassificationEconomiqueId());
        e.setCompteComptableId(req.getCompteComptableId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getQuantitePrevue() != null) {
            e.setQuantitePrevue(req.getQuantitePrevue());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getMontantInitial() != null) {
            e.setMontantInitial(req.getMontantInitial());
        }
        if (req.getMontantRevise() != null) {
            e.setMontantRevise(req.getMontantRevise());
        }
        if (req.getMontantEngage() != null) {
            e.setMontantEngage(req.getMontantEngage());
        }
        if (req.getMontantLiquide() != null) {
            e.setMontantLiquide(req.getMontantLiquide());
        }
        if (req.getMontantOrdonnance() != null) {
            e.setMontantOrdonnance(req.getMontantOrdonnance());
        }
        if (req.getMontantPaye() != null) {
            e.setMontantPaye(req.getMontantPaye());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public LigneBudgetaireResponse toResponse(LigneBudgetaire e) {
        LigneBudgetaireResponse r = new LigneBudgetaireResponse();
        r.setId(e.getId());
        r.setBudgetId(e.getBudgetId());
        r.setActivitePtbaId(e.getActivitePtbaId());
        r.setProgrammeBudgetaireId(e.getProgrammeBudgetaireId());
        r.setClassificationEconomiqueId(e.getClassificationEconomiqueId());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setQuantitePrevue(e.getQuantitePrevue());
        r.setCoutUnitaire(e.getCoutUnitaire());
        r.setMontantInitial(e.getMontantInitial());
        r.setMontantRevise(e.getMontantRevise());
        r.setMontantEngage(e.getMontantEngage());
        r.setMontantLiquide(e.getMontantLiquide());
        r.setMontantOrdonnance(e.getMontantOrdonnance());
        r.setMontantPaye(e.getMontantPaye());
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
    public OptionResponse toOption(LigneBudgetaire e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(LigneBudgetaire e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(LigneBudgetaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(LigneBudgetaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
