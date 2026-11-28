// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.ventes.dto.request.FactureClientLigneRequest;
import bi.cefore.rusi.ventes.dto.response.FactureClientLigneResponse;
import bi.cefore.rusi.ventes.entity.FactureClientLigne;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour factures clients lignes.
 */
@Component
public class FactureClientLigneMapper implements EntityMapper<FactureClientLigne, FactureClientLigneRequest, FactureClientLigneResponse> {

    @Override
    public FactureClientLigne toEntity(FactureClientLigneRequest req) {
        FactureClientLigne e = new FactureClientLigne();
        if (req.getFactureClientId() != null) {
            e.setFactureClientId(req.getFactureClientId());
        }
        if (req.getCommandeClientLigneId() != null) {
            e.setCommandeClientLigneId(req.getCommandeClientLigneId());
        }
        if (req.getArticleVenduId() != null) {
            e.setArticleVenduId(req.getArticleVenduId());
        }
        if (req.getCatalogueServiceId() != null) {
            e.setCatalogueServiceId(req.getCatalogueServiceId());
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
        if (req.getRemise() != null) {
            e.setRemise(req.getRemise());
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
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(FactureClientLigne e, FactureClientLigneRequest req) {
        if (req.getFactureClientId() != null) {
            e.setFactureClientId(req.getFactureClientId());
        }
        e.setCommandeClientLigneId(req.getCommandeClientLigneId());
        e.setArticleVenduId(req.getArticleVenduId());
        e.setCatalogueServiceId(req.getCatalogueServiceId());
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
        if (req.getRemise() != null) {
            e.setRemise(req.getRemise());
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
        e.setCompteComptableId(req.getCompteComptableId());
        e.setObservation(req.getObservation());
    }

    @Override
    public FactureClientLigneResponse toResponse(FactureClientLigne e) {
        FactureClientLigneResponse r = new FactureClientLigneResponse();
        r.setId(e.getId());
        r.setFactureClientId(e.getFactureClientId());
        r.setCommandeClientLigneId(e.getCommandeClientLigneId());
        r.setArticleVenduId(e.getArticleVenduId());
        r.setCatalogueServiceId(e.getCatalogueServiceId());
        r.setDesignation(e.getDesignation());
        r.setQuantite(e.getQuantite());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setPrixUnitaire(e.getPrixUnitaire());
        r.setRemise(e.getRemise());
        r.setTauxTaxe(e.getTauxTaxe());
        r.setMontantHt(e.getMontantHt());
        r.setMontantTaxe(e.getMontantTaxe());
        r.setMontantTtc(e.getMontantTtc());
        r.setCompteComptableId(e.getCompteComptableId());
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
    public OptionResponse toOption(FactureClientLigne e) {
        return new OptionResponse(e.getId(), null, e.getDesignation());
    }

    @Override
    public void applyDefaults(FactureClientLigne e, AutoFillContext ctx) {

    }
}
