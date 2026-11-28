// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.mapper;

import bi.cefore.rusi.achats.dto.request.FactureFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.FactureFournisseurResponse;
import bi.cefore.rusi.achats.entity.FactureFournisseur;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour factures fournisseurs.
 */
@Component
public class FactureFournisseurMapper implements EntityMapper<FactureFournisseur, FactureFournisseurRequest, FactureFournisseurResponse> {

    @Override
    public FactureFournisseur toEntity(FactureFournisseurRequest req) {
        FactureFournisseur e = new FactureFournisseur();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        if (req.getCommandeAchatId() != null) {
            e.setCommandeAchatId(req.getCommandeAchatId());
        }
        if (req.getReceptionId() != null) {
            e.setReceptionId(req.getReceptionId());
        }
        if (req.getNumeroFacture() != null) {
            e.setNumeroFacture(req.getNumeroFacture());
        }
        if (req.getReferenceInterne() != null) {
            e.setReferenceInterne(req.getReferenceInterne());
        }
        if (req.getDateFacture() != null) {
            e.setDateFacture(req.getDateFacture());
        }
        if (req.getDateReceptionFacture() != null) {
            e.setDateReceptionFacture(req.getDateReceptionFacture());
        }
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
        }
        if (req.getMontantHt() != null) {
            e.setMontantHt(req.getMontantHt());
        }
        if (req.getMontantTaxes() != null) {
            e.setMontantTaxes(req.getMontantTaxes());
        }
        if (req.getMontantTtc() != null) {
            e.setMontantTtc(req.getMontantTtc());
        }
        if (req.getMontantPaye() != null) {
            e.setMontantPaye(req.getMontantPaye());
        }
        if (req.getMontantRestant() != null) {
            e.setMontantRestant(req.getMontantRestant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getConditionsPaiement() != null) {
            e.setConditionsPaiement(req.getConditionsPaiement());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getControlePar() != null) {
            e.setControlePar(req.getControlePar());
        }
        if (req.getDateControle() != null) {
            e.setDateControle(req.getDateControle());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        if (req.getDateApprobation() != null) {
            e.setDateApprobation(req.getDateApprobation());
        }
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
        }
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        return e;
    }

    @Override
    public void updateEntity(FactureFournisseur e, FactureFournisseurRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        e.setCommandeAchatId(req.getCommandeAchatId());
        e.setReceptionId(req.getReceptionId());
        if (req.getNumeroFacture() != null) {
            e.setNumeroFacture(req.getNumeroFacture());
        }
        e.setReferenceInterne(req.getReferenceInterne());
        if (req.getDateFacture() != null) {
            e.setDateFacture(req.getDateFacture());
        }
        if (req.getDateReceptionFacture() != null) {
            e.setDateReceptionFacture(req.getDateReceptionFacture());
        }
        e.setDateEcheance(req.getDateEcheance());
        if (req.getMontantHt() != null) {
            e.setMontantHt(req.getMontantHt());
        }
        if (req.getMontantTaxes() != null) {
            e.setMontantTaxes(req.getMontantTaxes());
        }
        if (req.getMontantTtc() != null) {
            e.setMontantTtc(req.getMontantTtc());
        }
        if (req.getMontantPaye() != null) {
            e.setMontantPaye(req.getMontantPaye());
        }
        if (req.getMontantRestant() != null) {
            e.setMontantRestant(req.getMontantRestant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setConditionsPaiement(req.getConditionsPaiement());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setControlePar(req.getControlePar());
        e.setDateControle(req.getDateControle());
        e.setApprouvePar(req.getApprouvePar());
        e.setDateApprobation(req.getDateApprobation());
        e.setPieceComptableId(req.getPieceComptableId());
        e.setDocumentId(req.getDocumentId());
    }

    @Override
    public FactureFournisseurResponse toResponse(FactureFournisseur e) {
        FactureFournisseurResponse r = new FactureFournisseurResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setFournisseurId(e.getFournisseurId());
        r.setCommandeAchatId(e.getCommandeAchatId());
        r.setReceptionId(e.getReceptionId());
        r.setNumeroFacture(e.getNumeroFacture());
        r.setReferenceInterne(e.getReferenceInterne());
        r.setDateFacture(e.getDateFacture());
        r.setDateReceptionFacture(e.getDateReceptionFacture());
        r.setDateEcheance(e.getDateEcheance());
        r.setMontantHt(e.getMontantHt());
        r.setMontantTaxes(e.getMontantTaxes());
        r.setMontantTtc(e.getMontantTtc());
        r.setMontantPaye(e.getMontantPaye());
        r.setMontantRestant(e.getMontantRestant());
        r.setDeviseId(e.getDeviseId());
        r.setConditionsPaiement(e.getConditionsPaiement());
        r.setStatut(e.getStatut());
        r.setControlePar(e.getControlePar());
        r.setDateControle(e.getDateControle());
        r.setApprouvePar(e.getApprouvePar());
        r.setDateApprobation(e.getDateApprobation());
        r.setPieceComptableId(e.getPieceComptableId());
        r.setDocumentId(e.getDocumentId());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(FactureFournisseur e) {
        return new OptionResponse(e.getId(), e.getNumeroFacture(), e.getNumeroFacture());
    }

    @Override
    public void applyDefaults(FactureFournisseur e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getNumeroFacture() == null || e.getNumeroFacture().isBlank()) {
            e.setNumeroFacture(ctx.prochainNumero("factures_fournisseurs"));
        }
    }

    @Override
    public String statutOf(FactureFournisseur e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(FactureFournisseur e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "RECUE";
    }

    @Override
    public Long entiteOf(FactureFournisseur e) {
        return e.getEntiteId();
    }
}
