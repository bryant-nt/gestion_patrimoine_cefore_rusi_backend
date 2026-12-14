package bi.cefore.rusi.referentiel.service;

import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Comptes auxiliaires des tiers, comme dans Sage : chaque client ou fournisseur reçoit un numéro propre,
 * formé du compte collectif suivi d'un rang qui commence à 0, sans zéros de remplissage
 * (411 → 4110, 4111, … 4119, 41110 ; 412 → 4120 ; 401 → 4010…).
 */
@Service
public class CompteAuxiliaireService {

    private static final Logger LOG = LoggerFactory.getLogger(CompteAuxiliaireService.class);

    public enum Role {
        CLIENT("tiers_clients", "COMPTE_CLIENT", "41", "client"),
        FOURNISSEUR("tiers_fournisseurs", "COMPTE_FOURNISSEUR", "40", "fournisseur");

        final String table;
        final String parametre;
        final String racine;
        final String nom;

        Role(String table, String parametre, String racine, String nom) {
            this.table = table;
            this.parametre = parametre;
            this.racine = racine;
            this.nom = nom;
        }
    }

    /** Résultat d'une attribution. */
    public record Attribution(Long compteCollectifId, String compteAuxiliaire) {
    }

    private final JdbcTemplate jdbc;
    private final ParametreService parametres;

    public CompteAuxiliaireService(JdbcTemplate jdbc, ParametreService parametres) {
        this.jdbc = jdbc;
        this.parametres = parametres;
    }

    /** Compte collectif par défaut du rôle (paramètre COMPTE_CLIENT / COMPTE_FOURNISSEUR). */
    public Long collectifParDefaut(Role role) {
        return parametres.compte(null, role.parametre);
    }

    /**
     * Attribue (ou retrouve) le numéro auxiliaire d'un tiers sous un compte collectif.
     * Si le tiers a déjà un numéro sous ce collectif, il est conservé.
     */
    @Transactional
    public Attribution attribuer(Role role, Long tiersId, Long collectifId) {
        if (tiersId == null) {
            throw new BusinessException("TIERS", "Le tiers est obligatoire.");
        }
        Long collectif = collectifId != null ? collectifId : collectifParDefaut(role);
        List<Map<String, Object>> c = jdbc.queryForList("SELECT numero_compte, accepte_ecriture FROM comptes_comptables "
                + "WHERE id = ? AND deleted_at IS NULL FOR UPDATE", collectif);
        if (c.isEmpty()) {
            throw new BusinessException("COMPTE", "Compte collectif introuvable.");
        }
        String numero = (String) c.get(0).get("numero_compte");
        if (!numero.startsWith(role.racine)) {
            throw new BusinessException("COMPTE", "Le compte collectif d'un " + role.nom + " doit commencer par " + role.racine
                    + " (ex. " + role.racine + "1). Compte choisi : " + numero + ".");
        }
        List<String> existant = jdbc.queryForList("SELECT code_auxiliaire FROM auxiliaires_comptables WHERE compte_collectif_id = ? "
                + "AND tiers_id = ? AND deleted_at IS NULL", String.class, collectif, tiersId);
        String code;
        if (!existant.isEmpty()) {
            code = existant.get(0);
        } else {
            code = prochainNumero(numero);
            // une ancienne ligne supprimée bloquerait la clé unique (collectif, tiers) : on la réactive avec le nouveau numéro
            int n = jdbc.update("UPDATE auxiliaires_comptables SET code_auxiliaire = ?, libelle = ?, statut = 'ACTIF', deleted_at = NULL, "
                    + "updated_at = NOW(), updated_by = ? WHERE compte_collectif_id = ? AND tiers_id = ?",
                    code, nomTiers(tiersId), SecurityUtils.utilisateurIdCourant(), collectif, tiersId);
            if (n == 0) {
                jdbc.update("INSERT INTO auxiliaires_comptables (entite_id, compte_collectif_id, tiers_id, code_auxiliaire, libelle, statut, "
                        + "created_at, created_by) VALUES (NULL, ?, ?, ?, ?, 'ACTIF', NOW(), ?)",
                        collectif, tiersId, code, nomTiers(tiersId), SecurityUtils.utilisateurIdCourant());
            }
        }
        return new Attribution(collectif, code);
    }

    /** Retire un numéro auxiliaire (le rôle client/fournisseur est supprimé ou change de collectif). */
    @Transactional
    public void retirer(Long tiersId, Long collectifId) {
        if (tiersId == null || collectifId == null) {
            return;
        }
        jdbc.update("UPDATE auxiliaires_comptables SET deleted_at = NOW(), statut = 'INACTIF' WHERE tiers_id = ? AND compte_collectif_id = ? "
                + "AND deleted_at IS NULL", tiersId, collectifId);
    }

