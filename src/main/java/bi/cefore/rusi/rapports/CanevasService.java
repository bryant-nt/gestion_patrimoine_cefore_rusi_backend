package bi.cefore.rusi.rapports;

import bi.cefore.rusi.comptabilite.service.EtatsComptablesService;
import bi.cefore.rusi.comptabilite.service.EtatsFinanciersService;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Données des canevas CEFORE-RUSI (classeur « Canevas_CEFORE-RUSI_gestion_financiere_patrimoine »).
 * Chaque canevas renvoie les lignes à écrire dans le tableau du modèle Excel, colonne B incluse
 * (la colonne A « N° » est numérotée à l'export), avec l'en-tête Exercice / Période / Établi par / Date.
 */
@Service
@Transactional(readOnly = true)
public class CanevasService {

    private static final DateTimeFormatter FR = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    /** Code, module, intitulé et permission de chaque canevas disponible. */
    public record Canevas(String code, String module, String intitule, String permission, List<String> filtres) {
    }

    public static final List<Canevas> CATALOGUE = List.of(
            new Canevas("ADM-01", "Paramétrage et administration", "Fiche utilisateur et profil", "UTILISATEURS_CONSULTER", List.of()),
            new Canevas("ADM-02", "Paramétrage et administration", "Matrice des droits d'accès", "ROLES_CONSULTER", List.of()),
            new Canevas("ADM-03", "Paramétrage et administration", "Journal des opérations (piste d'audit)", "HISTORIQUE_AUDIT_CONSULTER", List.of("periode")),
            new Canevas("ADM-04", "Paramétrage et administration", "Exercices et périodes comptables", "PERIODES_COMPTABLES_CONSULTER", List.of()),
            new Canevas("ADM-05", "Paramétrage et administration", "Devises et taux de change", "TAUX_CHANGE_CONSULTER", List.of()),
            new Canevas("ADM-06", "Paramétrage et administration", "Procès-verbal de sauvegarde et de restauration (fiche à remplir)", "UTILISATEURS_CONSULTER", List.of()),
            new Canevas("CPT-01", "Comptabilité générale", "Plan comptable", "COMPTES_COMPTABLES_CONSULTER", List.of()),
            new Canevas("CPT-02", "Comptabilité générale", "Journal", "COMPTABILITE_ETATS_CONSULTER", List.of("periode", "journal")),
            new Canevas("CPT-03", "Comptabilité générale", "Pièce comptable / bon d'opération diverse", "COMPTABILITE_ETATS_CONSULTER", List.of("piece")),
            new Canevas("CPT-04", "Comptabilité générale", "Grand livre", "COMPTABILITE_ETATS_CONSULTER", List.of("periode", "comptes", "tiers")),
            new Canevas("CPT-05", "Comptabilité générale", "Balance générale à 6 colonnes", "COMPTABILITE_ETATS_CONSULTER", List.of("periode")),
            new Canevas("CPT-06", "Comptabilité générale", "États financiers : bilan et compte de résultat", "COMPTABILITE_ETATS_CONSULTER", List.of("arrete")),
            new Canevas("CPT-07", "Comptabilité générale", "Annexes aux états financiers (notes)", "COMPTABILITE_ETATS_CONSULTER", List.of("arrete")),
            new Canevas("CPT-08", "Comptabilité générale", "Check-list de clôture d'exercice", "COMPTABILITE_ETATS_CONSULTER", List.of()),
            new Canevas("BUD-01", "Gestion budgétaire", "Budget et PTBA par ligne, activité et bailleur", "LIGNES_BUDGETAIRES_CONSULTER", List.of()),
            new Canevas("BUD-02", "Gestion budgétaire", "Suivi des réalisations, écarts et alertes", "LIGNES_BUDGETAIRES_CONSULTER", List.of()),
            new Canevas("BUD-03", "Gestion budgétaire", "Exécution budgétaire par bailleur", "LIGNES_BUDGETAIRES_CONSULTER", List.of()),
            new Canevas("BUD-04", "Gestion budgétaire", "Fiches d'engagement budgétaire", "ENGAGEMENTS_BUDGETAIRES_CONSULTER", List.of("periode")),
            new Canevas("TRE-01", "Trésorerie", "Livre de caisse", "MOUVEMENTS_TRESORERIE_CONSULTER", List.of("periode", "caisse")),
            new Canevas("TRE-02", "Trésorerie", "Livre de banque", "MOUVEMENTS_TRESORERIE_CONSULTER", List.of("periode", "banque")),
            new Canevas("TRE-03", "Trésorerie", "Rapprochement bancaire", "MOUVEMENTS_TRESORERIE_CONSULTER", List.of("periode", "banque")),
            new Canevas("TRE-04", "Trésorerie", "Plan de trésorerie (réalisé par mois)", "MOUVEMENTS_TRESORERIE_CONSULTER", List.of("periode")),
            new Canevas("TRE-05", "Trésorerie", "Fiches de retrait en banque", "MOUVEMENTS_TRESORERIE_CONSULTER", List.of("periode")),
            new Canevas("TRE-06", "Trésorerie", "Bons de caisse (entrée / sortie)", "MOUVEMENTS_TRESORERIE_CONSULTER", List.of("periode", "caisse")),
            new Canevas("TRE-07", "Trésorerie", "Suivi des avances et des justificatifs", "AVANCES_CONSULTER", List.of("periode")),
            new Canevas("TRE-08", "Trésorerie", "PV d'arrêté de caisse (billetage)", "MOUVEMENTS_TRESORERIE_CONSULTER", List.of("arrete", "caisse")),
            new Canevas("ANA-01", "Comptabilité analytique", "Table des codes analytiques", "CENTRES_COUTS_CONSULTER", List.of()),
            new Canevas("ANA-02", "Comptabilité analytique", "Coût d'achat par article", "FACTURES_FOURNISSEURS_CONSULTER", List.of("periode")),
            new Canevas("ANA-03", "Comptabilité analytique", "Coût de production par produit", "ORDRES_PRODUCTION_CONSULTER", List.of("periode")),
            new Canevas("ANA-04", "Comptabilité analytique", "Coût de revient et résultat analytique", "ORDRES_PRODUCTION_CONSULTER", List.of("periode")),
            new Canevas("ANA-05", "Comptabilité analytique", "Répartition des charges indirectes", "REPARTITIONS_COUTS_CONSULTER", List.of("periode")),
            new Canevas("ANA-06", "Comptabilité analytique", "Imputation des charges par centre / projet", "AFFECTATIONS_ANALYTIQUES_CONSULTER", List.of("periode")),
            new Canevas("ACH-01", "Achats, dépenses et fournisseurs", "Demandes d'achat", "DEMANDES_ACHAT_CONSULTER", List.of("periode")),
            new Canevas("ACH-02", "Achats, dépenses et fournisseurs", "Tableau comparatif des proformas", "CONSULTATIONS_FOURNISSEURS_CONSULTER", List.of("periode")),
            new Canevas("ACH-03", "Achats, dépenses et fournisseurs", "Bons de commande", "COMMANDES_ACHAT_CONSULTER", List.of("periode")),
            new Canevas("ACH-04", "Achats, dépenses et fournisseurs", "Procès-verbaux de réception", "RECEPTIONS_CONSULTER", List.of("periode")),
            new Canevas("ACH-05", "Achats, dépenses et fournisseurs", "Factures fournisseurs", "FACTURES_FOURNISSEURS_CONSULTER", List.of("periode")),
            new Canevas("ACH-06", "Achats, dépenses et fournisseurs", "Fiche fournisseur", "TIERS_CONSULTER", List.of()),
            new Canevas("ACH-07", "Achats, dépenses et fournisseurs", "Échéancier des dettes et créances", "FACTURES_FOURNISSEURS_CONSULTER", List.of("arrete")),
            new Canevas("ACH-08", "Achats, dépenses et fournisseurs", "Ordres de paiement / mandats", "ORDRES_PAIEMENT_CONSULTER", List.of("periode")),
            new Canevas("ACH-09", "Achats, dépenses et fournisseurs", "Registre des contrats et consultances", "CONTRATS_FOURNISSEURS_CONSULTER", List.of()),
            new Canevas("PAT-01", "Gestion du patrimoine", "Registre des immobilisations", "IMMOBILISATIONS_CONSULTER", List.of()),
            new Canevas("PAT-02", "Gestion du patrimoine", "Mouvements : localisation et affectation", "MOUVEMENTS_IMMOBILISATIONS_CONSULTER", List.of("periode")),
            new Canevas("PAT-03", "Gestion du patrimoine", "Tableau d'amortissement linéaire", "IMMOBILISATIONS_CONSULTER", List.of("arrete")),
            new Canevas("PAT-04", "Gestion du patrimoine", "Amortissement dégressif d'un bien", "IMMOBILISATIONS_CONSULTER", List.of("immobilisation")),
            new Canevas("PAT-05", "Gestion du patrimoine", "Procès-verbaux de cession", "SORTIES_IMMOBILISATIONS_CONSULTER", List.of("periode")),
            new Canevas("PAT-06", "Gestion du patrimoine", "Procès-verbaux de mise au rebut", "SORTIES_IMMOBILISATIONS_CONSULTER", List.of("periode")),
            new Canevas("PAT-07", "Gestion du patrimoine", "Fiche d'inventaire physique", "INVENTAIRES_PHYSIQUES_CONSULTER", List.of("arrete")),
            new Canevas("PAT-08", "Gestion du patrimoine", "Rapprochement inventaire physique / comptabilité", "INVENTAIRES_PHYSIQUES_CONSULTER", List.of("arrete")),
            new Canevas("PAT-09", "Gestion du patrimoine", "Fiche de stock de consommables", "ARTICLES_CONSULTER", List.of("periode")),
            new Canevas("PAT-10", "Gestion du patrimoine", "Fiches de décharge / remise-reprise de matériel", "AFFECTATIONS_IMMOBILISATIONS_CONSULTER", List.of("periode")),
            new Canevas("PAI-01", "Paie et personnel", "Fiche du personnel", "EMPLOYES_CONSULTER", List.of()),
            new Canevas("PAI-02", "Paie et personnel", "État de paie mensuel", "BULLETINS_PAIE_CONSULTER", List.of("periodePaie")),
            new Canevas("PAI-03", "Paie et personnel", "Congés et absences", "DEMANDES_CONGES_CONSULTER", List.of("periode")),
            new Canevas("PAI-04", "Paie et personnel", "Liste de paie du personnel (formateurs et administratifs)", "BULLETINS_PAIE_CONSULTER", List.of("periodePaie")),
            new Canevas("PAI-05", "Paie et personnel", "Cotisations sociales MFP / INSS et IPR", "BULLETINS_PAIE_CONSULTER", List.of("periodePaie")),
            new Canevas("PAI-06", "Paie et personnel", "Annexe : net à payer du personnel par banque", "BULLETINS_PAIE_CONSULTER", List.of("periodePaie")),
            new Canevas("PAI-07", "Paie et personnel", "Tableau récapitulatif des salaires par banque", "BULLETINS_PAIE_CONSULTER", List.of("periodePaie")),
            new Canevas("PAI-08", "Paie et personnel", "Remboursement du crédit CEFORE-RUSI", "BULLETINS_PAIE_CONSULTER", List.of("periodePaie")),
            new Canevas("REP-01", "Reporting et tableaux de bord", "Tableau de bord de la direction", "COMPTABILITE_ETATS_CONSULTER", List.of("periode")),
            new Canevas("REP-02", "Reporting et tableaux de bord", "Rapport financier pour les bailleurs", "LIGNES_BUDGETAIRES_CONSULTER", List.of("periode", "bailleur")),
            new Canevas("REP-03", "Reporting et tableaux de bord", "Rapport d'activités narratif et financier", "LIGNES_BUDGETAIRES_CONSULTER", List.of()),
            new Canevas("PRO-01", "Production, ventes et stocks", "Ordres de fabrication", "ORDRES_PRODUCTION_CONSULTER", List.of("periode")),
            new Canevas("PRO-02", "Production, ventes et stocks", "Fiche technique et recette", "ORDRES_PRODUCTION_CONSULTER", List.of("ordreProduction")),
            new Canevas("PRO-03", "Production, ventes et stocks", "Rapport de production", "ORDRES_PRODUCTION_CONSULTER", List.of("periode")),
            new Canevas("VEN-01", "Production, ventes et stocks", "Factures clients", "FACTURES_CLIENTS_CONSULTER", List.of("periode")),
            new Canevas("VEN-02", "Production, ventes et stocks", "Bons de livraison", "COMMANDES_CLIENTS_CONSULTER", List.of("periode")),
            new Canevas("VEN-03", "Production, ventes et stocks", "Journal des ventes et créances clients", "FACTURES_CLIENTS_CONSULTER", List.of("periode")),
            new Canevas("STO-01", "Production, ventes et stocks", "Fiche de stock d'un article", "ARTICLES_CONSULTER", List.of("periode", "article")),
            new Canevas("STO-02", "Production, ventes et stocks", "Bons d'entrée / de sortie", "MOUVEMENTS_STOCK_CONSULTER", List.of("periode")),
            new Canevas("STO-03", "Production, ventes et stocks", "Inventaire des stocks et écarts", "INVENTAIRES_STOCK_CONSULTER", List.of("arrete")),
            new Canevas("INV-01", "Inventaire (codes analytiques)", "Registre maître de l'inventaire (immobilisations et stocks)", "IMMOBILISATIONS_CONSULTER", List.of("arrete")),
            new Canevas("INV-02", "Inventaire (codes analytiques)", "Registre des produits finis et matières premières (PF & MP)", "ARTICLES_CONSULTER", List.of("arrete")),
            new Canevas("INV-03", "Inventaire (codes analytiques)", "Référentiel des codes analytiques d'inventaire", "ARTICLES_CONSULTER", List.of()),
            new Canevas("CAN-01", "Cantine", "Rapport journalier de la cantine", "FACTURES_CLIENTS_CONSULTER", List.of("jour", "caisse")),
            new Canevas("CAN-02", "Cantine", "Rapport mensuel de la cantine", "FACTURES_CLIENTS_CONSULTER", List.of("mois", "caisse")),
            new Canevas("CAN-03", "Cantine", "Catalogue des produits, marges et état du stock", "ARTICLES_CONSULTER", List.of("arrete")),
            new Canevas("CAN-04", "Cantine", "Journal des ventes (commandes et factures)", "FACTURES_CLIENTS_CONSULTER", List.of("periode")),
            new Canevas("CAN-05", "Cantine", "Encaissements des clients (paiements)", "FACTURES_CLIENTS_CONSULTER", List.of("periode")),
            new Canevas("CAN-06", "Cantine", "Facture à imprimer", "FACTURES_CLIENTS_CONSULTER", List.of("facture")),
            new Canevas("PRS-01", "Présences du personnel", "Feuille de présence mensuelle", "PRESENCES_CONSULTER", List.of("mois")),
            new Canevas("PRS-02", "Présences du personnel", "Présences à temps partiel (heures)", "PRESENCES_CONSULTER", List.of("periode")),
            new Canevas("PRS-03", "Présences du personnel", "Pointage des journaliers (fiche à remplir)", "PRESENCES_CONSULTER", List.of()),
            new Canevas("PRS-04", "Présences du personnel", "Récapitulatif des présences", "PRESENCES_CONSULTER", List.of("periode")),
            new Canevas("SUI-01", "Suivi, évaluation, procédures et pièces administratives", "Tableau de suivi des activités", "ACTIVITES_PROJET_CONSULTER", List.of()),
            new Canevas("EVA-01", "Suivi, évaluation, procédures et pièces administratives", "Fiches d'évaluation", "EVALUATIONS_PERSONNEL_CONSULTER", List.of("periode")),
            new Canevas("PRC-01", "Suivi, évaluation, procédures et pièces administratives", "Procédure de dépense (manuel)", "UTILISATEURS_CONSULTER", List.of()),
            new Canevas("PRC-02", "Suivi, évaluation, procédures et pièces administratives", "Registre du courrier", "DOCUMENTS_CONSULTER", List.of("periode")),
            new Canevas("PRC-03", "Suivi, évaluation, procédures et pièces administratives", "Registre des pièces administratives", "DOCUMENTS_CONSULTER", List.of("periode")));

    private final JdbcTemplate jdbc;
    private final EtatsComptablesService etats;
    private final EtatsFinanciersService financiers;
    private final CanevasModulesService modules;
    private final CanevasComplementsService complements;

    public CanevasService(JdbcTemplate jdbc, EtatsComptablesService etats, EtatsFinanciersService financiers, CanevasModulesService modules,
                          CanevasComplementsService complements) {
        this.complements = complements;
        this.jdbc = jdbc;
        this.etats = etats;
        this.financiers = financiers;
        this.modules = modules;
    }

    public static Canevas canevas(String code) {
        return CATALOGUE.stream().filter(c -> c.code().equalsIgnoreCase(code)).findFirst()
                .orElseThrow(() -> new BusinessException("CANEVAS", "Canevas inconnu : " + code));
    }

    /** Paramètres reçus de l'écran (tous facultatifs). */
    public record Parametres(Long exerciceId, LocalDate du, LocalDate au, Long journalId, String compteDebut, String compteFin, Long tiersId,
                             Long caisseId, Long compteBancaireId, Long pieceId, Long immobilisationId, Long articleId, Long periodePaieId,
                             Long ordreProductionId, Long bailleurId, Long factureId) {
    }

    public Map<String, Object> donnees(String code, Parametres p) {
        Canevas cv = canevas(code);
        EtatsComptablesService.Contexte c = etats.contexte(p.exerciceId(), p.du(), p.au());
        List<List<Object>> lignes;
        List<String> precisions = new ArrayList<>();
        Map<String, Object> cellules = new LinkedHashMap<>();
        switch (cv.code()) {
            case "ADM-01" -> lignes = adm01(c);
            case "ADM-03" -> lignes = adm03(c);
            case "ADM-04" -> lignes = adm04(c);
            case "ADM-05" -> lignes = adm05();
            case "CPT-01" -> lignes = cpt01(c);
            case "CPT-02" -> lignes = cpt02(c, p, precisions);
            case "CPT-03" -> lignes = cpt03(p, precisions);
            case "CPT-04" -> lignes = cpt04(c, p, precisions);
            case "CPT-05" -> lignes = cpt05(c);
            case "CPT-06" -> lignes = cpt06(c);
            case "TRE-01" -> lignes = livre(c, "caisses", "caisse_id", p.caisseId(), precisions, false);
            case "TRE-02" -> lignes = livre(c, "comptes_bancaires", "compte_bancaire_id", p.compteBancaireId(), precisions, true);
            case "TRE-03" -> lignes = tre03(c, p, precisions);
            case "TRE-07" -> lignes = tre07(c);
            default -> lignes = CanevasComplementsService.gere(cv.code()) ? complements.lignes(cv.code(), c, p, precisions, cellules)
                    : modules.lignes(cv.code(), c, p, precisions, cellules);
        }
        Map<String, Object> entete = new LinkedHashMap<>();
        entete.put("exercice", c.codeExercice());
        entete.put("periode", "du " + c.debut().format(FR) + " au " + c.fin().format(FR));
        entete.put("etablePar", nomUtilisateur(SecurityUtils.utilisateurIdCourant()));
        entete.put("date", LocalDate.now().format(FR));
        entete.put("entite", jdbc.queryForList("SELECT CONCAT(code, ' — ', nom) FROM entites WHERE id = ?", String.class, c.entiteId())
                .stream().findFirst().orElse(""));
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("code", cv.code());
        out.put("module", cv.module());
        out.put("intitule", cv.intitule());
        out.put("entete", entete);
        out.put("precisions", String.join(" — ", precisions));
        out.put("lignes", lignes);
        out.put("cellules", cellules);
        return out;
    }

    // ------------------------------------------------------------------ Paramétrage et administration

    private List<List<Object>> adm01(EtatsComptablesService.Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : jdbc.queryForList("SELECT u.id, TRIM(CONCAT(COALESCE(u.nom,''), ' ', COALESCE(u.prenom,''))) AS nom, u.nom_utilisateur, "
                + "u.statut, u.created_at, u.updated_at, "
                + "(SELECT GROUP_CONCAT(DISTINCT ro.nom ORDER BY ro.nom SEPARATOR ', ') FROM utilisateur_roles ur JOIN roles ro ON ro.id = ur.role_id "
                + "  WHERE ur.utilisateur_id = u.id AND ur.deleted_at IS NULL) AS profil, "
                + "(SELECT s.nom FROM affectations_personnel a JOIN services s ON s.id = a.service_id WHERE a.employe_id = u.employe_id "
                + "  AND a.deleted_at IS NULL ORDER BY a.date_debut DESC LIMIT 1) AS service, "
                + "(SELECT po.libelle FROM affectations_personnel a JOIN postes po ON po.id = a.poste_id WHERE a.employe_id = u.employe_id "
                + "  AND a.deleted_at IS NULL ORDER BY a.date_debut DESC LIMIT 1) AS fonction "
                + "FROM utilisateurs u WHERE u.deleted_at IS NULL AND (u.entite_id = ? OR u.entite_id IS NULL) ORDER BY nom", c.entiteId())) {
            boolean actif = "ACTIF".equalsIgnoreCase(String.valueOf(r.get("statut")));
            out.add(Arrays.asList(r.get("nom"), r.get("service"), r.get("fonction"), r.get("profil"), r.get("nom_utilisateur"),
                    date(r.get("created_at")), actif ? null : date(r.get("updated_at")), actif ? "Actif" : "Désactivé"));
        }
        return out;
    }

    private List<List<Object>> adm03(EtatsComptablesService.Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : jdbc.queryForList("SELECT h.date_action, TRIM(CONCAT(COALESCE(u.nom,''), ' ', COALESCE(u.prenom,''))) AS utilisateur, "
                + "h.module, h.table_concernee, h.enregistrement_id, h.action, h.description_action, "
                + "CAST(h.ancienne_valeur AS CHAR) AS ancienne, CAST(h.nouvelle_valeur AS CHAR) AS nouvelle "
                + "FROM historique_audit h LEFT JOIN utilisateurs u ON u.id = h.utilisateur_id "
                + "WHERE (h.entite_id = ? OR h.entite_id IS NULL) AND DATE(h.date_action) BETWEEN ? AND ? AND h.deleted_at IS NULL "
                + "ORDER BY h.date_action LIMIT 20000", c.entiteId(), c.debut(), c.fin())) {
            java.time.LocalDateTime dt = ((java.sql.Timestamp) r.get("date_action")).toLocalDateTime();
            String ref = r.get("table_concernee") + (r.get("enregistrement_id") != null ? " #" + r.get("enregistrement_id") : "");
            out.add(Arrays.asList(dt.toLocalDate(), dt.toLocalTime().withNano(0).toString(), r.get("utilisateur"), r.get("module"), humain(r.get("action")),
                    r.get("description_action"), ref, null, court(r.get("ancienne")), court(r.get("nouvelle"))));
        }
        return out;
    }

    private List<List<Object>> adm04(EtatsComptablesService.Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : jdbc.queryForList("SELECT e.code, p.libelle, p.date_debut, p.date_fin, p.statut, "
                + "(SELECT MAX(cc.date_cloture) FROM clotures_comptables cc WHERE cc.periode_comptable_id = p.id AND cc.deleted_at IS NULL) AS date_cloture "
                + "FROM periodes_comptables p JOIN exercices_comptables e ON e.id = p.exercice_comptable_id "
                + "WHERE e.entite_id = ? AND p.deleted_at IS NULL AND e.deleted_at IS NULL ORDER BY e.date_debut, p.numero", c.entiteId())) {
            boolean close = String.valueOf(r.get("statut")).toUpperCase().startsWith("CLOTUR");
            out.add(Arrays.asList(r.get("code"), r.get("libelle"), date(r.get("date_debut")), date(r.get("date_fin")), humain(r.get("statut")),
                    close ? "Oui" : "Non", close ? date(r.get("date_cloture")) : null));
        }
        return out;
    }

    private List<List<Object>> adm05() {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : jdbc.queryForList("SELECT s.code AS source, c.code AS cible, s.libelle, t.taux, t.date_application "
                + "FROM taux_change t JOIN devises s ON s.id = t.devise_source_id JOIN devises c ON c.id = t.devise_cible_id "
                + "WHERE t.deleted_at IS NULL ORDER BY t.date_application DESC, s.code")) {
            BigDecimal taux = bd(r.get("taux"));
            out.add(Arrays.asList(r.get("source"), r.get("cible"), r.get("libelle"), taux, date(r.get("date_application")), BigDecimal.ONE, taux));
        }
        return out;
    }

    // ------------------------------------------------------------------ Comptabilité générale

    private List<List<Object>> cpt01(EtatsComptablesService.Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : jdbc.queryForList("SELECT cc.numero_compte, cc.libelle, cc.classe, cc.nature_solde FROM comptes_comptables cc "
                + "JOIN plans_comptables p ON p.id = cc.plan_comptable_id WHERE p.est_actif = TRUE AND cc.deleted_at IS NULL "
                + "ORDER BY cc.numero_compte")) {
            String num = String.valueOf(r.get("numero_compte"));
            String classe = String.valueOf(r.get("classe"));
            out.add(Arrays.asList(num.length() <= 3 ? num : num.substring(0, 3), num.length() > 3 ? num : null, r.get("libelle"), classe,
                    "CREDITEUR".equals(r.get("nature_solde")) ? "Crédit" : "DEBITEUR".equals(r.get("nature_solde")) ? "Débit" : "Débit ou crédit",
                    classe.compareTo("5") <= 0 ? "Bilan" : "Gestion (résultat)"));
        }
        return out;
    }

    @SuppressWarnings("unchecked")
    private List<List<Object>> cpt02(EtatsComptablesService.Contexte c, Parametres p, List<String> precisions) {
        Map<String, Object> j = etats.journal(c.exerciceId(), c.debut(), c.fin(), p.journalId());
        if (p.journalId() != null) {
            precisions.add("Journal : " + libelle("journaux_comptables", p.journalId()));
        }
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> piece : (List<Map<String, Object>>) j.get("pieces")) {
            for (Map<String, Object> l : (List<Map<String, Object>>) piece.get("lignes")) {
                out.add(Arrays.asList(date(l.get("date_comptable")), l.get("numero_piece"), l.get("journal_code"), l.get("libelle"),
                        l.get("numero_compte"), bd(l.get("debit")), bd(l.get("credit"))));
            }
        }
        return out;
    }

    private List<List<Object>> cpt03(Parametres p, List<String> precisions) {
        if (p.pieceId() == null) {
            throw new BusinessException("CANEVAS", "Choisissez la pièce comptable à imprimer.");
        }
        List<Map<String, Object>> en = jdbc.queryForList("SELECT p.numero_piece, p.date_piece, p.libelle, j.code AS journal FROM pieces_comptables p "
                + "JOIN journaux_comptables j ON j.id = p.journal_id WHERE p.id = ?", p.pieceId());
        if (!en.isEmpty()) {
            Map<String, Object> e = en.get(0);
            precisions.add("Pièce " + e.get("numero_piece") + " du " + ((java.sql.Date) e.get("date_piece")).toLocalDate().format(FR)
                    + " — Journal " + e.get("journal") + " — " + e.get("libelle"));
        }
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> l : jdbc.queryForList("SELECT cc.numero_compte, l.libelle, l.debit, l.credit FROM pieces_comptables_lignes l "
                + "JOIN comptes_comptables cc ON cc.id = l.compte_comptable_id WHERE l.piece_comptable_id = ? AND l.deleted_at IS NULL "
                + "ORDER BY l.ordre_ligne, l.id", p.pieceId())) {
            out.add(Arrays.asList(l.get("numero_compte"), l.get("libelle"), bd(l.get("debit")), bd(l.get("credit"))));
        }
        return out;
    }

    @SuppressWarnings("unchecked")
    private List<List<Object>> cpt04(EtatsComptablesService.Contexte c, Parametres p, List<String> precisions) {
        Map<String, Object> gl = etats.grandLivre(c.exerciceId(), c.debut(), c.fin(), p.compteDebut(), p.compteFin(), p.tiersId(), null);
        if (p.compteDebut() != null && !p.compteDebut().isBlank() || p.compteFin() != null && !p.compteFin().isBlank()) {
            precisions.add("Comptes " + nz(p.compteDebut(), "début") + " à " + nz(p.compteFin(), "fin"));
        }
        if (p.tiersId() != null) {
            precisions.add("Tiers : " + libelle("tiers", p.tiersId()));
        }
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> cpt : (List<Map<String, Object>>) gl.get("comptes")) {
            String num = String.valueOf(cpt.get("numeroCompte"));
            BigDecimal ant = bd(cpt.get("soldeAnterieur"));
            if (ant.signum() != 0) {
                out.add(Arrays.asList(num, c.debut(), null, "Report à nouveau — " + cpt.get("libelle"),
                        ant.signum() > 0 ? ant : BigDecimal.ZERO, ant.signum() < 0 ? ant.negate() : BigDecimal.ZERO, ant));
            }
            for (Map<String, Object> l : (List<Map<String, Object>>) cpt.get("lignes")) {
                out.add(Arrays.asList(num, date(l.get("date_comptable")), l.get("numero_piece"), l.get("libelle"), bd(l.get("debit")),
                        bd(l.get("credit")), bd(l.get("solde"))));
            }
        }
        return out;
    }

    @SuppressWarnings("unchecked")
    private List<List<Object>> cpt05(EtatsComptablesService.Contexte c) {
        Map<String, Object> b = etats.balanceGenerale(c.exerciceId(), c.debut(), c.fin(), null, null);
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> l : (List<Map<String, Object>>) b.get("lignes")) {
            out.add(Arrays.asList(l.get("numeroCompte"), l.get("libelle"), bd(l.get("soldeAnterieurDebit")), bd(l.get("soldeAnterieurCredit")),
                    bd(l.get("mouvementDebit")), bd(l.get("mouvementCredit")), bd(l.get("soldeDebit")), bd(l.get("soldeCredit"))));
        }
        return out;
    }

    private static final Map<String, String> COMPTES_BILAN = Map.ofEntries(
            Map.entry("Immobilisations incorporelles", "20 (amort. 280)"),
            Map.entry("Immobilisations corporelles", "21 à 24 (amort. 281 à 284, 289)"),
            Map.entry("Immobilisations financières", "25 à 27 (dépr. 29)"),
            Map.entry("Stocks et en-cours", "3 (dépr. 39)"),
            Map.entry("Fournisseurs débiteurs, avances versées", "40 débiteurs"),
            Map.entry("Clients et comptes rattachés", "41 débiteurs"),
            Map.entry("Autres créances", "42 à 48 débiteurs"),
            Map.entry("Trésorerie — actif", "5 débiteurs"),
            Map.entry("Capital et dotations", "10"),
            Map.entry("Réserves", "11"),
            Map.entry("Report à nouveau et résultats antérieurs", "12"),
            Map.entry("Résultat net de l'exercice", "Classes 6 et 7"),
            Map.entry("Subventions d'investissement", "13, 14"),
            Map.entry("Provisions et comptes de liaison", "15, 18, 19"),
            Map.entry("Emprunts et dettes financières", "16, 17"),
            Map.entry("Fournisseurs", "40 créditeurs"),
            Map.entry("Clients créditeurs, avances reçues", "41 créditeurs"),
            Map.entry("Dettes fiscales et sociales", "42 à 44 créditeurs"),
            Map.entry("Autres dettes", "45 à 48 créditeurs"),
            Map.entry("Trésorerie — passif", "5 créditeurs"));

    @SuppressWarnings("unchecked")
    private List<List<Object>> cpt06(EtatsComptablesService.Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (List<Object> l : cpt06Brut(c)) {
            List<Object> plus = new ArrayList<>(l);
            if (l.get(2) instanceof BigDecimal n && l.get(3) instanceof BigDecimal n1) {
                BigDecimal v = n.subtract(n1);
                plus.add(v);
                plus.add(n1.signum() == 0 ? null : v.divide(n1.abs(), 4, java.math.RoundingMode.HALF_UP));
            }
            out.add(plus);
        }
        return out;
    }

    @SuppressWarnings("unchecked")
    private List<List<Object>> cpt06Brut(EtatsComptablesService.Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        Map<String, Object> bilan = financiers.bilan(c.exerciceId(), c.fin());
        Map<String, Object> bilanN1 = null;
        List<Map<String, Object>> prev = jdbc.queryForList("SELECT id, date_fin FROM exercices_comptables WHERE entite_id = ? AND date_fin < ? "
                + "AND deleted_at IS NULL ORDER BY date_fin DESC LIMIT 1", c.entiteId(), c.debutExercice());
        if (!prev.isEmpty()) {
            bilanN1 = financiers.bilan(((Number) prev.get(0).get("id")).longValue(), ((java.sql.Date) prev.get(0).get("date_fin")).toLocalDate());
        }
        for (String cote : List.of("actif", "passif")) {
            out.add(Arrays.asList("BILAN — " + cote.toUpperCase(), null, null, null));
            List<Map<String, Object>> ls = (List<Map<String, Object>>) bilan.get(cote);
            List<Map<String, Object>> ls1 = bilanN1 == null ? List.of() : (List<Map<String, Object>>) bilanN1.get(cote);
            for (int i = 0; i < ls.size(); i++) {
                Map<String, Object> l = ls.get(i);
                Object n1 = i < ls1.size() ? bd(ls1.get(i).get("net")) : BigDecimal.ZERO;
                out.add(Arrays.asList(l.get("libelle"), COMPTES_BILAN.getOrDefault(String.valueOf(l.get("libelle")), ""), bd(l.get("net")), n1));
            }
            out.add(Arrays.asList("Total " + cote, null, bd(bilan.get("actif".equals(cote) ? "totalActif" : "totalPassif")),
                    bilanN1 == null ? BigDecimal.ZERO : bd(bilanN1.get("actif".equals(cote) ? "totalActif" : "totalPassif"))));
        }
        Map<String, Object> cr = financiers.compteDeResultat(c.exerciceId(), c.fin());
        out.add(Arrays.asList("COMPTE DE RÉSULTAT", null, null, null));
        for (Map<String, Object> s : (List<Map<String, Object>>) cr.get("sections")) {
            for (Map<String, Object> l : (List<Map<String, Object>>) s.get("lignes")) {
                out.add(Arrays.asList(l.get("code") + " — " + l.get("libelle"), l.get("racines"), bd(l.get("montant")), bd(l.get("montantN1"))));
            }
            out.add(Arrays.asList("Total " + String.valueOf(s.get("titre")).toLowerCase(), null, bd(s.get("total")), bd(s.get("totalN1"))));
        }
        Map<String, Object> soldes = (Map<String, Object>) cr.get("soldes");
        out.add(Arrays.asList("Résultat net de l'exercice", "Produits − charges", bd(soldes.get("resultatNet")), bd(soldes.get("resultatNetN1"))));
        return out;
    }

    // ------------------------------------------------------------------ Trésorerie

    /** TRE-01 (caisse) et TRE-02 (banque) : solde de départ, mouvements, solde cumulé. */
    private List<List<Object>> livre(EtatsComptablesService.Contexte c, String table, String colonne, Long id, List<String> precisions, boolean banque) {
        Long cible = id;
        if (cible == null) {
            List<Long> l = jdbc.queryForList("SELECT id FROM " + table + " WHERE (entite_id = ? OR entite_id IS NULL) AND deleted_at IS NULL ORDER BY id LIMIT 1",
                    Long.class, c.entiteId());
            if (l.isEmpty()) {
                throw new BusinessException("CANEVAS", banque ? "Aucun compte bancaire." : "Aucune caisse.");
            }
            cible = l.get(0);
        }
        String nom = libelle(table, cible);
        precisions.add((banque ? "Compte bancaire : " : "Caisse : ") + nom);
        BigDecimal solde = bd(jdbc.queryForObject("SELECT COALESCE(solde_initial,0) FROM " + table + " WHERE id = ?", BigDecimal.class, cible))
                .add(bd(jdbc.queryForObject("SELECT COALESCE(SUM(CASE WHEN sens = 'ENTREE' THEN montant ELSE -montant END),0) FROM mouvements_tresorerie "
                        + "WHERE " + colonne + " = ? AND statut <> 'ANNULE' AND deleted_at IS NULL AND DATE(date_mouvement) < ?", BigDecimal.class, cible, c.debut())));
        List<List<Object>> out = new ArrayList<>();
        // le solde de départ est porté en entrée (ou en sortie s'il est négatif) : total entrées − total sorties = solde final
        BigDecimal e0 = solde.signum() > 0 ? solde : BigDecimal.ZERO;
        BigDecimal s0 = solde.signum() < 0 ? solde.negate() : BigDecimal.ZERO;
        out.add(banque ? Arrays.asList(c.debut(), null, "Solde au " + c.debut().format(FR), nom, e0, s0, solde)
                : Arrays.asList(c.debut(), null, "Solde au " + c.debut().format(FR), e0, s0, solde));
        for (Map<String, Object> m : jdbc.queryForList("SELECT m.date_mouvement, m.reference, m.libelle, m.sens, m.montant, p.numero_piece "
                + "FROM mouvements_tresorerie m LEFT JOIN pieces_comptables p ON p.id = m.piece_comptable_id "
                + "WHERE m." + colonne + " = ? AND m.statut <> 'ANNULE' AND m.deleted_at IS NULL AND DATE(m.date_mouvement) BETWEEN ? AND ? "
                + "ORDER BY m.date_mouvement, m.id", cible, c.debut(), c.fin())) {
            boolean entree = "ENTREE".equals(m.get("sens"));
            BigDecimal mt = bd(m.get("montant"));
            solde = entree ? solde.add(mt) : solde.subtract(mt);
            Object piece = m.get("numero_piece") != null ? m.get("numero_piece") : m.get("reference");
            out.add(banque
                    ? Arrays.asList(date(m.get("date_mouvement")), m.get("reference") != null ? m.get("reference") : piece, m.get("libelle"), nom,
                            entree ? mt : BigDecimal.ZERO, entree ? BigDecimal.ZERO : mt, solde)
                    : Arrays.asList(date(m.get("date_mouvement")), piece, m.get("libelle"), entree ? mt : BigDecimal.ZERO, entree ? BigDecimal.ZERO : mt, solde));
        }
        return out;
    }

    /**
     * TRE-03 : chaque opération en comptabilité face à sa ligne de relevé. Colonnes B à N :
     * date, référence, libellé, compta débit (entrée), compta crédit (sortie), date relevé, libellé relevé, relevé débit, relevé crédit,
     * montant en retard (en comptabilité, pas encore au relevé), montant en avance (au relevé, pas en comptabilité), écart, rapprochement.
     */
    private List<List<Object>> tre03(EtatsComptablesService.Contexte c, Parametres p, List<String> precisions) {
        Long cb = p.compteBancaireId();
        if (cb == null) {
            List<Long> l = jdbc.queryForList("SELECT id FROM comptes_bancaires WHERE entite_id = ? AND deleted_at IS NULL ORDER BY id LIMIT 1", Long.class, c.entiteId());
            if (l.isEmpty()) {
                throw new BusinessException("CANEVAS", "Aucun compte bancaire.");
            }
            cb = l.get(0);
        }
        precisions.add("Compte bancaire : " + libelle("comptes_bancaires", cb));
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> o : jdbc.queryForList("SELECT o.date_operation, o.reference_banque, o.libelle, o.sens, o.montant, "
                + "r.date_operation AS r_date, r.libelle AS r_libelle, r.debit AS r_debit, r.credit AS r_credit "
                + "FROM operations_bancaires o LEFT JOIN releves_bancaires_lignes r ON r.id = o.releve_bancaire_ligne_id "
                + "WHERE o.compte_bancaire_id = ? AND o.deleted_at IS NULL AND o.date_operation BETWEEN ? AND ? ORDER BY o.date_operation, o.id",
                cb, c.debut(), c.fin())) {
            boolean entree = "ENTREE".equals(o.get("sens"));
            BigDecimal mt = bd(o.get("montant"));
            BigDecimal cd = entree ? mt : BigDecimal.ZERO;
            BigDecimal cc = entree ? BigDecimal.ZERO : mt;
            boolean pointe = o.get("r_date") != null;
            BigDecimal rd = pointe ? bd(o.get("r_debit")) : null;
            BigDecimal rc = pointe ? bd(o.get("r_credit")) : null;
            // vu de la banque : notre entrée est un crédit au relevé, notre sortie un débit
            BigDecimal ecart = pointe ? cd.subtract(cc).subtract(rc.subtract(rd)) : BigDecimal.ZERO;
            out.add(Arrays.asList(date(o.get("date_operation")), o.get("reference_banque"), o.get("libelle"), cd, cc,
                    pointe ? date(o.get("r_date")) : null, o.get("r_libelle"), rd, rc, pointe ? null : mt, null, ecart,
                    pointe ? (ecart.signum() == 0 ? "Rapproché" : "Écart") : "En attente du relevé"));
        }
        for (Map<String, Object> r : jdbc.queryForList("SELECT r.date_operation, r.reference_banque, r.libelle, r.debit, r.credit FROM releves_bancaires_lignes r "
                + "JOIN releves_bancaires rb ON rb.id = r.releve_bancaire_id WHERE rb.compte_bancaire_id = ? AND r.deleted_at IS NULL "
                + "AND r.date_operation BETWEEN ? AND ? AND NOT EXISTS (SELECT 1 FROM operations_bancaires o WHERE o.releve_bancaire_ligne_id = r.id "
                + "AND o.deleted_at IS NULL) ORDER BY r.date_operation, r.id", cb, c.debut(), c.fin())) {
            BigDecimal rd = bd(r.get("debit"));
            BigDecimal rc = bd(r.get("credit"));
            out.add(Arrays.asList(null, r.get("reference_banque"), null, null, null, date(r.get("date_operation")), r.get("libelle"), rd, rc, null,
                    rc.subtract(rd).abs(), rd.subtract(rc), "Non comptabilisé"));
        }
        return out;
    }

    private List<List<Object>> tre07(EtatsComptablesService.Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        LocalDate aujourdhui = LocalDate.now();
        for (Map<String, Object> a : jdbc.queryForList("SELECT a.date_avance, a.date_echeance_justification, a.objet, a.montant_accorde, "
                + "COALESCE(a.montant_justifie,0) + COALESCE(a.montant_rembourse,0) AS justifie, "
                + "COALESCE(e.nom_complet, TRIM(CONCAT(COALESCE(e.nom,''), ' ', COALESCE(e.prenom,''))), t.denomination, t.nom) AS beneficiaire "
                + "FROM avances a LEFT JOIN employes e ON e.id = a.employe_id LEFT JOIN tiers t ON t.id = a.beneficiaire_id "
                + "WHERE a.entite_id = ? AND a.deleted_at IS NULL AND a.date_avance BETWEEN ? AND ? ORDER BY a.date_avance, a.id",
                c.entiteId(), c.debut(), c.fin())) {
            LocalDate d = date(a.get("date_avance"));
            LocalDate lim = date(a.get("date_echeance_justification"));
            BigDecimal mt = bd(a.get("montant_accorde"));
            BigDecimal j = bd(a.get("justifie"));
            BigDecimal reste = mt.subtract(j);
            String statut = reste.signum() <= 0 ? "Soldée" : (lim != null && aujourdhui.isAfter(lim) ? "En retard" : "En cours");
            out.add(Arrays.asList(d, a.get("beneficiaire"), a.get("objet"), mt, d != null && lim != null ? ChronoUnit.DAYS.between(d, lim) : null,
                    lim, j, reste, statut));
        }
        return out;
    }

    // ------------------------------------------------------------------ outils

    private String nomUtilisateur(Long id) {
        if (id == null) {
            return "";
        }
        return jdbc.queryForList("SELECT TRIM(CONCAT(COALESCE(nom,''), ' ', COALESCE(prenom,''))) FROM utilisateurs WHERE id = ?", String.class, id)
                .stream().findFirst().orElse("");
    }

    private String libelle(String table, Long id) {
        String expr = switch (table) {
            case "tiers" -> "CONCAT(COALESCE(comptes_auxiliaires, code), ' — ', COALESCE(NULLIF(denomination,''), nom))";
            case "comptes_bancaires", "caisses", "journaux_comptables" -> "CONCAT(code, ' — ', libelle)";
            default -> "CAST(id AS CHAR)";
        };
        return jdbc.queryForList("SELECT " + expr + " FROM " + table + " WHERE id = ?", String.class, id).stream().findFirst().orElse("#" + id);
    }

    private static LocalDate date(Object o) {
        if (o instanceof java.sql.Date d) {
            return d.toLocalDate();
        }
        if (o instanceof java.sql.Timestamp t) {
            return t.toLocalDateTime().toLocalDate();
        }
        if (o instanceof java.time.LocalDateTime t) {
            return t.toLocalDate();
        }
        if (o instanceof LocalDate d) {
            return d;
        }
        return null;
    }

    private static BigDecimal bd(Object o) {
        return o == null ? BigDecimal.ZERO : new BigDecimal(String.valueOf(o));
    }

    private static String humain(Object o) {
        if (o == null) {
            return null;
        }
        String s = String.valueOf(o).replace('_', ' ').toLowerCase();
        return s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    private static String court(Object o) {
        if (o == null) {
            return null;
        }
        String s = String.valueOf(o);
        return s.length() > 300 ? s.substring(0, 300) + "…" : s;
    }

    private static String nz(String s, String defaut) {
        return s == null || s.isBlank() ? defaut : s;
    }
}
