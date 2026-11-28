// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.mapper;

import bi.cefore.rusi.achats.dto.request.CommandeAchatLigneRequest;
import bi.cefore.rusi.achats.dto.response.CommandeAchatLigneResponse;
import bi.cefore.rusi.achats.entity.CommandeAchatLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour commandes achat lignes.
 */
@Component
public class CommandeAchatLigneMapper implements EntityMapper<CommandeAchatLigne, CommandeAchatLigneRequest, CommandeAchatLigneResponse> {

    @Override
    public CommandeAchatLigne toEntity(CommandeAchatLigneRequest req) {
        CommandeAchatLigne e = new CommandeAchatLigne();
        if (req.getCommandeAchatId() != null) {
            e.setCommandeAchatId(req.getCommandeAchatId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        if (req.getDesignation() != null) {
            e.setDesignation(req.getDesignation());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getQuantiteCommandee() != null) {
            e.setQuantiteCommandee(req.getQuantiteCommandee());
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
        if (req.getQuantiteRecue() != null) {
            e.setQuantiteRecue(req.getQuantiteRecue());
        }
        if (req.getQuantiteFacturee() != null) {
            e.setQuantiteFacturee(req.getQuantiteFacturee());
        }
        if (req.getLigneBudgetaireId() != null) {
            e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        }
        if (req.getProjetId() != null) {
            e.setProjetId(req.getProjetId());
        }
        if (req.getOrdreLigne() != null) {
            e.setOrdreLigne(req.getOrdreLigne());
        }
        return e;
    }

    @Override
    public void updateEntity(CommandeAchatLigne e, CommandeAchatLigneRequest req) {
        if (req.getCommandeAchatId() != null) {
            e.setCommandeAchatId(req.getCommandeAchatId());
        }
        e.setArticleId(req.getArticleId());
        if (req.getDesignation() != null) {
            e.setDesignation(req.getDesignation());
        }
        e.setDescription(req.getDescription());
        if (req.getQuantiteCommandee() != null) {
            e.setQuantiteCommandee(req.getQuantiteCommandee());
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
        if (req.getQuantiteRecue() != null) {
            e.setQuantiteRecue(req.getQuantiteRecue());
        }
        if (req.getQuantiteFacturee() != null) {
            e.setQuantiteFacturee(req.getQuantiteFacturee());
        }
        e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        e.setProjetId(req.getProjetId());
        if (req.getOrdreLigne() != null) {
            e.setOrdreLigne(req.getOrdreLigne());
        }
    }

    @Override
    public CommandeAchatLigneResponse toResponse(CommandeAchatLigne e) {
        CommandeAchatLigneResponse r = new CommandeAchatLigneResponse();
        r.setId(e.getId());
        r.setCommandeAchatId(e.getCommandeAchatId());
        r.setArticleId(e.getArticleId());
        r.setDesignation(e.getDesignation());
        r.setDescription(e.getDescription());
        r.setQuantiteCommandee(e.getQuantiteCommandee());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setPrixUnitaire(e.getPrixUnitaire());
        r.setTauxTaxe(e.getTauxTaxe());
        r.setMontantHt(e.getMontantHt());
        r.setMontantTaxe(e.getMontantTaxe());
        r.setMontantTtc(e.getMontantTtc());
        r.setQuantiteRecue(e.getQuantiteRecue());
        r.setQuantiteFacturee(e.getQuantiteFacturee());
        r.setLigneBudgetaireId(e.getLigneBudgetaireId());
        r.setProjetId(e.getProjetId());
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
    public OptionResponse toOption(CommandeAchatLigne e) {
        return new OptionResponse(e.getId(), null, e.getDesignation());
    }

    @Override
    public void applyDefaults(CommandeAchatLigne e, AutoFillContext ctx) {

    }
}
