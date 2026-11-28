package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.service.EtatsComptablesService;
import bi.cefore.rusi.comptabilite.service.EtatsFinanciersService;
import bi.cefore.rusi.reporting.service.PdfReportService;
import bi.cefore.rusi.reporting.service.PdfReportService.Colonne;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.export.ExportService;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * États comptables et financiers : consultation JSON et export PDF / Excel / CSV.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/etats")
@Tag(name = "Comptabilité générale — États")
public class EtatsComptablesController {

    private static final String P = "COMPTABILITE_ETATS_CONSULTER";
    private final EtatsComptablesService etats;
    private final EtatsFinanciersService financiers;
    private final PermissionChecker perm;
    private final PdfReportService pdf;
    private final ExportService export;

    public EtatsComptablesController(EtatsComptablesService etats, EtatsFinanciersService financiers, PermissionChecker perm,
                                     PdfReportService pdf, ExportService export) {
        this.etats = etats;
        this.financiers = financiers;
        this.perm = perm;
        this.pdf = pdf;
        this.export = export;
    }

    @GetMapping("/grand-livre")
    public ApiResponse<Map<String, Object>> grandLivre(@RequestParam(required = false) Long exerciceId, @RequestParam(required = false) LocalDate dateDebut,
                                                       @RequestParam(required = false) LocalDate dateFin, @RequestParam(required = false) String compteDebut,
                                                       @RequestParam(required = false) String compteFin, @RequestParam(required = false) Long tiersId,
                                                       @RequestParam(required = false) Long journalId) {
        perm.exiger(P);
        return ApiResponse.ok(etats.grandLivre(exerciceId, dateDebut, dateFin, compteDebut, compteFin, tiersId, journalId));
    }

    @GetMapping("/grand-livre/export")
    public ResponseEntity<byte[]> grandLivreExport(@RequestParam(defaultValue = "pdf") String format, @RequestParam(required = false) Long exerciceId,
                                                   @RequestParam(required = false) LocalDate dateDebut, @RequestParam(required = false) LocalDate dateFin,
                                                   @RequestParam(required = false) String compteDebut, @RequestParam(required = false) String compteFin,
                                                   @RequestParam(required = false) Long tiersId, @RequestParam(required = false) Long journalId) {
        perm.exiger(P);
        Map<String, Object> gl = etats.grandLivre(exerciceId, dateDebut, dateFin, compteDebut, compteFin, tiersId, journalId);
        List<Map<String, Object>> rows = new ArrayList<>();
        for (Map<String, Object> c : liste(gl.get("comptes"))) {
            rows.add(ligne("_total", true, "date", c.get("numeroCompte"), "piece", c.get("libelle"), "libelle", "Solde antérieur",
                    "debit", null, "credit", null, "solde", c.get("soldeAnterieur")));
            for (Map<String, Object> l : liste(c.get("lignes"))) {
                rows.add(ligne("date", l.get("date_comptable"), "journal", l.get("journal_code"), "piece", l.get("numero_piece"), "tiers", l.get("tiers_code"),
                        "libelle", l.get("libelle"), "lettrage", l.get("code_lettrage"), "debit", l.get("debit"), "credit", l.get("credit"), "solde", l.get("solde")));
            }
            rows.add(ligne("_total", true, "libelle", "Total compte " + c.get("numeroCompte"), "debit", c.get("totalDebit"), "credit", c.get("totalCredit"),
                    "solde", c.get("soldeFinal")));
        }
        return sortie(format, "grand_livre", "Grand livre", sousTitre(gl), List.of(Colonne.texte("date", "Date", 1.1f), Colonne.texte("journal", "Jnl", 0.6f),
                Colonne.texte("piece", "Pièce", 1.5f), Colonne.texte("tiers", "Tiers", 1f), Colonne.texte("libelle", "Libellé", 3f),
                Colonne.texte("lettrage", "Let.", 0.5f), Colonne.montant("debit", "Débit"), Colonne.montant("credit", "Crédit"),
                Colonne.montant("solde", "Solde")), rows);
    }

