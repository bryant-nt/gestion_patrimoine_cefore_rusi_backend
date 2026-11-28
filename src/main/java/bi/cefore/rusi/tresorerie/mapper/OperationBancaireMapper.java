// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.tresorerie.dto.request.OperationBancaireRequest;
import bi.cefore.rusi.tresorerie.dto.response.OperationBancaireResponse;
import bi.cefore.rusi.tresorerie.entity.OperationBancaire;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour opérations bancaires.
 */
@Component
public class OperationBancaireMapper implements EntityMapper<OperationBancaire, OperationBancaireRequest, OperationBancaireResponse> {

    @Override
    public OperationBancaire toEntity(OperationBancaireRequest req) {
        OperationBancaire e = new OperationBancaire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCompteBancaireId() != null) {
            e.setCompteBancaireId(req.getCompteBancaireId());
        }
        if (req.getReleveBancaireLigneId() != null) {
            e.setReleveBancaireLigneId(req.getReleveBancaireLigneId());
        }
        if (req.getPaiementId() != null) {
            e.setPaiementId(req.getPaiementId());
        }
        if (req.getDateOperation() != null) {
            e.setDateOperation(req.getDateOperation());
        }
        if (req.getDateValeur() != null) {
            e.setDateValeur(req.getDateValeur());
        }
        if (req.getReferenceBanque() != null) {
            e.setReferenceBanque(req.getReferenceBanque());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeOperation() != null) {
            e.setTypeOperation(req.getTypeOperation());
        }
        if (req.getSens() != null) {
            e.setSens(req.getSens());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getFraisBancaires() != null) {
            e.setFraisBancaires(req.getFraisBancaires());
        }
        if (req.getStatutRapprochement() != null) {
            e.setStatutRapprochement(req.getStatutRapprochement());
        }
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
        }
        return e;
    }

    @Override
    public void updateEntity(OperationBancaire e, OperationBancaireRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setCompteBancaireId(req.getCompteBancaireId());
        e.setReleveBancaireLigneId(req.getReleveBancaireLigneId());
        e.setPaiementId(req.getPaiementId());
        if (req.getDateOperation() != null) {
            e.setDateOperation(req.getDateOperation());
        }
        e.setDateValeur(req.getDateValeur());
        e.setReferenceBanque(req.getReferenceBanque());
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeOperation() != null) {
            e.setTypeOperation(req.getTypeOperation());
        }
        if (req.getSens() != null) {
            e.setSens(req.getSens());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getFraisBancaires() != null) {
            e.setFraisBancaires(req.getFraisBancaires());
        }
        if (req.getStatutRapprochement() != null) {
            e.setStatutRapprochement(req.getStatutRapprochement());
        }
        e.setPieceComptableId(req.getPieceComptableId());
    }

    @Override
    public OperationBancaireResponse toResponse(OperationBancaire e) {
        OperationBancaireResponse r = new OperationBancaireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCompteBancaireId(e.getCompteBancaireId());
        r.setReleveBancaireLigneId(e.getReleveBancaireLigneId());
        r.setPaiementId(e.getPaiementId());
        r.setDateOperation(e.getDateOperation());
        r.setDateValeur(e.getDateValeur());
        r.setReferenceBanque(e.getReferenceBanque());
        r.setLibelle(e.getLibelle());
        r.setTypeOperation(e.getTypeOperation());
        r.setSens(e.getSens());
        r.setMontant(e.getMontant());
        r.setDeviseId(e.getDeviseId());
        r.setFraisBancaires(e.getFraisBancaires());
        r.setStatutRapprochement(e.getStatutRapprochement());
        r.setPieceComptableId(e.getPieceComptableId());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(OperationBancaire e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(OperationBancaire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateOperation() == null) {
            e.setDateOperation(java.time.LocalDate.now());
        }
    }

    @Override
    public Long entiteOf(OperationBancaire e) {
        return e.getEntiteId();
    }
}
