// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.tresorerie.dto.request.ReleveBancaireLigneRequest;
import bi.cefore.rusi.tresorerie.dto.response.ReleveBancaireLigneResponse;
import bi.cefore.rusi.tresorerie.entity.ReleveBancaireLigne;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour relevés bancaires lignes.
 */
@Component
public class ReleveBancaireLigneMapper implements EntityMapper<ReleveBancaireLigne, ReleveBancaireLigneRequest, ReleveBancaireLigneResponse> {

    @Override
    public ReleveBancaireLigne toEntity(ReleveBancaireLigneRequest req) {
        ReleveBancaireLigne e = new ReleveBancaireLigne();
        if (req.getReleveBancaireId() != null) {
            e.setReleveBancaireId(req.getReleveBancaireId());
        }
        if (req.getNumeroLigne() != null) {
            e.setNumeroLigne(req.getNumeroLigne());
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
        if (req.getDebit() != null) {
            e.setDebit(req.getDebit());
        }
        if (req.getCredit() != null) {
            e.setCredit(req.getCredit());
        }
        if (req.getSolde() != null) {
            e.setSolde(req.getSolde());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getEmpreinteOperation() != null) {
            e.setEmpreinteOperation(req.getEmpreinteOperation());
        }
        if (req.getStatutRapprochement() != null) {
            e.setStatutRapprochement(req.getStatutRapprochement());
        }
        return e;
    }

    @Override
    public void updateEntity(ReleveBancaireLigne e, ReleveBancaireLigneRequest req) {
        e.setReleveBancaireId(req.getReleveBancaireId());
        if (req.getNumeroLigne() != null) {
            e.setNumeroLigne(req.getNumeroLigne());
        }
        if (req.getDateOperation() != null) {
            e.setDateOperation(req.getDateOperation());
        }
        e.setDateValeur(req.getDateValeur());
        e.setReferenceBanque(req.getReferenceBanque());
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDebit() != null) {
            e.setDebit(req.getDebit());
        }
        if (req.getCredit() != null) {
            e.setCredit(req.getCredit());
        }
        e.setSolde(req.getSolde());
        e.setDeviseId(req.getDeviseId());
        e.setEmpreinteOperation(req.getEmpreinteOperation());
        if (req.getStatutRapprochement() != null) {
            e.setStatutRapprochement(req.getStatutRapprochement());
        }
    }

    @Override
    public ReleveBancaireLigneResponse toResponse(ReleveBancaireLigne e) {
        ReleveBancaireLigneResponse r = new ReleveBancaireLigneResponse();
        r.setId(e.getId());
        r.setReleveBancaireId(e.getReleveBancaireId());
        r.setNumeroLigne(e.getNumeroLigne());
        r.setDateOperation(e.getDateOperation());
        r.setDateValeur(e.getDateValeur());
        r.setReferenceBanque(e.getReferenceBanque());
        r.setLibelle(e.getLibelle());
        r.setDebit(e.getDebit());
        r.setCredit(e.getCredit());
        r.setSolde(e.getSolde());
        r.setDeviseId(e.getDeviseId());
        r.setEmpreinteOperation(e.getEmpreinteOperation());
        r.setStatutRapprochement(e.getStatutRapprochement());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ReleveBancaireLigne e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(ReleveBancaireLigne e, AutoFillContext ctx) {
        if (e.getDateOperation() == null) {
            e.setDateOperation(java.time.LocalDate.now());
        }
    }
}
