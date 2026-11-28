// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.PieceComptableLigneRequest;
import bi.cefore.rusi.comptabilite.dto.response.PieceComptableLigneResponse;
import bi.cefore.rusi.comptabilite.entity.PieceComptableLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour pièces comptables lignes.
 */
@Component
public class PieceComptableLigneMapper implements EntityMapper<PieceComptableLigne, PieceComptableLigneRequest, PieceComptableLigneResponse> {

    @Override
    public PieceComptableLigne toEntity(PieceComptableLigneRequest req) {
        PieceComptableLigne e = new PieceComptableLigne();
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getAxeAnalytiqueId() != null) {
            e.setAxeAnalytiqueId(req.getAxeAnalytiqueId());
        }
        if (req.getProjetId() != null) {
            e.setProjetId(req.getProjetId());
        }
        if (req.getCentreCoutId() != null) {
            e.setCentreCoutId(req.getCentreCoutId());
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
        if (req.getMontantDeviseOrigine() != null) {
            e.setMontantDeviseOrigine(req.getMontantDeviseOrigine());
        }
        if (req.getTauxChange() != null) {
            e.setTauxChange(req.getTauxChange());
        }
        if (req.getReference() != null) {
            e.setReference(req.getReference());
        }
        if (req.getOrdreLigne() != null) {
            e.setOrdreLigne(req.getOrdreLigne());
        }
        if (req.getCodeLettrage() != null) {
            e.setCodeLettrage(req.getCodeLettrage());
        }
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
        }
        if (req.getQuantite() != null) {
            e.setQuantite(req.getQuantite());
        }
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        return e;
    }

    @Override
    public void updateEntity(PieceComptableLigne e, PieceComptableLigneRequest req) {
        e.setPieceComptableId(req.getPieceComptableId());
        e.setCompteComptableId(req.getCompteComptableId());
        e.setTiersId(req.getTiersId());
        e.setDeviseId(req.getDeviseId());
        e.setAxeAnalytiqueId(req.getAxeAnalytiqueId());
        e.setProjetId(req.getProjetId());
        e.setCentreCoutId(req.getCentreCoutId());
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDebit() != null) {
            e.setDebit(req.getDebit());
        }
        if (req.getCredit() != null) {
            e.setCredit(req.getCredit());
        }
        e.setMontantDeviseOrigine(req.getMontantDeviseOrigine());
        e.setTauxChange(req.getTauxChange());
        e.setReference(req.getReference());
        if (req.getOrdreLigne() != null) {
            e.setOrdreLigne(req.getOrdreLigne());
        }
        e.setCodeLettrage(req.getCodeLettrage());
        e.setDateEcheance(req.getDateEcheance());
        e.setQuantite(req.getQuantite());
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
    }

    @Override
    public PieceComptableLigneResponse toResponse(PieceComptableLigne e) {
        PieceComptableLigneResponse r = new PieceComptableLigneResponse();
        r.setId(e.getId());
        r.setPieceComptableId(e.getPieceComptableId());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setTiersId(e.getTiersId());
        r.setDeviseId(e.getDeviseId());
        r.setAxeAnalytiqueId(e.getAxeAnalytiqueId());
        r.setProjetId(e.getProjetId());
        r.setCentreCoutId(e.getCentreCoutId());
        r.setLibelle(e.getLibelle());
        r.setDebit(e.getDebit());
        r.setCredit(e.getCredit());
        r.setMontantDeviseOrigine(e.getMontantDeviseOrigine());
        r.setTauxChange(e.getTauxChange());
        r.setReference(e.getReference());
        r.setOrdreLigne(e.getOrdreLigne());
        r.setCodeLettrage(e.getCodeLettrage());
        r.setDateEcheance(e.getDateEcheance());
        r.setQuantite(e.getQuantite());
        r.setEntiteId(e.getEntiteId());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(PieceComptableLigne e) {
        return new OptionResponse(e.getId(), e.getReference(), e.getLibelle());
    }

    @Override
    public void applyDefaults(PieceComptableLigne e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(PieceComptableLigne e) {
        return e.getEntiteId();
    }
}
