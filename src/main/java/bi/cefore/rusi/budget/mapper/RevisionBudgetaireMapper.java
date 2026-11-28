// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.mapper;

import bi.cefore.rusi.budget.dto.request.RevisionBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.RevisionBudgetaireResponse;
import bi.cefore.rusi.budget.entity.RevisionBudgetaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour révisions budgétaires.
 */
@Component
public class RevisionBudgetaireMapper implements EntityMapper<RevisionBudgetaire, RevisionBudgetaireRequest, RevisionBudgetaireResponse> {

    @Override
    public RevisionBudgetaire toEntity(RevisionBudgetaireRequest req) {
        RevisionBudgetaire e = new RevisionBudgetaire();
        if (req.getBudgetId() != null) {
            e.setBudgetId(req.getBudgetId());
        }
        if (req.getNumeroRevision() != null) {
            e.setNumeroRevision(req.getNumeroRevision());
        }
        if (req.getDateRevision() != null) {
            e.setDateRevision(req.getDateRevision());
        }
        if (req.getAncienneVersion() != null) {
            e.setAncienneVersion(req.getAncienneVersion());
        }
        if (req.getNouvelleVersion() != null) {
            e.setNouvelleVersion(req.getNouvelleVersion());
        }
        if (req.getMontantAvant() != null) {
            e.setMontantAvant(req.getMontantAvant());
        }
        if (req.getMontantApres() != null) {
            e.setMontantApres(req.getMontantApres());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getDemandePar() != null) {
            e.setDemandePar(req.getDemandePar());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        if (req.getDateApprobation() != null) {
            e.setDateApprobation(req.getDateApprobation());
        }
        return e;
    }

    @Override
    public void updateEntity(RevisionBudgetaire e, RevisionBudgetaireRequest req) {
        e.setBudgetId(req.getBudgetId());
        if (req.getNumeroRevision() != null) {
            e.setNumeroRevision(req.getNumeroRevision());
        }
        if (req.getDateRevision() != null) {
            e.setDateRevision(req.getDateRevision());
        }
        if (req.getAncienneVersion() != null) {
            e.setAncienneVersion(req.getAncienneVersion());
        }
        if (req.getNouvelleVersion() != null) {
            e.setNouvelleVersion(req.getNouvelleVersion());
        }
        if (req.getMontantAvant() != null) {
            e.setMontantAvant(req.getMontantAvant());
        }
        if (req.getMontantApres() != null) {
            e.setMontantApres(req.getMontantApres());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setDemandePar(req.getDemandePar());
        e.setApprouvePar(req.getApprouvePar());
        e.setDateApprobation(req.getDateApprobation());
    }

    @Override
    public RevisionBudgetaireResponse toResponse(RevisionBudgetaire e) {
        RevisionBudgetaireResponse r = new RevisionBudgetaireResponse();
        r.setId(e.getId());
        r.setBudgetId(e.getBudgetId());
        r.setNumeroRevision(e.getNumeroRevision());
        r.setDateRevision(e.getDateRevision());
        r.setAncienneVersion(e.getAncienneVersion());
        r.setNouvelleVersion(e.getNouvelleVersion());
        r.setMontantAvant(e.getMontantAvant());
        r.setMontantApres(e.getMontantApres());
        r.setMotif(e.getMotif());
        r.setStatut(e.getStatut());
        r.setDemandePar(e.getDemandePar());
        r.setApprouvePar(e.getApprouvePar());
        r.setDateApprobation(e.getDateApprobation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(RevisionBudgetaire e) {
        return new OptionResponse(e.getId(), null, e.getMotif());
    }

    @Override
    public void applyDefaults(RevisionBudgetaire e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(RevisionBudgetaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(RevisionBudgetaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }
}
