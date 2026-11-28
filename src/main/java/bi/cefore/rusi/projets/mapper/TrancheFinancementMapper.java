// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.mapper;

import bi.cefore.rusi.projets.dto.request.TrancheFinancementRequest;
import bi.cefore.rusi.projets.dto.response.TrancheFinancementResponse;
import bi.cefore.rusi.projets.entity.TrancheFinancement;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour tranches financement.
 */
@Component
public class TrancheFinancementMapper implements EntityMapper<TrancheFinancement, TrancheFinancementRequest, TrancheFinancementResponse> {

    @Override
    public TrancheFinancement toEntity(TrancheFinancementRequest req) {
        TrancheFinancement e = new TrancheFinancement();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getConventionFinancementId() != null) {
            e.setConventionFinancementId(req.getConventionFinancementId());
        }
        if (req.getNumeroTranche() != null) {
            e.setNumeroTranche(req.getNumeroTranche());
        }
        if (req.getReferenceTranche() != null) {
            e.setReferenceTranche(req.getReferenceTranche());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMontantPrevu() != null) {
            e.setMontantPrevu(req.getMontantPrevu());
        }
        if (req.getMontantRecu() != null) {
            e.setMontantRecu(req.getMontantRecu());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDatePrevue() != null) {
            e.setDatePrevue(req.getDatePrevue());
        }
        if (req.getDateReception() != null) {
            e.setDateReception(req.getDateReception());
        }
        if (req.getCompteBancaireId() != null) {
            e.setCompteBancaireId(req.getCompteBancaireId());
        }
        if (req.getOperationBancaireId() != null) {
            e.setOperationBancaireId(req.getOperationBancaireId());
        }
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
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
    public void updateEntity(TrancheFinancement e, TrancheFinancementRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getConventionFinancementId() != null) {
            e.setConventionFinancementId(req.getConventionFinancementId());
        }
        if (req.getNumeroTranche() != null) {
            e.setNumeroTranche(req.getNumeroTranche());
        }
        e.setReferenceTranche(req.getReferenceTranche());
        e.setLibelle(req.getLibelle());
        if (req.getMontantPrevu() != null) {
            e.setMontantPrevu(req.getMontantPrevu());
        }
        if (req.getMontantRecu() != null) {
            e.setMontantRecu(req.getMontantRecu());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setDatePrevue(req.getDatePrevue());
        e.setDateReception(req.getDateReception());
        e.setCompteBancaireId(req.getCompteBancaireId());
        e.setOperationBancaireId(req.getOperationBancaireId());
        e.setPieceComptableId(req.getPieceComptableId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public TrancheFinancementResponse toResponse(TrancheFinancement e) {
        TrancheFinancementResponse r = new TrancheFinancementResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setConventionFinancementId(e.getConventionFinancementId());
        r.setNumeroTranche(e.getNumeroTranche());
        r.setReferenceTranche(e.getReferenceTranche());
        r.setLibelle(e.getLibelle());
        r.setMontantPrevu(e.getMontantPrevu());
        r.setMontantRecu(e.getMontantRecu());
        r.setDeviseId(e.getDeviseId());
        r.setDatePrevue(e.getDatePrevue());
        r.setDateReception(e.getDateReception());
        r.setCompteBancaireId(e.getCompteBancaireId());
        r.setOperationBancaireId(e.getOperationBancaireId());
        r.setPieceComptableId(e.getPieceComptableId());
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
    public OptionResponse toOption(TrancheFinancement e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(TrancheFinancement e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(TrancheFinancement e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(TrancheFinancement e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "PREVUE";
    }

    @Override
    public Long entiteOf(TrancheFinancement e) {
        return e.getEntiteId();
    }
}
