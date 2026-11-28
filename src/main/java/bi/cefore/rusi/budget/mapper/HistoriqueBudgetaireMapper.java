// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.mapper;

import bi.cefore.rusi.budget.dto.request.HistoriqueBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.HistoriqueBudgetaireResponse;
import bi.cefore.rusi.budget.entity.HistoriqueBudgetaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour historique budgétaire.
 */
@Component
public class HistoriqueBudgetaireMapper implements EntityMapper<HistoriqueBudgetaire, HistoriqueBudgetaireRequest, HistoriqueBudgetaireResponse> {

    @Override
    public HistoriqueBudgetaire toEntity(HistoriqueBudgetaireRequest req) {
        HistoriqueBudgetaire e = new HistoriqueBudgetaire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getBudgetId() != null) {
            e.setBudgetId(req.getBudgetId());
        }
        if (req.getLigneBudgetaireId() != null) {
            e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        }
        if (req.getTypeOperation() != null) {
            e.setTypeOperation(req.getTypeOperation());
        }
        if (req.getAncienneValeur() != null) {
            e.setAncienneValeur(req.getAncienneValeur());
        }
        if (req.getNouvelleValeur() != null) {
            e.setNouvelleValeur(req.getNouvelleValeur());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getDateOperation() != null) {
            e.setDateOperation(req.getDateOperation());
        }
        return e;
    }

    @Override
    public void updateEntity(HistoriqueBudgetaire e, HistoriqueBudgetaireRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setBudgetId(req.getBudgetId());
        e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        if (req.getTypeOperation() != null) {
            e.setTypeOperation(req.getTypeOperation());
        }
        e.setAncienneValeur(req.getAncienneValeur());
        e.setNouvelleValeur(req.getNouvelleValeur());
        e.setMotif(req.getMotif());
        e.setUtilisateurId(req.getUtilisateurId());
        if (req.getDateOperation() != null) {
            e.setDateOperation(req.getDateOperation());
        }
    }

    @Override
    public HistoriqueBudgetaireResponse toResponse(HistoriqueBudgetaire e) {
        HistoriqueBudgetaireResponse r = new HistoriqueBudgetaireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setBudgetId(e.getBudgetId());
        r.setLigneBudgetaireId(e.getLigneBudgetaireId());
        r.setTypeOperation(e.getTypeOperation());
        r.setAncienneValeur(e.getAncienneValeur());
        r.setNouvelleValeur(e.getNouvelleValeur());
        r.setMotif(e.getMotif());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setDateOperation(e.getDateOperation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(HistoriqueBudgetaire e) {
        return new OptionResponse(e.getId(), null, e.getTypeOperation());
    }

    @Override
    public void applyDefaults(HistoriqueBudgetaire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateOperation() == null) {
            e.setDateOperation(LocalDateTime.now());
        }
    }

    @Override
    public Long entiteOf(HistoriqueBudgetaire e) {
        return e.getEntiteId();
    }
}
