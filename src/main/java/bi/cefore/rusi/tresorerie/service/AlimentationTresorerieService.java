package bi.cefore.rusi.tresorerie.service;

import bi.cefore.rusi.referentiel.service.GenerateurNumeroService;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * La trésorerie est alimentée par la comptabilité générale : dès qu'une pièce est comptabilisée,
 * chaque ligne passée sur le compte comptable d'un compte bancaire (ex. 5611) ou d'une caisse (ex. 571)
 * devient un mouvement de trésorerie (entrée au débit, sortie au crédit), sans aucune saisie en trésorerie.
 * <p>
 * Ne sont pas reprises : les pièces générées par la trésorerie elle-même (elles ont déjà leur mouvement)
 * et le journal des à-nouveaux (le solde d'ouverture est le solde initial du compte bancaire ou de la caisse).
 */
@Service
public class AlimentationTresorerieService {

    private static final Logger LOG = LoggerFactory.getLogger(AlimentationTresorerieService.class);

    private final JdbcTemplate jdbc;
    private final GenerateurNumeroService numeros;

    public AlimentationTresorerieService(JdbcTemplate jdbc, GenerateurNumeroService numeros) {
        this.jdbc = jdbc;
        this.numeros = numeros;
    }

    /** Appelé juste après la comptabilisation d'une pièce. N'interrompt jamais la comptabilisation. */
    public void apresComptabilisation(Long pieceId, String numeroPiece) {
        try {
            alimenter(pieceId, numeroPiece);
        } catch (RuntimeException e) {
            LOG.warn("Trésorerie non alimentée pour la pièce #{} (nouvel essai automatique) : {}", pieceId, e.getMessage());
        }
    }

    /** Rattrapage : pièces comptabilisées sur un compte de trésorerie sans mouvement (pièces anciennes, incident). */
    @Scheduled(initialDelay = 60_000, fixedDelay = 600_000)
    public void rattraper() {
        List<Long> ids;
        try {
            ids = jdbc.queryForList("SELECT DISTINCT p.id FROM pieces_comptables p "
                    + "JOIN pieces_comptables_lignes l ON l.piece_comptable_id = p.id "
                    + "JOIN journaux_comptables j ON j.id = p.journal_id "
                    + "WHERE p.statut IN ('COMPTABILISEE','EXTOURNEE') AND p.deleted_at IS NULL "
                    + "AND COALESCE(p.source_module, '') <> 'tresorerie' AND j.type_journal <> 'A_NOUVEAU' "
                    + "AND (l.compte_comptable_id IN (SELECT compte_comptable_id FROM comptes_bancaires WHERE deleted_at IS NULL AND compte_comptable_id IS NOT NULL) "
                    + "  OR l.compte_comptable_id IN (SELECT compte_comptable_id FROM caisses WHERE deleted_at IS NULL AND compte_comptable_id IS NOT NULL)) "
                    + "AND NOT EXISTS (SELECT 1 FROM mouvements_tresorerie m WHERE m.piece_comptable_id = p.id) "
                    + "ORDER BY p.id", Long.class);
        } catch (RuntimeException e) {
            LOG.warn("Rattrapage trésorerie impossible : {}", e.getMessage());
            return;
        }
        for (Long id : ids) {
            apresComptabilisation(id, null);
        }
    }

    private void alimenter(Long pieceId, String numeroPiece) {
        List<Map<String, Object>> ps = jdbc.queryForList("SELECT p.entite_id, p.journal_id, p.date_piece, p.libelle, p.reference_externe, p.numero_piece, "
                + "p.source_module, j.type_journal FROM pieces_comptables p JOIN journaux_comptables j ON j.id = p.journal_id WHERE p.id = ?", pieceId);
        if (ps.isEmpty()) {
            return;
        }
        Map<String, Object> p = ps.get(0);
        if ("tresorerie".equals(p.get("source_module")) || "A_NOUVEAU".equals(p.get("type_journal"))) {
            return;
        }
        Long deja = jdbc.queryForObject("SELECT COUNT(*) FROM mouvements_tresorerie WHERE piece_comptable_id = ?", Long.class, pieceId);
        if (deja != null && deja > 0) {
            return;
        }
        Long entite = ((Number) p.get("entite_id")).longValue();
        Long journal = ((Number) p.get("journal_id")).longValue();
        LocalDate date = ((Date) p.get("date_piece")).toLocalDate();
        String numero = numeroPiece != null ? numeroPiece : (String) p.get("numero_piece");
        String refExterne = (String) p.get("reference_externe");
        String reference = tronquer(refExterne != null && !refExterne.isBlank() ? refExterne : numero, 100);

        List<Map<String, Object>> lignes = jdbc.queryForList("SELECT compte_comptable_id, debit, credit, libelle FROM pieces_comptables_lignes "
                + "WHERE piece_comptable_id = ? AND deleted_at IS NULL ORDER BY ordre_ligne, id", pieceId);
        List<Object[]> mvts = new ArrayList<>();
        boolean entree = false;
        boolean sortie = false;
        for (Map<String, Object> l : lignes) {
            Long compte = ((Number) l.get("compte_comptable_id")).longValue();
            BigDecimal debit = bd(l.get("debit"));
            BigDecimal credit = bd(l.get("credit"));
            if (debit.signum() == 0 && credit.signum() == 0) {
                continue;
            }
            Object[] tresor = tresor(entite, journal, compte);
            if (tresor == null) {
                continue;
            }
            boolean estEntree = debit.signum() > 0;
            entree |= estEntree;
            sortie |= !estEntree;
            String lib = l.get("libelle") != null && !String.valueOf(l.get("libelle")).isBlank() ? String.valueOf(l.get("libelle")) : String.valueOf(p.get("libelle"));
            mvts.add(new Object[] {tresor[0], tresor[1], tresor[2], estEntree ? "ENTREE" : "SORTIE", estEntree ? debit : credit, lib});
        }
        // une même pièce qui fait entrer et sortir de l'argent de la trésorerie est un virement interne (banque → caisse…)
        boolean virement = entree && sortie;
        for (Object[] m : mvts) {
            String sens = (String) m[3];
            String type = virement ? "VIREMENT_INTERNE" : ("ENTREE".equals(sens) ? "ENCAISSEMENT" : "DECAISSEMENT");
            inserer(entite, (Long) m[0], (Long) m[1], (Long) m[2], type, sens, date, (BigDecimal) m[4], tronquer((String) m[5], 255), reference, pieceId);
        }
    }

    /** {compteBancaireId, caisseId, deviseId} du compte comptable, ou null si ce n'est pas un compte de trésorerie. */
    private Object[] tresor(Long entite, Long journal, Long compte) {
        List<Map<String, Object>> b = jdbc.queryForList("SELECT id, devise_id FROM comptes_bancaires WHERE entite_id = ? AND compte_comptable_id = ? "
                + "AND deleted_at IS NULL ORDER BY (journal_comptable_id <=> ?) DESC, id LIMIT 1", entite, compte, journal);
        if (!b.isEmpty()) {
            return new Object[] {((Number) b.get(0).get("id")).longValue(), null, lng(b.get(0).get("devise_id"))};
        }
        List<Map<String, Object>> c = jdbc.queryForList("SELECT id, devise_id FROM caisses WHERE (entite_id = ? OR entite_id IS NULL) AND compte_comptable_id = ? "
                + "AND deleted_at IS NULL ORDER BY (entite_id <=> ?) DESC, id LIMIT 1", entite, compte, entite);
        if (!c.isEmpty()) {
            return new Object[] {null, ((Number) c.get(0).get("id")).longValue(), lng(c.get(0).get("devise_id"))};
        }
        return null;
    }

    private void inserer(Long entite, Long banque, Long caisse, Long devise, String type, String sens, LocalDate date, BigDecimal montant,
                         String libelle, String reference, Long pieceId) {
        BigDecimal avant = banque != null ? solde("comptes_bancaires", "compte_bancaire_id", banque) : solde("caisses", "caisse_id", caisse);
        BigDecimal apres = "ENTREE".equals(sens) ? avant.add(montant) : avant.subtract(montant);
        Timestamp quand = Timestamp.valueOf(date.atTime(LocalTime.NOON));
        Long user = SecurityUtils.utilisateurIdCourant();
        jdbc.update("INSERT INTO mouvements_tresorerie (entite_id, compte_bancaire_id, caisse_id, paiement_id, type_mouvement, sens, date_mouvement, montant, "
                        + "devise_id, libelle, reference, solde_apres, statut, piece_comptable_id, created_at, created_by) VALUES (?,?,?,NULL,?,?,?,?,?,?,?,?,'VALIDE',?,NOW(),?)",
                entite, banque, caisse, type, sens, quand, montant, devise, libelle, reference, apres, pieceId, user);
        if (banque != null) {
            jdbc.update("INSERT INTO operations_bancaires (entite_id, compte_bancaire_id, paiement_id, date_operation, date_valeur, reference_banque, libelle, "
                            + "type_operation, sens, montant, devise_id, statut_rapprochement, piece_comptable_id, created_at, created_by) "
                            + "VALUES (?,?,NULL,?,?,?,?,?,?,?,?,'NON_RAPPROCHE',?,NOW(),?)",
                    entite, banque, date, date, reference, libelle, type, sens, montant, devise, pieceId, user);
        } else {
            jdbc.update("INSERT INTO mouvements_caisse (entite_id, caisse_id, paiement_id, ouverture_caisse_id, numero_mouvement, date_mouvement, type_mouvement, sens, "
                            + "libelle, montant, solde_avant, solde_apres, reference, piece_comptable_id, effectue_par, statut, created_at, created_by) "
                            + "VALUES (?,?,NULL,NULL,?,?,?,?,?,?,?,?,?,?,?,'VALIDE',NOW(),?)",
                    entite, caisse, numeros.prochainNumero(entite, "mouvements_caisse"), quand, type, sens, libelle, montant, avant, apres, reference, pieceId,
                    user, user);
        }
    }

    private BigDecimal solde(String table, String colonne, Long id) {
        BigDecimal init = jdbc.queryForObject("SELECT COALESCE(solde_initial,0) FROM " + table + " WHERE id = ?", BigDecimal.class, id);
        BigDecimal mv = jdbc.queryForObject("SELECT COALESCE(SUM(CASE WHEN sens = 'ENTREE' THEN montant ELSE -montant END),0) FROM mouvements_tresorerie "
                + "WHERE " + colonne + " = ? AND statut <> 'ANNULE' AND deleted_at IS NULL", BigDecimal.class, id);
        return bd(init).add(bd(mv));
    }

    private static BigDecimal bd(Object o) {
        return o == null ? BigDecimal.ZERO : new BigDecimal(String.valueOf(o));
    }

    private static Long lng(Object o) {
        return o == null ? null : ((Number) o).longValue();
    }

    private static String tronquer(String s, int n) {
        return s == null ? null : (s.length() > n ? s.substring(0, n) : s);
    }
}
