// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.tresorerie.dto.request.PaiementRequest;
import bi.cefore.rusi.tresorerie.dto.response.PaiementResponse;
import bi.cefore.rusi.tresorerie.entity.Paiement;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour paiements.
 */
@Component
public class PaiementMapper implements EntityMapper<Paiement, PaiementRequest, PaiementResponse> {

    @Override
    public Paiement toEntity(PaiementRequest req) {
        Paiement e = new Paiement();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getOrdrePaiementId() != null) {
            e.setOrdrePaiementId(req.getOrdrePaiementId());
        }
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getCompteBancaireId() != null) {
            e.setCompteBancaireId(req.getCompteBancaireId());
        }
        if (req.getCaisseId() != null) {
            e.setCaisseId(req.getCaisseId());
        }
        if (req.getModePaiementId() != null) {
            e.setModePaiementId(req.getModePaiementId());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getNumeroPaiement() != null) {
            e.setNumeroPaiement(req.getNumeroPaiement());
        }
        if (req.getDatePaiement() != null) {
            e.setDatePaiement(req.getDatePaiement());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getReferenceTransaction() != null) {
            e.setReferenceTransaction(req.getReferenceTransaction());
        }
        if (req.getReferenceBancaire() != null) {
            e.setReferenceBancaire(req.getReferenceBancaire());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getExecutePar() != null) {
            e.setExecutePar(req.getExecutePar());
        }
        if (req.getConfirmePar() != null) {
            e.setConfirmePar(req.getConfirmePar());
        }
        if (req.getDateExecution() != null) {
            e.setDateExecution(req.getDateExecution());
        }
        if (req.getDateConfirmation() != null) {
            e.setDateConfirmation(req.getDateConfirmation());
        }
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
        }
        if (req.getObservations() != null) {
            e.setObservations(req.getObservations());
        }
        return e;
    }

    @Override
    public void updateEntity(Paiement e, PaiementRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        e.setOrdrePaiementId(req.getOrdrePaiementId());
        e.setTiersId(req.getTiersId());
        e.setCompteBancaireId(req.getCompteBancaireId());
        e.setCaisseId(req.getCaisseId());
        e.setModePaiementId(req.getModePaiementId());
        e.setDeviseId(req.getDeviseId());
        if (req.getNumeroPaiement() != null) {
            e.setNumeroPaiement(req.getNumeroPaiement());
        }
        if (req.getDatePaiement() != null) {
            e.setDatePaiement(req.getDatePaiement());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        e.setReferenceTransaction(req.getReferenceTransaction());
        e.setReferenceBancaire(req.getReferenceBancaire());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setExecutePar(req.getExecutePar());
        e.setConfirmePar(req.getConfirmePar());
        e.setDateExecution(req.getDateExecution());
        e.setDateConfirmation(req.getDateConfirmation());
        e.setPieceComptableId(req.getPieceComptableId());
        e.setObservations(req.getObservations());
    }

    @Override
    public PaiementResponse toResponse(Paiement e) {
        PaiementResponse r = new PaiementResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setOrdrePaiementId(e.getOrdrePaiementId());
        r.setTiersId(e.getTiersId());
        r.setCompteBancaireId(e.getCompteBancaireId());
        r.setCaisseId(e.getCaisseId());
        r.setModePaiementId(e.getModePaiementId());
        r.setDeviseId(e.getDeviseId());
        r.setNumeroPaiement(e.getNumeroPaiement());
        r.setDatePaiement(e.getDatePaiement());
        r.setMontant(e.getMontant());
        r.setReferenceTransaction(e.getReferenceTransaction());
        r.setReferenceBancaire(e.getReferenceBancaire());
        r.setStatut(e.getStatut());
        r.setExecutePar(e.getExecutePar());
        r.setConfirmePar(e.getConfirmePar());
        r.setDateExecution(e.getDateExecution());
        r.setDateConfirmation(e.getDateConfirmation());
        r.setPieceComptableId(e.getPieceComptableId());
        r.setObservations(e.getObservations());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Paiement e) {
        return new OptionResponse(e.getId(), e.getNumeroPaiement(), e.getNumeroPaiement());
    }

    @Override
    public void applyDefaults(Paiement e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getExecutePar() == null) {
            e.setExecutePar(ctx.utilisateurId());
        }
        if (e.getNumeroPaiement() == null || e.getNumeroPaiement().isBlank()) {
            e.setNumeroPaiement(ctx.prochainNumero("paiements"));
        }
    }

    @Override
    public String statutOf(Paiement e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Paiement e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(Paiement e) {
        return e.getEntiteId();
    }
}
