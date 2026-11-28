// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.mapper;

import bi.cefore.rusi.analytique.dto.request.AffectationAnalytiqueRequest;
import bi.cefore.rusi.analytique.dto.response.AffectationAnalytiqueResponse;
import bi.cefore.rusi.analytique.entity.AffectationAnalytique;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour affectations analytiques.
 */
@Component
public class AffectationAnalytiqueMapper implements EntityMapper<AffectationAnalytique, AffectationAnalytiqueRequest, AffectationAnalytiqueResponse> {

    @Override
    public AffectationAnalytique toEntity(AffectationAnalytiqueRequest req) {
        AffectationAnalytique e = new AffectationAnalytique();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getAxeAnalytiqueId() != null) {
            e.setAxeAnalytiqueId(req.getAxeAnalytiqueId());
        }
        if (req.getCentreCoutId() != null) {
            e.setCentreCoutId(req.getCentreCoutId());
        }
        if (req.getProjetId() != null) {
            e.setProjetId(req.getProjetId());
        }
        if (req.getActiviteProjetId() != null) {
            e.setActiviteProjetId(req.getActiviteProjetId());
        }
        if (req.getPieceComptableLigneId() != null) {
            e.setPieceComptableLigneId(req.getPieceComptableLigneId());
        }
        if (req.getLigneBudgetaireId() != null) {
            e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        }
        if (req.getTypeOperation() != null) {
            e.setTypeOperation(req.getTypeOperation());
        }
        if (req.getReferenceOperation() != null) {
            e.setReferenceOperation(req.getReferenceOperation());
        }
        if (req.getMontantAffecte() != null) {
            e.setMontantAffecte(req.getMontantAffecte());
        }
        if (req.getPourcentageAffectation() != null) {
            e.setPourcentageAffectation(req.getPourcentageAffectation());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDateAffectation() != null) {
            e.setDateAffectation(req.getDateAffectation());
        }
        if (req.getCommentaire() != null) {
            e.setCommentaire(req.getCommentaire());
        }
        if (req.getAffectePar() != null) {
            e.setAffectePar(req.getAffectePar());
        }
        return e;
    }

    @Override
    public void updateEntity(AffectationAnalytique e, AffectationAnalytiqueRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setAxeAnalytiqueId(req.getAxeAnalytiqueId());
        e.setCentreCoutId(req.getCentreCoutId());
        e.setProjetId(req.getProjetId());
        e.setActiviteProjetId(req.getActiviteProjetId());
        e.setPieceComptableLigneId(req.getPieceComptableLigneId());
        e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        if (req.getTypeOperation() != null) {
            e.setTypeOperation(req.getTypeOperation());
        }
        e.setReferenceOperation(req.getReferenceOperation());
        if (req.getMontantAffecte() != null) {
            e.setMontantAffecte(req.getMontantAffecte());
        }
        e.setPourcentageAffectation(req.getPourcentageAffectation());
        e.setDeviseId(req.getDeviseId());
        if (req.getDateAffectation() != null) {
            e.setDateAffectation(req.getDateAffectation());
        }
        e.setCommentaire(req.getCommentaire());
        e.setAffectePar(req.getAffectePar());
    }

    @Override
    public AffectationAnalytiqueResponse toResponse(AffectationAnalytique e) {
        AffectationAnalytiqueResponse r = new AffectationAnalytiqueResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setAxeAnalytiqueId(e.getAxeAnalytiqueId());
        r.setCentreCoutId(e.getCentreCoutId());
        r.setProjetId(e.getProjetId());
        r.setActiviteProjetId(e.getActiviteProjetId());
        r.setPieceComptableLigneId(e.getPieceComptableLigneId());
        r.setLigneBudgetaireId(e.getLigneBudgetaireId());
        r.setTypeOperation(e.getTypeOperation());
        r.setReferenceOperation(e.getReferenceOperation());
        r.setMontantAffecte(e.getMontantAffecte());
        r.setPourcentageAffectation(e.getPourcentageAffectation());
        r.setDeviseId(e.getDeviseId());
        r.setDateAffectation(e.getDateAffectation());
        r.setCommentaire(e.getCommentaire());
        r.setAffectePar(e.getAffectePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(AffectationAnalytique e) {
        return new OptionResponse(e.getId(), null, e.getTypeOperation());
    }

    @Override
    public void applyDefaults(AffectationAnalytique e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(AffectationAnalytique e) {
        return e.getEntiteId();
    }
}
