// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.mapper;

import bi.cefore.rusi.achats.dto.request.DemandeAchatLigneRequest;
import bi.cefore.rusi.achats.dto.response.DemandeAchatLigneResponse;
import bi.cefore.rusi.achats.entity.DemandeAchatLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour demandes achat lignes.
 */
@Component
public class DemandeAchatLigneMapper implements EntityMapper<DemandeAchatLigne, DemandeAchatLigneRequest, DemandeAchatLigneResponse> {

    @Override
    public DemandeAchatLigne toEntity(DemandeAchatLigneRequest req) {
        DemandeAchatLigne e = new DemandeAchatLigne();
        if (req.getDemandeAchatId() != null) {
            e.setDemandeAchatId(req.getDemandeAchatId());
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
        if (req.getQuantite() != null) {
            e.setQuantite(req.getQuantite());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getPrixUnitaireEstime() != null) {
            e.setPrixUnitaireEstime(req.getPrixUnitaireEstime());
        }
        if (req.getMontantEstime() != null) {
            e.setMontantEstime(req.getMontantEstime());
        }
        if (req.getBudgetId() != null) {
            e.setBudgetId(req.getBudgetId());
        }
        if (req.getLigneBudgetaireId() != null) {
            e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        }
        if (req.getProjetId() != null) {
            e.setProjetId(req.getProjetId());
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
    public void updateEntity(DemandeAchatLigne e, DemandeAchatLigneRequest req) {
        if (req.getDemandeAchatId() != null) {
            e.setDemandeAchatId(req.getDemandeAchatId());
        }
        e.setArticleId(req.getArticleId());
        if (req.getDesignation() != null) {
            e.setDesignation(req.getDesignation());
        }
        e.setDescription(req.getDescription());
        if (req.getQuantite() != null) {
            e.setQuantite(req.getQuantite());
        }
        e.setUniteMesureId(req.getUniteMesureId());
        if (req.getPrixUnitaireEstime() != null) {
            e.setPrixUnitaireEstime(req.getPrixUnitaireEstime());
        }
        if (req.getMontantEstime() != null) {
            e.setMontantEstime(req.getMontantEstime());
        }
        e.setBudgetId(req.getBudgetId());
        e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        e.setProjetId(req.getProjetId());
        e.setObservation(req.getObservation());
        if (req.getOrdreLigne() != null) {
            e.setOrdreLigne(req.getOrdreLigne());
        }
    }

    @Override
    public DemandeAchatLigneResponse toResponse(DemandeAchatLigne e) {
        DemandeAchatLigneResponse r = new DemandeAchatLigneResponse();
        r.setId(e.getId());
        r.setDemandeAchatId(e.getDemandeAchatId());
        r.setArticleId(e.getArticleId());
        r.setDesignation(e.getDesignation());
        r.setDescription(e.getDescription());
        r.setQuantite(e.getQuantite());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setPrixUnitaireEstime(e.getPrixUnitaireEstime());
        r.setMontantEstime(e.getMontantEstime());
        r.setBudgetId(e.getBudgetId());
        r.setLigneBudgetaireId(e.getLigneBudgetaireId());
        r.setProjetId(e.getProjetId());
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
    public OptionResponse toOption(DemandeAchatLigne e) {
        return new OptionResponse(e.getId(), null, e.getDesignation());
    }

    @Override
    public void applyDefaults(DemandeAchatLigne e, AutoFillContext ctx) {

    }
}