    @GetMapping("/balance")
    public ApiResponse<Map<String, Object>> balance(@RequestParam(required = false) Long exerciceId, @RequestParam(required = false) LocalDate dateDebut,
                                                    @RequestParam(required = false) LocalDate dateFin, @RequestParam(required = false) Integer niveau,
                                                    @RequestParam(required = false) String classe) {
        perm.exiger(P);
        return ApiResponse.ok(etats.balanceGenerale(exerciceId, dateDebut, dateFin, niveau, classe));
    }

    @GetMapping("/balance/export")
    public ResponseEntity<byte[]> balanceExport(@RequestParam(defaultValue = "pdf") String format, @RequestParam(required = false) Long exerciceId,
                                                @RequestParam(required = false) LocalDate dateDebut, @RequestParam(required = false) LocalDate dateFin,
                                                @RequestParam(required = false) Integer niveau, @RequestParam(required = false) String classe) {
        perm.exiger(P);
        Map<String, Object> b = etats.balanceGenerale(exerciceId, dateDebut, dateFin, niveau, classe);
        List<Map<String, Object>> rows = new ArrayList<>(liste(b.get("lignes")));
        Map<String, Object> t = new LinkedHashMap<>(cast(b.get("totaux")));
        t.put("numeroCompte", "TOTAL");
        t.put("_total", true);
        rows.add(t);
        return sortie(format, "balance", "Balance générale", sousTitre(b), colonnesBalance(), rows);
    }

    @GetMapping("/balance-auxiliaire")
    public ApiResponse<Map<String, Object>> balanceAuxiliaire(@RequestParam(required = false) Long exerciceId, @RequestParam(required = false) LocalDate dateDebut,
                                                              @RequestParam(required = false) LocalDate dateFin, @RequestParam(required = false) String racine) {
        perm.exiger(P);
        return ApiResponse.ok(etats.balanceAuxiliaire(exerciceId, dateDebut, dateFin, racine));
    }

    @GetMapping("/balance-auxiliaire/export")
    public ResponseEntity<byte[]> balanceAuxiliaireExport(@RequestParam(defaultValue = "pdf") String format, @RequestParam(required = false) Long exerciceId,
                                                          @RequestParam(required = false) LocalDate dateDebut, @RequestParam(required = false) LocalDate dateFin,
                                                          @RequestParam(required = false) String racine) {
        perm.exiger(P);
        Map<String, Object> b = etats.balanceAuxiliaire(exerciceId, dateDebut, dateFin, racine);
        List<Map<String, Object>> rows = new ArrayList<>(liste(b.get("lignes")));
        Map<String, Object> t = new LinkedHashMap<>(cast(b.get("totaux")));
        t.put("tiersNom", "TOTAL");
        t.put("_total", true);
        rows.add(t);
        List<Colonne> cols = new ArrayList<>();
        cols.add(Colonne.texte("numeroCompte", "Compte", 0.8f));
        cols.add(Colonne.texte("tiersCode", "Tiers", 0.9f));
        cols.add(Colonne.texte("tiersNom", "Nom", 2.4f));
        cols.addAll(colonnesBalance().subList(2, 8));
        return sortie(format, "balance_auxiliaire", "Balance auxiliaire", sousTitre(b), cols, rows);
    }

    @GetMapping("/balance-agee")
    public ApiResponse<Map<String, Object>> balanceAgee(@RequestParam(required = false) Long exerciceId, @RequestParam(required = false) LocalDate dateReference,
                                                        @RequestParam(required = false) String racine) {
        perm.exiger(P);
        return ApiResponse.ok(etats.balanceAgee(exerciceId, dateReference, racine));
    }

    @GetMapping("/journal")
    public ApiResponse<Map<String, Object>> journal(@RequestParam(required = false) Long exerciceId, @RequestParam(required = false) LocalDate dateDebut,
                                                    @RequestParam(required = false) LocalDate dateFin, @RequestParam(required = false) Long journalId) {
        perm.exiger(P);
        return ApiResponse.ok(etats.journal(exerciceId, dateDebut, dateFin, journalId));
    }

