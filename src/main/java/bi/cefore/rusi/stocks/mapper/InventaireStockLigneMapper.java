// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.stocks.dto.request.InventaireStockLigneRequest;
import bi.cefore.rusi.stocks.dto.response.InventaireStockLigneResponse;
import bi.cefore.rusi.stocks.entity.InventaireStockLigne;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour inventaires stock lignes.
 */
@Component
public class InventaireStockLigneMapper implements EntityMapper<InventaireStockLigne, InventaireStockLigneRequest, InventaireStockLigneResponse> {

    @Override
    public InventaireStockLigne toEntity(InventaireStockLigneRequest req) {
        InventaireStockLigne e = new InventaireStockLigne();
        if (req.getInventaireStockId() != null) {
            e.setInventaireStockId(req.getInventaireStockId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        if (req.getEmplacementId() != null) {
            e.setEmplacementId(req.getEmplacementId());
        }
        if (req.getLotStockId() != null) {
            e.setLotStockId(req.getLotStockId());
        }
        if (req.getQuantiteTheorique() != null) {
            e.setQuantiteTheorique(req.getQuantiteTheorique());
        }
        if (req.getQuantitePhysique() != null) {
            e.setQuantitePhysique(req.getQuantitePhysique());
        }
        if (req.getEcartQuantite() != null) {
            e.setEcartQuantite(req.getEcartQuantite());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getMontantEcart() != null) {
            e.setMontantEcart(req.getMontantEcart());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getComptePar() != null) {
            e.setComptePar(req.getComptePar());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(InventaireStockLigne e, InventaireStockLigneRequest req) {
        if (req.getInventaireStockId() != null) {
            e.setInventaireStockId(req.getInventaireStockId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        e.setEmplacementId(req.getEmplacementId());
        e.setLotStockId(req.getLotStockId());
        if (req.getQuantiteTheorique() != null) {
            e.setQuantiteTheorique(req.getQuantiteTheorique());
        }
        if (req.getQuantitePhysique() != null) {
            e.setQuantitePhysique(req.getQuantitePhysique());
        }
        if (req.getEcartQuantite() != null) {
            e.setEcartQuantite(req.getEcartQuantite());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getMontantEcart() != null) {
            e.setMontantEcart(req.getMontantEcart());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        e.setComptePar(req.getComptePar());
        e.setObservation(req.getObservation());
    }

    @Override
    public InventaireStockLigneResponse toResponse(InventaireStockLigne e) {
        InventaireStockLigneResponse r = new InventaireStockLigneResponse();
        r.setId(e.getId());
        r.setInventaireStockId(e.getInventaireStockId());
        r.setArticleId(e.getArticleId());
        r.setEmplacementId(e.getEmplacementId());
        r.setLotStockId(e.getLotStockId());
        r.setQuantiteTheorique(e.getQuantiteTheorique());
        r.setQuantitePhysique(e.getQuantitePhysique());
        r.setEcartQuantite(e.getEcartQuantite());
        r.setCoutUnitaire(e.getCoutUnitaire());
        r.setMontantEcart(e.getMontantEcart());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setComptePar(e.getComptePar());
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
    public OptionResponse toOption(InventaireStockLigne e) {
        return new OptionResponse(e.getId(), null, e.getObservation());
    }

    @Override
    public void applyDefaults(InventaireStockLigne e, AutoFillContext ctx) {
        if (e.getComptePar() == null) {
            e.setComptePar(ctx.utilisateurId());
        }
    }
}
