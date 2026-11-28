package bi.cefore.rusi.exercice.service;

import bi.cefore.rusi.security.authentication.CustomUserDetails;
import bi.cefore.rusi.shared.exception.AccessDeniedBusinessException;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Contexte global de travail (sélecteur de l'en-tête) : entités autorisées, exercices comptables et budgétaires,
 * mémorisation du dernier choix dans preferences_utilisateurs.
 */
@Service
public class ContexteExerciceService {

    private final JdbcTemplate jdbc;

    public ContexteExerciceService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Map<String, Object> contexte() {
        CustomUserDetails u = SecurityUtils.utilisateurCourant();
        if (u == null) {
            throw new AccessDeniedBusinessException("Authentification requise");
        }
        List<Map<String, Object>> entites;
        if (u.isToutesEntites()) {
            entites = jdbc.queryForList("SELECT id, code, nom, sigle, devise_base_id FROM entites WHERE deleted_at IS NULL AND statut = 'ACTIF' ORDER BY nom");
        } else {
            entites = new ArrayList<>();
            for (Long id : u.getEntitesAutorisees()) {
                entites.addAll(jdbc.queryForList("SELECT id, code, nom, sigle, devise_base_id FROM entites WHERE id = ? AND deleted_at IS NULL", id));
            }
        }
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("entites", entites);
        r.put("exercicesComptables", jdbc.queryForList("SELECT id, entite_id, code, libelle, date_debut, date_fin, statut, exercice_budgetaire_id FROM exercices_comptables "
                + "WHERE deleted_at IS NULL ORDER BY date_debut DESC"));
        r.put("exercicesBudgetaires", jdbc.queryForList("SELECT id, entite_id, code, libelle, date_debut, date_fin, statut FROM exercices_budgetaires "
                + "WHERE deleted_at IS NULL ORDER BY date_debut DESC"));
        r.put("preference", jdbc.queryForList("SELECT entite_id, exercice_comptable_id, exercice_budgetaire_id, theme FROM preferences_utilisateurs WHERE utilisateur_id = ? "
                + "AND deleted_at IS NULL ORDER BY updated_at DESC, id DESC LIMIT 1", u.getId()).stream().findFirst().orElse(null));
        r.put("devises", jdbc.queryForList("SELECT id, code, symbole, nombre_decimales FROM devises WHERE deleted_at IS NULL"));
        return r;
    }

    @Transactional
    public void memoriser(Long entiteId, Long exerciceComptableId, Long exerciceBudgetaireId, String theme) {
        Long u = SecurityUtils.utilisateurIdCourant();
        int n = jdbc.update("UPDATE preferences_utilisateurs SET exercice_comptable_id = ?, exercice_budgetaire_id = ?, theme = COALESCE(?, theme), updated_at = NOW() "
                + "WHERE utilisateur_id = ? AND entite_id <=> ?", exerciceComptableId, exerciceBudgetaireId, theme, u, entiteId);
        if (n == 0) {
            jdbc.update("INSERT INTO preferences_utilisateurs (utilisateur_id, entite_id, exercice_comptable_id, exercice_budgetaire_id, theme, updated_at, created_at) "
                    + "VALUES (?,?,?,?,?,NOW(),NOW())", u, entiteId, exerciceComptableId, exerciceBudgetaireId, theme == null ? "clair" : theme);
        }
    }
}
