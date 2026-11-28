// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.mapper;

import bi.cefore.rusi.exercice.dto.request.HistoriqueClotureRequest;
import bi.cefore.rusi.exercice.dto.response.HistoriqueClotureResponse;
import bi.cefore.rusi.exercice.entity.HistoriqueCloture;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour historique clôtures.
 */
@Component
public class HistoriqueClotureMapper implements EntityMapper<HistoriqueCloture, HistoriqueClotureRequest, HistoriqueClotureResponse> {

    @Override
    public HistoriqueCloture toEntity(HistoriqueClotureRequest req) {
        HistoriqueCloture e = new HistoriqueCloture();
        if (req.getClotureBudgetaireId() != null) {
            e.setClotureBudgetaireId(req.getClotureBudgetaireId());
        }
        if (req.getClotureComptableId() != null) {
            e.setClotureComptableId(req.getClotureComptableId());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getAction() != null) {
            e.setAction(req.getAction());
        }
        if (req.getAncienStatut() != null) {
            e.setAncienStatut(req.getAncienStatut());
        }
        if (req.getNouveauStatut() != null) {
            e.setNouveauStatut(req.getNouveauStatut());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getDateAction() != null) {
            e.setDateAction(req.getDateAction());
        }
        if (req.getAdresseIp() != null) {
            e.setAdresseIp(req.getAdresseIp());
        }
        return e;
    }

    @Override
    public void updateEntity(HistoriqueCloture e, HistoriqueClotureRequest req) {
        e.setClotureBudgetaireId(req.getClotureBudgetaireId());
        e.setClotureComptableId(req.getClotureComptableId());
        e.setUtilisateurId(req.getUtilisateurId());
        if (req.getAction() != null) {
            e.setAction(req.getAction());
        }
        e.setAncienStatut(req.getAncienStatut());
        e.setNouveauStatut(req.getNouveauStatut());
        e.setMotif(req.getMotif());
        if (req.getDateAction() != null) {
            e.setDateAction(req.getDateAction());
        }
        e.setAdresseIp(req.getAdresseIp());
    }

    @Override
    public HistoriqueClotureResponse toResponse(HistoriqueCloture e) {
        HistoriqueClotureResponse r = new HistoriqueClotureResponse();
        r.setId(e.getId());
        r.setClotureBudgetaireId(e.getClotureBudgetaireId());
        r.setClotureComptableId(e.getClotureComptableId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setAction(e.getAction());
        r.setAncienStatut(e.getAncienStatut());
        r.setNouveauStatut(e.getNouveauStatut());
        r.setMotif(e.getMotif());
        r.setDateAction(e.getDateAction());
        r.setAdresseIp(e.getAdresseIp());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(HistoriqueCloture e) {
        return new OptionResponse(e.getId(), null, e.getAction());
    }

    @Override
    public void applyDefaults(HistoriqueCloture e, AutoFillContext ctx) {
        if (e.getDateAction() == null) {
            e.setDateAction(LocalDateTime.now());
        }
    }
}
