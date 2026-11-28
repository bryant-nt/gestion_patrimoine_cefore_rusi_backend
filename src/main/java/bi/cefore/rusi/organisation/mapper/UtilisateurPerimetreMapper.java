// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.UtilisateurPerimetreRequest;
import bi.cefore.rusi.organisation.dto.response.UtilisateurPerimetreResponse;
import bi.cefore.rusi.organisation.entity.UtilisateurPerimetre;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour utilisateur périmètres.
 */
@Component
public class UtilisateurPerimetreMapper implements EntityMapper<UtilisateurPerimetre, UtilisateurPerimetreRequest, UtilisateurPerimetreResponse> {

    @Override
    public UtilisateurPerimetre toEntity(UtilisateurPerimetreRequest req) {
        UtilisateurPerimetre e = new UtilisateurPerimetre();
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getServiceId() != null) {
            e.setServiceId(req.getServiceId());
        }
        if (req.getProjetId() != null) {
            e.setProjetId(req.getProjetId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getTypePerimetre() != null) {
            e.setTypePerimetre(req.getTypePerimetre());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        return e;
    }

    @Override
    public void updateEntity(UtilisateurPerimetre e, UtilisateurPerimetreRequest req) {
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        e.setEntiteId(req.getEntiteId());
        e.setServiceId(req.getServiceId());
        e.setProjetId(req.getProjetId());
        e.setExerciceComptableId(req.getExerciceComptableId());
        e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        if (req.getTypePerimetre() != null) {
            e.setTypePerimetre(req.getTypePerimetre());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
    }

    @Override
    public UtilisateurPerimetreResponse toResponse(UtilisateurPerimetre e) {
        UtilisateurPerimetreResponse r = new UtilisateurPerimetreResponse();
        r.setId(e.getId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setEntiteId(e.getEntiteId());
        r.setServiceId(e.getServiceId());
        r.setProjetId(e.getProjetId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setTypePerimetre(e.getTypePerimetre());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(UtilisateurPerimetre e) {
        return new OptionResponse(e.getId(), null, e.getTypePerimetre());
    }

    @Override
    public void applyDefaults(UtilisateurPerimetre e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getDateDebut() == null) {
            e.setDateDebut(LocalDateTime.now());
        }
    }

    @Override
    public Long entiteOf(UtilisateurPerimetre e) {
        return e.getEntiteId();
    }
}
