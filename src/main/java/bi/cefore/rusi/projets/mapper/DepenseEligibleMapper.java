// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.mapper;

import bi.cefore.rusi.projets.dto.request.DepenseEligibleRequest;
import bi.cefore.rusi.projets.dto.response.DepenseEligibleResponse;
import bi.cefore.rusi.projets.entity.DepenseEligible;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour dépenses éligibles.
 */
@Component
public class DepenseEligibleMapper implements EntityMapper<DepenseEligible, DepenseEligibleRequest, DepenseEligibleResponse> {

    @Override
    public DepenseEligible toEntity(DepenseEligibleRequest req) {
        DepenseEligible e = new DepenseEligible();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getConventionFinancementId() != null) {
            e.setConventionFinancementId(req.getConventionFinancementId());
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
        if (req.getFactureFournisseurId() != null) {
            e.setFactureFournisseurId(req.getFactureFournisseurId());
        }
        if (req.getReferenceDepense() != null) {
            e.setReferenceDepense(req.getReferenceDepense());
        }
        if (req.getDateDepense() != null) {
            e.setDateDepense(req.getDateDepense());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getCategorieDepense() != null) {
            e.setCategorieDepense(req.getCategorieDepense());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        if (req.getMontantEligible() != null) {
            e.setMontantEligible(req.getMontantEligible());
        }
        if (req.getMontantNonEligible() != null) {
            e.setMontantNonEligible(req.getMontantNonEligible());
        }
        if (req.getMontantDeclare() != null) {
            e.setMontantDeclare(req.getMontantDeclare());
        }
        if (req.getMontantRembourse() != null) {
            e.setMontantRembourse(req.getMontantRembourse());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getMotifEligibilite() != null) {
            e.setMotifEligibilite(req.getMotifEligibilite());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getVerifiePar() != null) {
            e.setVerifiePar(req.getVerifiePar());
        }
        if (req.getDateVerification() != null) {
            e.setDateVerification(req.getDateVerification());
        }
        return e;
    }

    @Override
    public void updateEntity(DepenseEligible e, DepenseEligibleRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getConventionFinancementId() != null) {
            e.setConventionFinancementId(req.getConventionFinancementId());
        }
        e.setProjetId(req.getProjetId());
        e.setActiviteProjetId(req.getActiviteProjetId());
        e.setPieceComptableLigneId(req.getPieceComptableLigneId());
        e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        e.setFactureFournisseurId(req.getFactureFournisseurId());
        e.setReferenceDepense(req.getReferenceDepense());
        if (req.getDateDepense() != null) {
            e.setDateDepense(req.getDateDepense());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        e.setCategorieDepense(req.getCategorieDepense());
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        if (req.getMontantEligible() != null) {
            e.setMontantEligible(req.getMontantEligible());
        }
        if (req.getMontantNonEligible() != null) {
            e.setMontantNonEligible(req.getMontantNonEligible());
        }
        if (req.getMontantDeclare() != null) {
            e.setMontantDeclare(req.getMontantDeclare());
        }
        if (req.getMontantRembourse() != null) {
            e.setMontantRembourse(req.getMontantRembourse());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setMotifEligibilite(req.getMotifEligibilite());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setVerifiePar(req.getVerifiePar());
        e.setDateVerification(req.getDateVerification());
    }

    @Override
    public DepenseEligibleResponse toResponse(DepenseEligible e) {
        DepenseEligibleResponse r = new DepenseEligibleResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setConventionFinancementId(e.getConventionFinancementId());
        r.setProjetId(e.getProjetId());
        r.setActiviteProjetId(e.getActiviteProjetId());
        r.setPieceComptableLigneId(e.getPieceComptableLigneId());
        r.setLigneBudgetaireId(e.getLigneBudgetaireId());
        r.setFactureFournisseurId(e.getFactureFournisseurId());
        r.setReferenceDepense(e.getReferenceDepense());
        r.setDateDepense(e.getDateDepense());
        r.setDescription(e.getDescription());
        r.setCategorieDepense(e.getCategorieDepense());
        r.setMontantTotal(e.getMontantTotal());
        r.setMontantEligible(e.getMontantEligible());
        r.setMontantNonEligible(e.getMontantNonEligible());
        r.setMontantDeclare(e.getMontantDeclare());
        r.setMontantRembourse(e.getMontantRembourse());
        r.setDeviseId(e.getDeviseId());
        r.setMotifEligibilite(e.getMotifEligibilite());
        r.setStatut(e.getStatut());
        r.setVerifiePar(e.getVerifiePar());
        r.setDateVerification(e.getDateVerification());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(DepenseEligible e) {
        return new OptionResponse(e.getId(), null, e.getReferenceDepense());
    }

    @Override
    public void applyDefaults(DepenseEligible e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(DepenseEligible e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(DepenseEligible e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "A_VERIFIER";
    }

    @Override
    public Long entiteOf(DepenseEligible e) {
        return e.getEntiteId();
    }
}
