// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.mapper;

import bi.cefore.rusi.achats.dto.request.FactureFournisseurLigneRequest;
import bi.cefore.rusi.achats.dto.response.FactureFournisseurLigneResponse;
import bi.cefore.rusi.achats.entity.FactureFournisseurLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour factures fournisseurs lignes.
 */
@Component
public class FactureFournisseurLigneMapper implements EntityMapper<FactureFournisseurLigne, FactureFournisseurLigneRequest, FactureFournisseurLigneResponse> {

    @Override
    public FactureFournisseurLigne toEntity(FactureFournisseurLigneRequest req) {
        FactureFournisseurLigne e = new FactureFournisseurLigne();
        if (req.getFactureFournisseurId() != null) {
            e.setFactureFournisseurId(req.getFactureFournisseurId());
        }
        if (req.getCommandeAchatLigneId() != null) {
            e.setCommandeAchatLigneId(req.getCommandeAchatLigneId());
        }
        if (req.getReceptionLigneId() != null) {
            e.setReceptionLigneId(req.getReceptionLigneId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        if (req.getDesignation() != null) {
            e.setDesignation(req.getDesignation());
        }
        if (req.getQuantite() != null) {
            e.setQuantite(req.getQuantite());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getPrixUnitaire() != null) {
            e.setPrixUnitaire(req.getPrixUnitaire());
        }
        if (req.getTauxTaxe() != null) {
            e.setTauxTaxe(req.getTauxTaxe());
        }
        if (req.getMontantHt() != null) {
            e.setMontantHt(req.getMontantHt());
        }
        if (req.getMontantTaxe() != null) {
            e.setMontantTaxe(req.getMontantTaxe());
        }
        if (req.getMontantTtc() != null) {
            e.setMontantTtc(req.getMontantTtc());
        }
        if (req.getLigneBudgetaireId() != null) {
            e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        }
        if (req.getProjetId() != null) {
            e.setProjetId(req.getProjetId());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        if (req.getOrdreLigne() != null) {
            e.setOrdreLigne(req.getOrdreLigne());
        }
        return e;
    }

    @Override
    public void updateEntity(FactureFournisseurLigne e, FactureFournisseurLigneRequest req) {
        if (req.getFactureFournisseurId() != null) {
            e.setFactureFournisseurId(req.getFactureFournisseurId());
        }
        e.setCommandeAchatLigneId(req.getCommandeAchatLigneId());
        e.setReceptionLigneId(req.getReceptionLigneId());
        e.setArticleId(req.getArticleId());
        if (req.getDesignation() != null) {
            e.setDesignation(req.getDesignation());
        }
        if (req.getQuantite() != null) {
            e.setQuantite(req.getQuantite());
        }
        e.setUniteMesureId(req.getUniteMesureId());
        if (req.getPrixUnitaire() != null) {
            e.setPrixUnitaire(req.getPrixUnitaire());
        }
        if (req.getTauxTaxe() != null) {
            e.setTauxTaxe(req.getTauxTaxe());
        }
        if (req.getMontantHt() != null) {
            e.setMontantHt(req.getMontantHt());
        }
        if (req.getMontantTaxe() != null) {
            e.setMontantTaxe(req.getMontantTaxe());
        }
        if (req.getMontantTtc() != null) {
            e.setMontantTtc(req.getMontantTtc());
        }
        e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        e.setProjetId(req.getProjetId());
        e.setCompteComptableId(req.getCompteComptableId());
        e.setObservation(req.getObservation());
        if (req.getOrdreLigne() != null) {
            e.setOrdreLigne(req.getOrdreLigne());
        }
    }

    @Override
    public FactureFournisseurLigneResponse toResponse(FactureFournisseurLigne e) {
        FactureFournisseurLigneResponse r = new FactureFournisseurLigneResponse();
        r.setId(e.getId());
        r.setFactureFournisseurId(e.getFactureFournisseurId());
        r.setCommandeAchatLigneId(e.getCommandeAchatLigneId());
        r.setReceptionLigneId(e.getReceptionLigneId());
        r.setArticleId(e.getArticleId());
        r.setDesignation(e.getDesignation());
        r.setQuantite(e.getQuantite());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setPrixUnitaire(e.getPrixUnitaire());
        r.setTauxTaxe(e.getTauxTaxe());
        r.setMontantHt(e.getMontantHt());
        r.setMontantTaxe(e.getMontantTaxe());
        r.setMontantTtc(e.getMontantTtc());
        r.setLigneBudgetaireId(e.getLigneBudgetaireId());
        r.setProjetId(e.getProjetId());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setObservation(e.getObservation());
        r.setOrdreLigne(e.getOrdreLigne());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(FactureFournisseurLigne e) {
        return new OptionResponse(e.getId(), null, e.getDesignation());
    }

    @Override
    public void applyDefaults(FactureFournisseurLigne e, AutoFillContext ctx) {

    }
}
