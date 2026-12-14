package bi.cefore.rusi.referentiel.service;

import bi.cefore.rusi.shared.exception.BusinessException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * Lecture des paramètres système (comptes par défaut, journaux, règles) avec cache court.
 * Un paramètre propre à l'entité l'emporte sur le paramètre global.
 */
@Service
public class ParametreService {

    private static final long TTL = 60_000;
    private final JdbcTemplate jdbc;
    private final Map<String, Object[]> cache = new ConcurrentHashMap<>();

    public ParametreService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public String valeur(Long entiteId, String code, String defaut) {
        String k = entiteId + ":" + code;
        Object[] c = cache.get(k);
        long now = System.currentTimeMillis();
        if (c != null && now - (Long) c[0] < TTL) {
            return c[1] == null ? defaut : (String) c[1];
        }
        List<String> v = jdbc.queryForList("SELECT valeur FROM parametres_systeme WHERE code = ? AND deleted_at IS NULL "
                + "AND (entite_id = ? OR entite_id IS NULL) ORDER BY entite_id IS NULL, id LIMIT 1", String.class, code, entiteId);
        String r = v.isEmpty() ? null : v.get(0);
        cache.put(k, new Object[] {now, r});
        return r == null ? defaut : r;
    }

    public boolean booleen(Long entiteId, String code, boolean defaut) {
        String v = valeur(entiteId, code, null);
        return v == null ? defaut : ("true".equalsIgnoreCase(v) || "1".equals(v) || "oui".equalsIgnoreCase(v));
    }

    public int entier(Long entiteId, String code, int defaut) {
        try {
            return Integer.parseInt(valeur(entiteId, code, String.valueOf(defaut)).trim());
        } catch (RuntimeException e) {
            return defaut;
        }
    }

    /**
     * Identifiant du compte comptable dont le numéro est donné par le paramètre (ex. COMPTE_FOURNISSEUR = 401).
     */
    public Long compte(Long entiteId, String code) {
        String numero = valeur(entiteId, code, null);
        if (numero == null) {
            throw new BusinessException("PARAMETRE", "Paramètre comptable manquant : " + code);
        }
        return compteParNumero(numero);
    }

    /**
     * Compte collectif d'un client ou fournisseur : celui choisi sur sa fiche (ex. 412, 402),
     * sinon le compte du paramètre (COMPTE_CLIENT = 411, COMPTE_FOURNISSEUR = 401).
     */
    public Long compteTiers(Long entiteId, String code, Long tiersId) {
        String table = "COMPTE_CLIENT".equals(code) ? "tiers_clients" : "COMPTE_FOURNISSEUR".equals(code) ? "tiers_fournisseurs" : null;
        if (table != null && tiersId != null) {
            List<Long> l = jdbc.queryForList("SELECT compte_collectif_id FROM " + table + " WHERE tiers_id = ? AND deleted_at IS NULL "
                    + "AND compte_collectif_id IS NOT NULL LIMIT 1", Long.class, tiersId);
            if (!l.isEmpty()) {
                return l.get(0);
            }
        }
        return compte(entiteId, code);
    }

    public Long compteParNumero(String numero) {
        List<Long> ids = jdbc.queryForList("SELECT c.id FROM comptes_comptables c JOIN plans_comptables p ON p.id = c.plan_comptable_id "
                + "WHERE c.numero_compte = ? AND c.deleted_at IS NULL AND p.est_actif = TRUE ORDER BY c.id LIMIT 1", Long.class, numero);
        if (ids.isEmpty()) {
            throw new BusinessException("COMPTE", "Compte comptable introuvable : " + numero);
        }
        return ids.get(0);
    }

    /**
     * Identifiant du journal dont le code est donné par le paramètre (ex. JOURNAL_ACHAT = ACH).
     */
    public Long journal(Long entiteId, String code) {
        String cj = valeur(entiteId, code, null);
        if (cj == null) {
            throw new BusinessException("PARAMETRE", "Paramètre de journal manquant : " + code);
        }
        List<Long> ids = jdbc.queryForList("SELECT id FROM journaux_comptables WHERE code = ? AND entite_id = ? AND deleted_at IS NULL LIMIT 1",
                Long.class, cj, entiteId);
        if (ids.isEmpty()) {
            throw new BusinessException("JOURNAL", "Journal comptable introuvable : " + cj);
        }
        return ids.get(0);
    }

    public void viderCache() {
        cache.clear();
    }
}
