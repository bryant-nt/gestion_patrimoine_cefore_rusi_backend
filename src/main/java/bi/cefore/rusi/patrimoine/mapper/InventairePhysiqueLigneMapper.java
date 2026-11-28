// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.mapper;

import bi.cefore.rusi.patrimoine.dto.request.InventairePhysiqueLigneRequest;
import bi.cefore.rusi.patrimoine.dto.response.InventairePhysiqueLigneResponse;
import bi.cefore.rusi.patrimoine.entity.InventairePhysiqueLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour inventaires physiques lignes.
 */
@Component
public class InventairePhysiqueLigneMapper implements EntityMapper<InventairePhysiqueLigne, InventairePhysiqueLigneRequest, InventairePhysiqueLigneResponse> {

    @Override
    public InventairePhysiqueLigne toEntity(InventairePhysiqueLigneRequest req) {
        InventairePhysiqueLigne e = new InventairePhysiqueLigne();
        if (req.getInventairePhysiqueId() != null) {
            e.setInventairePhysiqueId(req.getInventairePhysiqueId());
        }
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        if (req.getServiceId() != null) {
            e.setServiceId(req.getServiceId());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getLieuTheorique() != null) {
            e.setLieuTheorique(req.getLieuTheorique());
        }
        if (req.getLieuConstate() != null) {
            e.setLieuConstate(req.getLieuConstate());
        }
        if (req.getEtatTheorique() != null) {
            e.setEtatTheorique(req.getEtatTheorique());
        }
        if (req.getEtatConstate() != null) {
            e.setEtatConstate(req.getEtatConstate());
        }
        if (req.getBienPresent() != null) {
            e.setBienPresent(req.getBienPresent());
        }
        if (req.getNumeroSerieConstate() != null) {
            e.setNumeroSerieConstate(req.getNumeroSerieConstate());
        }
        if (req.getEcartConstate() != null) {
            e.setEcartConstate(req.getEcartConstate());
        }
        if (req.getControlePar() != null) {
            e.setControlePar(req.getControlePar());
        }
        if (req.getDateControle() != null) {
            e.setDateControle(req.getDateControle());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(InventairePhysiqueLigne e, InventairePhysiqueLigneRequest req) {
        if (req.getInventairePhysiqueId() != null) {
            e.setInventairePhysiqueId(req.getInventairePhysiqueId());
        }
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        e.setServiceId(req.getServiceId());
        e.setUtilisateurId(req.getUtilisateurId());
        e.setLieuTheorique(req.getLieuTheorique());
        e.setLieuConstate(req.getLieuConstate());
        e.setEtatTheorique(req.getEtatTheorique());
        e.setEtatConstate(req.getEtatConstate());
        if (req.getBienPresent() != null) {
            e.setBienPresent(req.getBienPresent());
        }
        e.setNumeroSerieConstate(req.getNumeroSerieConstate());
        e.setEcartConstate(req.getEcartConstate());
        if (req.getControlePar() != null) {
            e.setControlePar(req.getControlePar());
        }
        if (req.getDateControle() != null) {
            e.setDateControle(req.getDateControle());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public InventairePhysiqueLigneResponse toResponse(InventairePhysiqueLigne e) {
        InventairePhysiqueLigneResponse r = new InventairePhysiqueLigneResponse();
        r.setId(e.getId());
        r.setInventairePhysiqueId(e.getInventairePhysiqueId());
        r.setImmobilisationId(e.getImmobilisationId());
        r.setServiceId(e.getServiceId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setLieuTheorique(e.getLieuTheorique());
        r.setLieuConstate(e.getLieuConstate());
        r.setEtatTheorique(e.getEtatTheorique());
        r.setEtatConstate(e.getEtatConstate());
        r.setBienPresent(e.getBienPresent());
        r.setNumeroSerieConstate(e.getNumeroSerieConstate());
        r.setEcartConstate(e.getEcartConstate());
        r.setControlePar(e.getControlePar());
        r.setDateControle(e.getDateControle());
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
    public OptionResponse toOption(InventairePhysiqueLigne e) {
        return new OptionResponse(e.getId(), e.getNumeroSerieConstate(), e.getNumeroSerieConstate());
    }

    @Override
    public void applyDefaults(InventairePhysiqueLigne e, AutoFillContext ctx) {
        if (e.getControlePar() == null) {
            e.setControlePar(ctx.utilisateurId());
        }
        if (e.getDateControle() == null) {
            e.setDateControle(LocalDateTime.now());
        }
    }
}
