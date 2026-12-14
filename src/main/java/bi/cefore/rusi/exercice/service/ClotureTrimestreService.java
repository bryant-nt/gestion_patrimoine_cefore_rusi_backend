package bi.cefore.rusi.exercice.service;

import bi.cefore.rusi.referentiel.service.ParametreService;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Clôture des trimestres (périodes) budgétaires.
 * <ul>
 *   <li>Automatique : un trimestre OUVERTE dont la date de fin (+ DELAI_CLOTURE_TRIMESTRE_JOURS) est dépassée passe CLOTUREE.</li>
 *   <li>Manuelle : clôture anticipée, ou réouverture exceptionnelle (statut ROUVERTE, que la tâche automatique ne referme pas).</li>
 * </ul>
 * Chaque clôture est tracée dans clotures_budgetaires et historique_clotures.
 */
@Service
public class ClotureTrimestreService {

    private static final Logger LOG = LoggerFactory.getLogger(ClotureTrimestreService.class);

    private final JdbcTemplate jdbc;
    private final ParametreService parametres;

    public ClotureTrimestreService(JdbcTemplate jdbc, ParametreService parametres) {
        this.jdbc = jdbc;
        this.parametres = parametres;
    }

    /** Toutes les heures (et 2 minutes après le démarrage). */
    @Scheduled(fixedDelay = 3_600_000, initialDelay = 120_000)
    public void cloturerAutomatiquement() {
        try {
            int n = cloturerEchus(LocalDate.now());
            if (n > 0) {
                LOG.info("{} trimestre(s) budgétaire(s) clôturé(s) automatiquement", n);
            }
        } catch (RuntimeException e) {
            LOG.warn("Clôture automatique des trimestres impossible : {}", e.getMessage());
        }
    }

    @Transactional
    public int cloturerEchus(LocalDate aujourdHui) {
        int n = 0;
        for (Map<String, Object> p : jdbc.queryForList("SELECT p.id, p.libelle, p.date_fin, p.exercice_budgetaire_id, e.entite_id "
                + "FROM periodes_budgetaires p JOIN exercices_budgetaires e ON e.id = p.exercice_budgetaire_id "
                + "WHERE p.statut = 'OUVERTE' AND p.deleted_at IS NULL AND e.deleted_at IS NULL")) {
            Long entite = p.get("entite_id") == null ? null : ((Number) p.get("entite_id")).longValue();
            int delai = parametres.entier(entite, "DELAI_CLOTURE_TRIMESTRE_JOURS", 0);
            LocalDate fin = ((Date) p.get("date_fin")).toLocalDate();
            if (aujourdHui.isAfter(fin.plusDays(delai))) {
                cloturer(((Number) p.get("id")).longValue(), "Clôture automatique : fin du trimestre " + p.get("libelle"), null, "OUVERTE");
                n++;
            }
        }
        return n;
    }

    /** Clôture manuelle (anticipée, ou après une réouverture). */
    @Transactional
    public void cloturerManuellement(Long periodeId, String motif) {
        String st = statut(periodeId);
        if (!"OUVERTE".equals(st) && !"ROUVERTE".equals(st)) {
            throw new BusinessException("PERIODE_BUDGETAIRE", "Ce trimestre est déjà clôturé.");
        }
        cloturer(periodeId, motif == null || motif.isBlank() ? "Clôture manuelle" : motif, SecurityUtils.utilisateurIdCourant(), st);
    }

    /** Réouverture exceptionnelle : le trimestre reste ouvert jusqu'à sa clôture manuelle. */
    @Transactional
    public void rouvrir(Long periodeId, String motif) {
        if (motif == null || motif.isBlank()) {
            throw new BusinessException("MOTIF_OBLIGATOIRE", "Le motif de réouverture est obligatoire.");
        }
        Map<String, Object> p = periode(periodeId);
        if (!"CLOTUREE".equals(p.get("statut"))) {
            throw new BusinessException("PERIODE_BUDGETAIRE", "Seul un trimestre clôturé peut être rouvert.");
        }
        String stExercice = jdbc.queryForObject("SELECT statut FROM exercices_budgetaires WHERE id = ?", String.class, p.get("exercice_budgetaire_id"));
        if (!"OUVERT".equals(stExercice)) {
            throw new BusinessException("EXERCICE_BUDGETAIRE", "L'exercice budgétaire est clôturé : le trimestre ne peut pas être rouvert.");
        }
        jdbc.update("UPDATE periodes_budgetaires SET statut = 'ROUVERTE', updated_at = NOW() WHERE id = ?", periodeId);
        Long cloture = jdbc.queryForList("SELECT id FROM clotures_budgetaires WHERE exercice_budgetaire_id = ? AND observations = ? "
                + "AND deleted_at IS NULL ORDER BY id DESC LIMIT 1", Long.class, p.get("exercice_budgetaire_id"), cle(periodeId)).stream().findFirst().orElse(null);
        if (cloture != null) {
            jdbc.update("UPDATE clotures_budgetaires SET statut = 'ANNULE', updated_at = NOW() WHERE id = ?", cloture);
        }
        historique(cloture, "REOUVERTURE_TRIMESTRE", "CLOTUREE", "ROUVERTE", motif, SecurityUtils.utilisateurIdCourant());
    }

    private void cloturer(Long periodeId, String motif, Long utilisateur, String ancien) {
        Map<String, Object> p = periode(periodeId);
        jdbc.update("UPDATE periodes_budgetaires SET statut = 'CLOTUREE', updated_at = NOW() WHERE id = ?", periodeId);
        Long entite = jdbc.queryForList("SELECT entite_id FROM exercices_budgetaires WHERE id = ?", Long.class, p.get("exercice_budgetaire_id"))
                .stream().findFirst().orElse(null);
        jdbc.update("INSERT INTO clotures_budgetaires (exercice_budgetaire_id, entite_id, date_cloture, cloture_par, motif, statut, observations, created_at) "
                + "VALUES (?, ?, NOW(), ?, ?, 'ACTIF', ?, NOW())", p.get("exercice_budgetaire_id"), entite, utilisateur, motif, cle(periodeId));
        Long cloture = jdbc.queryForObject("SELECT LAST_INSERT_ID()", Long.class);
        historique(cloture, utilisateur == null ? "CLOTURE_AUTOMATIQUE_TRIMESTRE" : "CLOTURE_TRIMESTRE", ancien, "CLOTUREE", motif, utilisateur);
    }

    private void historique(Long cloture, String action, String ancien, String nouveau, String motif, Long utilisateur) {
        jdbc.update("INSERT INTO historique_clotures (cloture_budgetaire_id, utilisateur_id, action, ancien_statut, nouveau_statut, motif, date_action) "
                + "VALUES (?, ?, ?, ?, ?, ?, NOW())", cloture, utilisateur, action, ancien, nouveau, motif);
    }

    /** Repère technique reliant une ligne de clotures_budgetaires à son trimestre. */
    private static String cle(Long periodeId) {
        return "Période budgétaire #" + periodeId;
    }

    private String statut(Long periodeId) {
        return (String) periode(periodeId).get("statut");
    }

    private Map<String, Object> periode(Long periodeId) {
        List<Map<String, Object>> l = jdbc.queryForList("SELECT id, statut, exercice_budgetaire_id FROM periodes_budgetaires WHERE id = ? AND deleted_at IS NULL", periodeId);
        if (l.isEmpty()) {
            throw new BusinessException("PERIODE_BUDGETAIRE", "Trimestre introuvable.");
        }
        return l.get(0);
    }
}
