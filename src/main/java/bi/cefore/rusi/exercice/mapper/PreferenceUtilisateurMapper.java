// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.mapper;

import bi.cefore.rusi.exercice.dto.request.PreferenceUtilisateurRequest;
import bi.cefore.rusi.exercice.dto.response.PreferenceUtilisateurResponse;
import bi.cefore.rusi.exercice.entity.PreferenceUtilisateur;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour préférences utilisateurs.
 */
@Component
public class PreferenceUtilisateurMapper implements EntityMapper<PreferenceUtilisateur, PreferenceUtilisateurRequest, PreferenceUtilisateurResponse> {

    @Override
    public PreferenceUtilisateur toEntity(PreferenceUtilisateurRequest req) {
        PreferenceUtilisateur e = new PreferenceUtilisateur();
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getTheme() != null) {
            e.setTheme(req.getTheme());
        }
        return e;
    }

    @Override
    public void updateEntity(PreferenceUtilisateur e, PreferenceUtilisateurRequest req) {
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        e.setExerciceComptableId(req.getExerciceComptableId());
        e.setEntiteId(req.getEntiteId());
        if (req.getTheme() != null) {
            e.setTheme(req.getTheme());
        }
    }

    @Override
    public PreferenceUtilisateurResponse toResponse(PreferenceUtilisateur e) {
        PreferenceUtilisateurResponse r = new PreferenceUtilisateurResponse();
        r.setId(e.getId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setEntiteId(e.getEntiteId());
        r.setTheme(e.getTheme());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(PreferenceUtilisateur e) {
        return new OptionResponse(e.getId(), null, e.getTheme());
    }

    @Override
    public void applyDefaults(PreferenceUtilisateur e, AutoFillContext ctx) {
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(PreferenceUtilisateur e) {
        return e.getEntiteId();
    }
}
