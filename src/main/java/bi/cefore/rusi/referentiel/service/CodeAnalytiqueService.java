package bi.cefore.rusi.referentiel.service;

import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Codes analytiques d'inventaire CEFORE-RUSI : [Catégorie]-[Sous-catégorie]-[N°] (ex. IC-BAT-001, MAT-INF-003, CONS-BUR-012).
 * <p>
 * Le préfixe est le code de la catégorie (categories_immobilisations ou categories_articles, ex. « MAT-INF ») ;
 * le numéro est le suivant libre dans l'entité, sur 3 chiffres. Pour une immobilisation, le code va dans le
 * n° d'inventaire ; pour un article, dans la colonne code_analytique.
 * Un code saisi à la main qui ne suit pas le format est conservé.
 */
@Service
public class CodeAnalytiqueService {

    private static final Logger LOG = LoggerFactory.getLogger(CodeAnalytiqueService.class);
    /** Code de catégorie du référentiel : IC-BAT, MOB-BUR, CONS-INF, CANT-REPAS… */
    private static final Pattern PREFIXE = Pattern.compile("^[A-Z]{2,5}-[A-Z]{2,6}$");
    /** Code analytique complet : IC-BAT-001… */
    private static final Pattern CODE = Pattern.compile("^([A-Z]{2,5}-[A-Z]{2,6})-(\\d{1,6})$");

    private final JdbcTemplate jdbc;

    public CodeAnalytiqueService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /** Code analytique à enregistrer pour un article (code actuel conservé s'il convient déjà). */
    public String pourArticle(Long entiteId, Long articleId, Long categorieId, String actuel) {
        return code("categories_articles", "articles", "code_analytique", entiteId, articleId, categorieId, actuel);
    }

    /** N° d'inventaire (code analytique) à enregistrer pour une immobilisation. */
    public String pourImmobilisation(Long entiteId, Long immobilisationId, Long categorieId, String actuel) {
        return code("categories_immobilisations", "immobilisations", "numero_inventaire", entiteId, immobilisationId, categorieId, actuel);
    }

    private String code(String tableCategorie, String table, String colonne, Long entiteId, Long id, Long categorieId, String actuel) {
        String prefixe = prefixe(tableCategorie, categorieId);
        String saisi = actuel == null ? "" : actuel.trim();
        if (prefixe == null) {
            return saisi.isEmpty() ? null : saisi;
        }
        if (!saisi.isEmpty()) {
            Matcher m = CODE.matcher(saisi.toUpperCase());
            if (!m.matches() || m.group(1).equals(prefixe)) {
                return saisi; // code libre saisi à la main, ou déjà dans la bonne sous-catégorie
            }
        }
        return prochain(table, colonne, entiteId, prefixe, id);
    }

    private String prefixe(String tableCategorie, Long categorieId) {
        if (categorieId == null) {
            return null;
        }
        String c = jdbc.queryForList("SELECT code FROM " + tableCategorie + " WHERE id = ?", String.class, categorieId).stream().findFirst().orElse(null);
        return c != null && PREFIXE.matcher(c.trim().toUpperCase()).matches() ? c.trim().toUpperCase() : null;
    }

    private String prochain(String table, String colonne, Long entiteId, String prefixe, Long idCourant) {
        int max = 0;
        for (String c : jdbc.queryForList("SELECT " + colonne + " FROM " + table + " WHERE entite_id <=> ? AND " + colonne + " LIKE ? AND id <> ?",
                String.class, entiteId, prefixe + "-%", idCourant == null ? -1L : idCourant)) {
            Matcher m = CODE.matcher(c == null ? "" : c.trim().toUpperCase());
            if (m.matches() && m.group(1).equals(prefixe)) {
                max = Math.max(max, Integer.parseInt(m.group(2)));
            }
        }
        return String.format("%s-%03d", prefixe, max + 1);
    }

    /** Donne un code aux biens et articles existants qui n'en ont pas encore (après le chargement du référentiel). */
    @Scheduled(initialDelay = 90_000L, fixedDelay = 1_800_000L)
    @Transactional
    public void completer() {
        try {
            int n = 0;
            for (Map<String, Object> r : jdbc.queryForList("SELECT a.id, a.entite_id, a.categorie_article_id FROM articles a JOIN categories_articles c ON c.id = a.categorie_article_id "
                    + "WHERE (a.code_analytique IS NULL OR a.code_analytique = '') AND a.deleted_at IS NULL AND c.code LIKE '%-%' ORDER BY a.id")) {
                String code = pourArticle(lng(r.get("entite_id")), lng(r.get("id")), lng(r.get("categorie_article_id")), null);
                if (code != null) {
                    n += jdbc.update("UPDATE articles SET code_analytique = ? WHERE id = ?", code, r.get("id"));
                }
            }
            for (Map<String, Object> r : jdbc.queryForList("SELECT i.id, i.entite_id, i.categorie_immobilisation_id FROM immobilisations i "
                    + "JOIN categories_immobilisations c ON c.id = i.categorie_immobilisation_id "
                    + "WHERE (i.numero_inventaire IS NULL OR i.numero_inventaire = '') AND i.deleted_at IS NULL AND c.code LIKE '%-%' ORDER BY i.id")) {
                String code = pourImmobilisation(lng(r.get("entite_id")), lng(r.get("id")), lng(r.get("categorie_immobilisation_id")), null);
                if (code != null) {
                    n += jdbc.update("UPDATE immobilisations SET numero_inventaire = ? WHERE id = ?", code, r.get("id"));
                }
            }
            if (n > 0) {
                LOG.info("Codes analytiques d'inventaire attribués : {}", n);
            }
        } catch (RuntimeException e) {
            LOG.warn("Attribution des codes analytiques impossible : {}", e.getMessage());
        }
    }

    /** Codes du référentiel (pour information). */
    public List<Map<String, Object>> referentiel() {
        return jdbc.queryForList("SELECT 'IMMOBILISATION' AS nature, code, libelle FROM categories_immobilisations WHERE code LIKE '%-%' "
                + "UNION ALL SELECT 'STOCK', code, libelle FROM categories_articles WHERE code LIKE '%-%' ORDER BY 2");
    }

    private static Long lng(Object o) {
        return o == null ? null : ((Number) o).longValue();
    }
}