    /** Recalcule la liste des numéros auxiliaires affichée et recherchable sur la fiche tiers. */
    @Transactional
    public void rafraichirTiers(Long tiersId) {
        if (tiersId == null) {
            return;
        }
        List<String> codes = jdbc.queryForList("SELECT code_auxiliaire FROM auxiliaires_comptables WHERE tiers_id = ? AND deleted_at IS NULL "
                + "ORDER BY code_auxiliaire", String.class, tiersId);
        jdbc.update("UPDATE tiers SET comptes_auxiliaires = ? WHERE id = ?", codes.isEmpty() ? null : String.join(" ", codes), tiersId);
    }

    /** Comptes auxiliaires d'un tiers, avec leur compte collectif (pour la saisie). */
    @Transactional(readOnly = true)
    public List<Map<String, Object>> duTiers(Long tiersId) {
        return jdbc.queryForList("SELECT a.code_auxiliaire AS codeAuxiliaire, a.compte_collectif_id AS compteCollectifId, "
                + "c.numero_compte AS numeroCollectif, c.libelle AS libelleCollectif FROM auxiliaires_comptables a "
                + "JOIN comptes_comptables c ON c.id = a.compte_collectif_id WHERE a.tiers_id = ? AND a.deleted_at IS NULL "
                + "ORDER BY a.code_auxiliaire", tiersId);
    }

    /**
     * Compte collectif à utiliser pour un tiers dans les écritures générées automatiquement :
     * celui de sa fiche client/fournisseur, sinon le paramètre par défaut.
     */
    @Transactional(readOnly = true)
    public Long collectifDuTiers(Role role, Long tiersId) {
        if (tiersId != null) {
            List<Long> l = jdbc.queryForList("SELECT compte_collectif_id FROM " + role.table + " WHERE tiers_id = ? AND deleted_at IS NULL "
                    + "AND compte_collectif_id IS NOT NULL LIMIT 1", Long.class, tiersId);
            if (!l.isEmpty()) {
                return l.get(0);
            }
        }
        return collectifParDefaut(role);
    }

    /** État enregistré en base d'une fiche client/fournisseur (avant modification). */
    @Transactional(readOnly = true)
    public Map<String, Object> etatEnregistre(Role role, Long id) {
        List<Map<String, Object>> l = jdbc.queryForList("SELECT tiers_id, compte_collectif_id, compte_auxiliaire FROM " + role.table
                + " WHERE id = ?", id);
        return l.isEmpty() ? Map.of() : l.get(0);
    }

    /** Premier numéro libre : collectif + 0, 1, 2… (jamais un numéro déjà pris par un compte ou un autre tiers). */
    private String prochainNumero(String collectif) {
        for (long rang = 0; ; rang++) {
            String code = collectif + rang;
            Integer pris = jdbc.queryForObject("SELECT (SELECT COUNT(*) FROM auxiliaires_comptables WHERE code_auxiliaire = ?) "
                    + "+ (SELECT COUNT(*) FROM comptes_comptables c JOIN plans_comptables p ON p.id = c.plan_comptable_id "
                    + "WHERE c.numero_compte = ? AND c.deleted_at IS NULL AND p.est_actif = TRUE)", Integer.class, code, code);
            if (pris == null || pris == 0) {
                return code;
            }
        }
    }

    private String nomTiers(Long tiersId) {
        List<String> l = jdbc.queryForList("SELECT COALESCE(NULLIF(TRIM(denomination), ''), TRIM(CONCAT(nom, ' ', COALESCE(prenom, '')))) "
                + "FROM tiers WHERE id = ?", String.class, tiersId);
        if (l.isEmpty()) {
            throw new BusinessException("TIERS", "Tiers introuvable.");
        }
        String n = l.get(0);
        return n.length() > 200 ? n.substring(0, 200) : n;
    }

    /** Peu après le démarrage (puis chaque heure) : donne un numéro aux clients et fournisseurs qui n'en ont pas encore. */
    @Scheduled(initialDelay = 20_000, fixedDelay = 3_600_000)
    public void completerExistants() {
        for (Role role : Role.values()) {
            List<Map<String, Object>> l;
            try {
                l = jdbc.queryForList("SELECT id, tiers_id, compte_collectif_id FROM " + role.table
                        + " WHERE compte_auxiliaire IS NULL AND deleted_at IS NULL ORDER BY id");
            } catch (RuntimeException ex) {
                LOG.warn("Comptes auxiliaires non initialisés ({}) : {}", role.table, ex.getMessage());
                continue;
            }
            for (Map<String, Object> r : l) {
                try {
                    Long tiers = ((Number) r.get("tiers_id")).longValue();
                    Long coll = r.get("compte_collectif_id") == null ? null : ((Number) r.get("compte_collectif_id")).longValue();
                    Attribution a = attribuer(role, tiers, coll);
                    jdbc.update("UPDATE " + role.table + " SET compte_collectif_id = ?, compte_auxiliaire = ? WHERE id = ?",
                            a.compteCollectifId(), a.compteAuxiliaire(), r.get("id"));
                    rafraichirTiers(tiers);
                } catch (RuntimeException ex) {
                    LOG.warn("Compte auxiliaire non attribué ({} #{}) : {}", role.table, r.get("id"), ex.getMessage());
                }
            }
        }
    }
}