    @GetMapping("/journal/export")
    public ResponseEntity<byte[]> journalExport(@RequestParam(defaultValue = "pdf") String format, @RequestParam(required = false) Long exerciceId,
                                                @RequestParam(required = false) LocalDate dateDebut, @RequestParam(required = false) LocalDate dateFin,
                                                @RequestParam(required = false) Long journalId) {
        perm.exiger(P);
        Map<String, Object> j = etats.journal(exerciceId, dateDebut, dateFin, journalId);
        List<Map<String, Object>> rows = new ArrayList<>();
        for (Map<String, Object> p : liste(j.get("pieces"))) {
            for (Map<String, Object> l : liste(p.get("lignes"))) {
                rows.add(ligne("date", l.get("date_comptable"), "journal", l.get("journal_code"), "piece", l.get("numero_piece"), "compte", l.get("numero_compte"),
                        "tiers", l.get("tiers_code"), "libelle", l.get("libelle"), "debit", l.get("debit"), "credit", l.get("credit")));
            }
        }
        rows.add(ligne("_total", true, "libelle", "TOTAL", "debit", j.get("totalDebit"), "credit", j.get("totalCredit")));
        return sortie(format, "journal", "Journal", sousTitre(j), List.of(Colonne.texte("date", "Date", 1f), Colonne.texte("journal", "Jnl", 0.6f),
                Colonne.texte("piece", "Pièce", 1.5f), Colonne.texte("compte", "Compte", 0.9f), Colonne.texte("tiers", "Tiers", 0.9f),
                Colonne.texte("libelle", "Libellé", 3f), Colonne.montant("debit", "Débit"), Colonne.montant("credit", "Crédit")), rows);
    }

    @GetMapping("/centralisateur")
    public ApiResponse<Map<String, Object>> centralisateur(@RequestParam(required = false) Long exerciceId) {
        perm.exiger(P);
        return ApiResponse.ok(etats.centralisateur(exerciceId));
    }

    @GetMapping("/consultation-compte")
    public ApiResponse<Map<String, Object>> consultation(@RequestParam(required = false) Long exerciceId, @RequestParam Long compteId,
                                                         @RequestParam(required = false) Long tiersId, @RequestParam(required = false) String lettrage,
                                                         @RequestParam(required = false) LocalDate dateDebut, @RequestParam(required = false) LocalDate dateFin) {
        perm.exiger(P);
        return ApiResponse.ok(etats.consultationCompte(exerciceId, compteId, tiersId, lettrage, dateDebut, dateFin));
    }

    @GetMapping("/bilan")
    public ApiResponse<Map<String, Object>> bilan(@RequestParam(required = false) Long exerciceId, @RequestParam(required = false) LocalDate dateFin) {
        perm.exiger(P);
        return ApiResponse.ok(financiers.bilan(exerciceId, dateFin));
    }

    @GetMapping("/bilan/export")
    public ResponseEntity<byte[]> bilanExport(@RequestParam(defaultValue = "pdf") String format, @RequestParam(required = false) Long exerciceId,
                                              @RequestParam(required = false) LocalDate dateFin) {
        perm.exiger(P);
        Map<String, Object> b = financiers.bilan(exerciceId, dateFin);
        List<Map<String, Object>> rows = new ArrayList<>();
        rows.add(ligne("_total", true, "libelle", "ACTIF"));
        rows.addAll(liste(b.get("actif")));
        rows.add(ligne("_total", true, "libelle", "TOTAL ACTIF", "net", b.get("totalActif")));
        rows.add(ligne("_total", true, "libelle", "PASSIF"));
        rows.addAll(liste(b.get("passif")));
        rows.add(ligne("_total", true, "libelle", "TOTAL PASSIF", "net", b.get("totalPassif")));
        return sortie(format, "bilan", "Bilan", sousTitre(b), List.of(Colonne.texte("libelle", "Rubrique", 4f), Colonne.montant("brut", "Brut"),
                Colonne.montant("amortissements", "Amort./Dépr."), Colonne.montant("net", "Net")), rows);
    }

