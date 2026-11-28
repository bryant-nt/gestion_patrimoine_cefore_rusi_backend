// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.ventes.dto.request.CommandeClientLigneRequest;
import bi.cefore.rusi.ventes.dto.response.CommandeClientLigneResponse;
import bi.cefore.rusi.ventes.entity.CommandeClientLigne;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour commandes clients lignes.
 */
@Component
public class CommandeClientLigneMapper implements EntityMapper<CommandeClientLigne, CommandeClientLigneRequest, CommandeClientLigneResponse> {

    @Override
    public CommandeClientLigne toEntity(CommandeClientLigneRequest req) {
        CommandeClientLigne e = new CommandeClientLigne();
        if (req.getCommandeClientId() != null) {
            e.setCommandeClientId(req.getCommandeClientId());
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
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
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
        if (req.getQuantiteLivree() != null) {
            e.setQuantiteLivree(req.getQuantiteLivree());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(CommandeClientLigne e, CommandeClientLigneRequest req) {
        if (req.getCommandeClientId() != null) {
            e.setCommandeClientId(req.getCommandeClientId());
        }
        e.setArticleVenduId(req.getArticleVenduId());
        e.setCatalogueServiceId(req.getCatalogueServiceId());
        if (req.getDesignation() != null) {
            e.setDesignation(req.getDesignation());
        }
        e.setDescription(req.getDescription());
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
        if (req.getQuantiteLivree() != null) {
            e.setQuantiteLivree(req.getQuantiteLivree());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public CommandeClientLigneResponse toResponse(CommandeClientLigne e) {
        CommandeClientLigneResponse r = new CommandeClientLigneResponse();
        r.setId(e.getId());
        r.setCommandeClientId(e.getCommandeClientId());
        r.setArticleVenduId(e.getArticleVenduId());
        r.setCatalogueServiceId(e.getCatalogueServiceId());
        r.setDesignation(e.getDesignation());
        r.setDescription(e.getDescription());
        r.setQuantite(e.getQuantite());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setPrixUnitaire(e.getPrixUnitaire());
        r.setRemise(e.getRemise());
        r.setTauxTaxe(e.getTauxTaxe());
        r.setMontantHt(e.getMontantHt());
        r.setMontantTaxe(e.getMontantTaxe());
        r.setMontantTtc(e.getMontantTtc());
        r.setQuantiteLivree(e.getQuantiteLivree());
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
    public OptionResponse toOption(CommandeClientLigne e) {
        return new OptionResponse(e.getId(), null, e.getDesignation());
    }

    @Override
    public void applyDefaults(CommandeClientLigne e, AutoFillContext ctx) {

    }
}