    @GetMapping("/compte-resultat")
    public ApiResponse<Map<String, Object>> compteResultat(@RequestParam(required = false) Long exerciceId, @RequestParam(required = false) LocalDate dateFin) {
        perm.exiger(P);
        return ApiResponse.ok(financiers.compteDeResultat(exerciceId, dateFin));
    }

    @GetMapping("/compte-resultat/export")
    public ResponseEntity<byte[]> compteResultatExport(@RequestParam(defaultValue = "pdf") String format, @RequestParam(required = false) Long exerciceId,
                                                       @RequestParam(required = false) LocalDate dateFin) {
        perm.exiger(P);
        Map<String, Object> cr = financiers.compteDeResultat(exerciceId, dateFin);
        List<Map<String, Object>> rows = new ArrayList<>();
        for (Map<String, Object> s : liste(cr.get("sections"))) {
            rows.add(ligne("_total", true, "libelle", s.get("titre")));
            rows.addAll(liste(s.get("lignes")));
            rows.add(ligne("_total", true, "libelle", "Total " + s.get("titre"), "montant", s.get("total"), "montantN1", s.get("totalN1")));
        }
        rows.add(ligne("_total", true, "libelle", "RÉSULTAT NET", "montant", cr.get("resultatNet")));
        return sortie(format, "compte_resultat", "Compte de résultat", sousTitre(cr), List.of(Colonne.texte("code", "Réf.", 0.6f),
                Colonne.texte("libelle", "Rubrique", 4f), Colonne.montant("montant", "Exercice N"), Colonne.montant("montantN1", "Exercice N-1")), rows);
    }

    @GetMapping("/tableau-de-bord")
    public ApiResponse<Map<String, Object>> tableauDeBord(@RequestParam(required = false) Long exerciceId) {
        perm.exiger(P);
        return ApiResponse.ok(etats.tableauDeBord(exerciceId));
    }

    // ------------------------------------------------------------------ outils

    private ResponseEntity<byte[]> sortie(String format, String nom, String titre, String sousTitre, List<Colonne> cols, List<Map<String, Object>> rows) {
        if ("pdf".equalsIgnoreCase(format)) {
            return pdf.reponse(pdf.tableau(titre, sousTitre, cols, rows, true), nom);
        }
        List<Map<String, Object>> plats = new ArrayList<>();
        for (Map<String, Object> r : rows) {
            Map<String, Object> m = new LinkedHashMap<>();
            for (Colonne c : cols) {
                m.put(c.titre(), r.get(c.cle()));
            }
            plats.add(m);
        }
        return export.reponse(plats, format, nom);
    }

    private static List<Colonne> colonnesBalance() {
        return List.of(Colonne.texte("numeroCompte", "Compte", 0.9f), Colonne.texte("libelle", "Intitulé", 3f),
                Colonne.montant("soldeAnterieurDebit", "Ant. débit"), Colonne.montant("soldeAnterieurCredit", "Ant. crédit"),
                Colonne.montant("mouvementDebit", "Mvt débit"), Colonne.montant("mouvementCredit", "Mvt crédit"),
                Colonne.montant("soldeDebit", "Solde débit"), Colonne.montant("soldeCredit", "Solde crédit"));
    }

    private static String sousTitre(Map<String, Object> e) {
        return "Exercice " + e.get("exercice") + " — du " + e.get("dateDebut") + " au " + e.get("dateFin");
    }

    private static Map<String, Object> ligne(Object... kv) {
        Map<String, Object> m = new LinkedHashMap<>();
        for (int i = 0; i + 1 < kv.length; i += 2) {
            m.put(String.valueOf(kv[i]), kv[i + 1]);
        }
        return m;
    }

    @SuppressWarnings("unchecked")
    private static List<Map<String, Object>> liste(Object o) {
        return o == null ? new ArrayList<>() : (List<Map<String, Object>>) o;
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> cast(Object o) {
        return (Map<String, Object>) o;
    }
}
