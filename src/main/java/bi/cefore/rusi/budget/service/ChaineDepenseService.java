package bi.cefore.rusi.budget.service;

import bi.cefore.rusi.audit.service.AuditService;
import bi.cefore.rusi.budget.entity.Budget;
import bi.cefore.rusi.budget.entity.EngagementBudgetaire;
import bi.cefore.rusi.budget.entity.LigneBudgetaire;
import bi.cefore.rusi.budget.entity.LiquidationBudgetaire;
import bi.cefore.rusi.budget.entity.OrdonnancementBudgetaire;
import bi.cefore.rusi.budget.entity.ReallocationBudgetaire;
import bi.cefore.rusi.budget.entity.RevisionBudgetaire;
import bi.cefore.rusi.budget.repository.BudgetRepository;
import bi.cefore.rusi.budget.repository.EngagementBudgetaireRepository;
import bi.cefore.rusi.budget.repository.LigneBudgetaireRepository;
import bi.cefore.rusi.budget.repository.LiquidationBudgetaireRepository;
import bi.cefore.rusi.budget.repository.OrdonnancementBudgetaireRepository;
import bi.cefore.rusi.budget.repository.ReallocationBudgetaireRepository;
import bi.cefore.rusi.budget.repository.RevisionBudgetaireRepository;
import bi.cefore.rusi.comptabilite.entity.PieceComptable;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService.LigneGeneree;
import bi.cefore.rusi.referentiel.service.GenerateurNumeroService;
import bi.cefore.rusi.referentiel.service.ParametreService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.exception.ResourceNotFoundException;
import bi.cefore.rusi.shared.util.MoneyUtils;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Chaîne de la dépense publique : engagement (réservation des crédits) → liquidation (service fait, écriture de charge)
 * → ordonnancement (ordre de paiement) → paiement (trésorerie). Contrôle de disponibilité intégrant les engagements.
 */
@Service
public class ChaineDepenseService {

    private final BudgetRepository budgets;
    private final LigneBudgetaireRepository lignes;
    private final EngagementBudgetaireRepository engagements;
    private final LiquidationBudgetaireRepository liquidations;
    private final OrdonnancementBudgetaireRepository ordonnancements;
    private final ReallocationBudgetaireRepository reallocations;
    private final RevisionBudgetaireRepository revisions;
    private final ComptabilisationService compta;
    private final ParametreService parametres;
    private final GenerateurNumeroService numeros;
    private final AuditService audit;
    private final DataScopeService scope;
    private final JdbcTemplate jdbc;

    public ChaineDepenseService(BudgetRepository budgets, LigneBudgetaireRepository lignes, EngagementBudgetaireRepository engagements,
                                LiquidationBudgetaireRepository liquidations, OrdonnancementBudgetaireRepository ordonnancements,
                                ReallocationBudgetaireRepository reallocations, RevisionBudgetaireRepository revisions,
                                ComptabilisationService compta, ParametreService parametres, GenerateurNumeroService numeros,
                                AuditService audit, DataScopeService scope, JdbcTemplate jdbc) {
        this.budgets = budgets;
        this.lignes = lignes;
        this.engagements = engagements;
        this.liquidations = liquidations;
        this.ordonnancements = ordonnancements;
        this.reallocations = reallocations;
        this.revisions = revisions;
        this.compta = compta;
        this.parametres = parametres;
        this.numeros = numeros;
        this.audit = audit;
        this.scope = scope;
        this.jdbc = jdbc;
    }

    // ================================================================ budget

    @Transactional
    public Budget soumettreBudget(Long id) {
        Budget b = budget(id);
        statut(b.getStatut(), "BROUILLON", "REJETE");
        b.setMontantTotal(totalLignes(id));
        b.setStatut("SOUMIS");
        return budgets.save(b);
    }

    @Transactional
    public Budget approuverBudget(Long id) {
        Budget b = budget(id);
        statut(b.getStatut(), "SOUMIS");
        for (LigneBudgetaire l : lignesDuBudget(id)) {
            if (MoneyUtils.nz(l.getMontantRevise()).signum() == 0) {
                l.setMontantRevise(MoneyUtils.nz(l.getMontantInitial()));
                lignes.save(l);
            }
        }
        b.setMontantTotal(totalLignes(id));
        b.setStatut("APPROUVE");
        b.setApprouvePar(SecurityUtils.utilisateurIdCourant());
        b.setDateApprobation(LocalDate.now());
        Budget s = budgets.save(b);
        historique(b.getEntiteId(), id, null, "APPROBATION", null, String.valueOf(b.getMontantTotal()), null);
        return s;
    }

    @Transactional
    public Budget rejeterBudget(Long id, String motif) {
        Budget b = budget(id);
        statut(b.getStatut(), "SOUMIS");
        b.setStatut("REJETE");
        historique(b.getEntiteId(), id, null, "REJET", null, null, motif);
        return budgets.save(b);
    }

    public BigDecimal creditDisponible(Long ligneId) {
        LigneBudgetaire l = ligne(ligneId);
        return dotation(l).subtract(MoneyUtils.nz(l.getMontantEngage()));
    }

    // ================================================================ engagement

    @Transactional
    public EngagementBudgetaire validerEngagement(Long id) {
        EngagementBudgetaire e = engagements.findById(id).orElseThrow(() -> new ResourceNotFoundException("engagements_budgetaires", id));
        scope.verifierEntite(e.getEntiteId());
        statut(e.getStatut(), "BROUILLON", "SOUMIS");
        LigneBudgetaire l = ligne(e.getLigneBudgetaireId());
        Budget b = budget(l.getBudgetId());
        if (!"APPROUVE".equals(b.getStatut())) {
            throw new BusinessException("BUDGET_NON_APPROUVE", "Le budget « " + b.getLibelle() + " » n'est pas approuvé : engagement impossible.");
        }
        verifierExerciceOuvert(e.getExerciceBudgetaireId());
        verifierTrimestreOuvert(e.getExerciceBudgetaireId(), e.getDateEngagement(), "l'engagement");
        BigDecimal dispo = dotation(l).subtract(MoneyUtils.nz(l.getMontantEngage()));
        if (e.getMontantEngage().compareTo(dispo) > 0 && parametres.booleen(e.getEntiteId(), "CONTROLE_BUDGETAIRE_BLOQUANT", true)) {
            throw new BusinessException("CREDIT_INSUFFISANT", "Crédit insuffisant sur la ligne " + l.getCode() + " : disponible "
                    + dispo.toPlainString() + ", demandé " + e.getMontantEngage().toPlainString() + ".");
        }
        l.setMontantEngage(MoneyUtils.nz(l.getMontantEngage()).add(e.getMontantEngage()));
        lignes.save(l);
        e.setStatut("VALIDE");
        e.setValidePar(SecurityUtils.utilisateurIdCourant());
        e.setDateValidation(LocalDateTime.now());
        historique(e.getEntiteId(), l.getBudgetId(), l.getId(), "ENGAGEMENT", dispo.toPlainString(), e.getMontantEngage().toPlainString(), e.getNumeroEngagement());
        return engagements.save(e);
    }

    @Transactional
    public EngagementBudgetaire annulerEngagement(Long id, String motif) {
        EngagementBudgetaire e = engagements.findById(id).orElseThrow(() -> new ResourceNotFoundException("engagements_budgetaires", id));
        scope.verifierEntite(e.getEntiteId());
        if ("VALIDE".equals(e.getStatut())) {
            BigDecimal liquide = somme("SELECT COALESCE(SUM(montant_liquide),0) FROM liquidations_budgetaires WHERE engagement_id = ? AND statut = 'VALIDEE' "
                    + "AND deleted_at IS NULL", id);
            if (liquide.signum() > 0) {
                throw new BusinessException("ENGAGEMENT_LIQUIDE", "Engagement déjà liquidé : annulez d'abord les liquidations.");
            }
            LigneBudgetaire l = ligne(e.getLigneBudgetaireId());
            l.setMontantEngage(MoneyUtils.nz(l.getMontantEngage()).subtract(e.getMontantEngage()));
            lignes.save(l);
            historique(e.getEntiteId(), l.getBudgetId(), l.getId(), "ANNULATION_ENGAGEMENT", e.getMontantEngage().toPlainString(), "0", motif);
        } else {
            statut(e.getStatut(), "BROUILLON", "SOUMIS");
        }
        e.setStatut("ANNULE");
        return engagements.save(e);
    }

    // ================================================================ liquidation

    @Transactional
    public LiquidationBudgetaire validerLiquidation(Long id) {
        LiquidationBudgetaire q = liquidations.findById(id).orElseThrow(() -> new ResourceNotFoundException("liquidations_budgetaires", id));
        scope.verifierEntite(q.getEntiteId());
        statut(q.getStatut(), "BROUILLON", "SOUMISE");
        verifierTrimestreOuvert(q.getExerciceBudgetaireId(), q.getDateLiquidation(), "la liquidation");
        EngagementBudgetaire e = engagements.findById(q.getEngagementId()).orElseThrow(() -> new ResourceNotFoundException("engagements_budgetaires", q.getEngagementId()));
        if (!"VALIDE".equals(e.getStatut())) {
            throw new BusinessException("ENGAGEMENT", "L'engagement " + e.getNumeroEngagement() + " n'est pas validé.");
        }
        BigDecimal deja = somme("SELECT COALESCE(SUM(montant_liquide),0) FROM liquidations_budgetaires WHERE engagement_id = ? AND statut = 'VALIDEE' "
                + "AND deleted_at IS NULL", e.getId());
        if (deja.add(q.getMontantLiquide()).compareTo(e.getMontantEngage()) > 0) {
            throw new BusinessException("LIQUIDATION_EXCESSIVE", "Le montant liquidé dépasse le reste à liquider de l'engagement ("
                    + e.getMontantEngage().subtract(deja).toPlainString() + ").");
        }
        Long tiers = q.getTiersId() != null ? q.getTiersId() : e.getTiersId();
        if (tiers == null) {
            throw new BusinessException("TIERS", "Le bénéficiaire (tiers) est obligatoire pour liquider.");
        }
        LigneBudgetaire l = ligne(q.getLigneBudgetaireId() != null ? q.getLigneBudgetaireId() : e.getLigneBudgetaireId());
        l.setMontantLiquide(MoneyUtils.nz(l.getMontantLiquide()).add(q.getMontantLiquide()));
        lignes.save(l);
        Long compteCharge = compteCharge(l, q.getEntiteId());
        Long fournisseur = parametres.compteTiers(q.getEntiteId(), "COMPTE_FOURNISSEUR", tiers);
        String lib = "Liquidation " + q.getNumeroLiquidation() + " — " + q.getObjet();
        PieceComptable p = compta.generer(q.getEntiteId(), "JOURNAL_ACHAT", q.getDateLiquidation(), lib, "ACHAT", "budget", "liquidations_budgetaires",
                q.getId(), List.of(LigneGeneree.debit(compteCharge, null, lib, q.getMontantLiquide()).avecProjet(e.getProjetId()),
                        LigneGeneree.credit(fournisseur, tiers, lib, q.getMontantLiquide())));
        q.setStatut("VALIDEE");
        q.setValidePar(SecurityUtils.utilisateurIdCourant());
        q.setDateValidation(LocalDateTime.now());
        q.setLigneBudgetaireId(l.getId());
        q.setTiersId(tiers);
        historique(q.getEntiteId(), l.getBudgetId(), l.getId(), "LIQUIDATION", null, q.getMontantLiquide().toPlainString(),
                q.getNumeroLiquidation() + " / pièce " + p.getNumeroPiece());
        return liquidations.save(q);
    }

    @Transactional
    public LiquidationBudgetaire annulerLiquidation(Long id, String motif) {
        LiquidationBudgetaire q = liquidations.findById(id).orElseThrow(() -> new ResourceNotFoundException("liquidations_budgetaires", id));
        scope.verifierEntite(q.getEntiteId());
        if ("VALIDEE".equals(q.getStatut())) {
            BigDecimal ord = somme("SELECT COALESCE(SUM(montant_ordonnance),0) FROM ordonnancements_budgetaires WHERE liquidation_id = ? AND statut = 'VALIDE' "
                    + "AND deleted_at IS NULL", id);
            if (ord.signum() > 0) {
                throw new BusinessException("LIQUIDATION_ORDONNANCEE", "Liquidation déjà ordonnancée : annulez d'abord l'ordonnancement.");
            }
            LigneBudgetaire l = ligne(q.getLigneBudgetaireId());
            l.setMontantLiquide(MoneyUtils.nz(l.getMontantLiquide()).subtract(q.getMontantLiquide()));
            lignes.save(l);
            for (Long pid : jdbc.queryForList("SELECT piece_comptable_id FROM generations_comptables WHERE source_table = 'liquidations_budgetaires' "
                    + "AND source_id = ? AND piece_comptable_id IS NOT NULL", Long.class, id)) {
                String st = jdbc.queryForObject("SELECT statut FROM pieces_comptables WHERE id = ?", String.class, pid);
                if ("COMPTABILISEE".equals(st)) {
                    compta.extourner(pid, LocalDate.now(), "Annulation liquidation " + q.getNumeroLiquidation() + (motif == null ? "" : " : " + motif));
                }
            }
        } else {
            statut(q.getStatut(), "BROUILLON", "SOUMISE");
        }
        q.setStatut("ANNULEE");
        return liquidations.save(q);
    }

    // ================================================================ ordonnancement

    @Transactional
    public OrdonnancementBudgetaire validerOrdonnancement(Long id) {
        OrdonnancementBudgetaire o = ordonnancements.findById(id).orElseThrow(() -> new ResourceNotFoundException("ordonnancements_budgetaires", id));
        scope.verifierEntite(o.getEntiteId());
        statut(o.getStatut(), "BROUILLON", "SOUMIS");
        verifierTrimestreOuvert(o.getExerciceBudgetaireId(), o.getDateOrdonnancement(), "l'ordonnancement");
        LiquidationBudgetaire q = liquidations.findById(o.getLiquidationId())
                .orElseThrow(() -> new ResourceNotFoundException("liquidations_budgetaires", o.getLiquidationId()));
        if (!"VALIDEE".equals(q.getStatut())) {
            throw new BusinessException("LIQUIDATION", "La liquidation " + q.getNumeroLiquidation() + " n'est pas validée.");
        }
        BigDecimal deja = somme("SELECT COALESCE(SUM(montant_ordonnance),0) FROM ordonnancements_budgetaires WHERE liquidation_id = ? AND statut = 'VALIDE' "
                + "AND deleted_at IS NULL", q.getId());
        if (deja.add(o.getMontantOrdonnance()).compareTo(q.getMontantLiquide()) > 0) {
            throw new BusinessException("ORDONNANCEMENT_EXCESSIF", "Le montant ordonnancé dépasse le reste à ordonnancer ("
                    + q.getMontantLiquide().subtract(deja).toPlainString() + ").");
        }
        LigneBudgetaire l = ligne(q.getLigneBudgetaireId());
        l.setMontantOrdonnance(MoneyUtils.nz(l.getMontantOrdonnance()).add(o.getMontantOrdonnance()));
        lignes.save(l);
        o.setStatut("VALIDE");
        o.setApprouvePar(SecurityUtils.utilisateurIdCourant());
        o.setDateApprobation(LocalDateTime.now());
        OrdonnancementBudgetaire saved = ordonnancements.save(o);
        Long modePaiement = o.getModePaiementId() != null ? o.getModePaiementId()
                : jdbc.queryForObject("SELECT id FROM modes_paiement WHERE code = 'VIREMENT' LIMIT 1", Long.class);
        String numero = numeros.prochainNumero(o.getEntiteId(), "ordres_paiement");
        jdbc.update("INSERT INTO ordres_paiement (entite_id, exercice_budgetaire_id, liquidation_id, ordonnancement_id, tiers_beneficiaire_id, mode_paiement_id, "
                        + "numero_ordre, date_ordre, objet, montant, devise_id, statut, prepare_par, created_at, created_by) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)",
                o.getEntiteId(), o.getExerciceBudgetaireId(), q.getId(), o.getId(), o.getBeneficiaireId(), modePaiement, numero, LocalDate.now(),
                ComptabilisationServiceTronque.tronquer("Paiement " + o.getNumeroOrdonnancement() + " — " + q.getObjet(), 255), o.getMontantOrdonnance(),
                deviseLigne(l), "BROUILLON", SecurityUtils.utilisateurIdCourant(), Timestamp.valueOf(LocalDateTime.now()), SecurityUtils.utilisateurIdCourant());
        historique(o.getEntiteId(), l.getBudgetId(), l.getId(), "ORDONNANCEMENT", null, o.getMontantOrdonnance().toPlainString(),
                o.getNumeroOrdonnancement() + " → ordre " + numero);
        return saved;
    }

    @Transactional
    public OrdonnancementBudgetaire annulerOrdonnancement(Long id, String motif) {
        OrdonnancementBudgetaire o = ordonnancements.findById(id).orElseThrow(() -> new ResourceNotFoundException("ordonnancements_budgetaires", id));
        scope.verifierEntite(o.getEntiteId());
        if ("VALIDE".equals(o.getStatut())) {
            Long payes = jdbc.queryForObject("SELECT COUNT(*) FROM ordres_paiement WHERE ordonnancement_id = ? AND statut = 'PAYE' AND deleted_at IS NULL",
                    Long.class, id);
            if (payes != null && payes > 0) {
                throw new BusinessException("ORDRE_PAYE", "L'ordre de paiement est déjà payé : annulez d'abord le paiement.");
            }
            LiquidationBudgetaire q = liquidations.findById(o.getLiquidationId()).orElseThrow();
            LigneBudgetaire l = ligne(q.getLigneBudgetaireId());
            l.setMontantOrdonnance(MoneyUtils.nz(l.getMontantOrdonnance()).subtract(o.getMontantOrdonnance()));
            lignes.save(l);
            jdbc.update("UPDATE ordres_paiement SET statut = 'ANNULE', motif_rejet = ?, updated_at = NOW() WHERE ordonnancement_id = ? AND statut <> 'PAYE'",
                    motif, id);
        } else {
            statut(o.getStatut(), "BROUILLON", "SOUMIS");
        }
        o.setStatut("ANNULE");
        return ordonnancements.save(o);
    }

    // ================================================================ modifications budgétaires

    @Transactional
    public ReallocationBudgetaire approuverReallocation(Long id) {
        ReallocationBudgetaire r = reallocations.findById(id).orElseThrow(() -> new ResourceNotFoundException("reallocations_budgetaires", id));
        statut(r.getStatut(), "BROUILLON", "SOUMIS", "SOUMISE");
        LigneBudgetaire src = ligne(r.getLigneSourceId());
        LigneBudgetaire dst = ligne(r.getLigneDestinationId());
        scope.verifierEntite(budget(src.getBudgetId()).getEntiteId());
        BigDecimal dispo = dotation(src).subtract(MoneyUtils.nz(src.getMontantEngage()));
        if (r.getMontant().compareTo(dispo) > 0) {
            throw new BusinessException("CREDIT_INSUFFISANT", "Crédit disponible insuffisant sur la ligne source (" + dispo.toPlainString() + ").");
        }
        src.setMontantRevise(dotation(src).subtract(r.getMontant()));
        dst.setMontantRevise(dotation(dst).add(r.getMontant()));
        lignes.save(src);
        lignes.save(dst);
        r.setStatut("APPROUVE");
        r.setApprouvePar(SecurityUtils.utilisateurIdCourant());
        r.setDateApprobation(LocalDateTime.now());
        historique(budget(src.getBudgetId()).getEntiteId(), src.getBudgetId(), src.getId(), "REALLOCATION", src.getCode(), dst.getCode(),
                r.getMontant().toPlainString());
        return reallocations.save(r);
    }

    @Transactional
    public RevisionBudgetaire approuverRevision(Long id) {
        RevisionBudgetaire r = revisions.findById(id).orElseThrow(() -> new ResourceNotFoundException("revisions_budgetaires", id));
        statut(r.getStatut(), "BROUILLON", "SOUMIS", "SOUMISE");
        Budget b = budget(r.getBudgetId());
        b.setMontantTotal(r.getMontantApres());
        b.setNumeroVersion(r.getNouvelleVersion());
        budgets.save(b);
        r.setStatut("APPROUVE");
        r.setApprouvePar(SecurityUtils.utilisateurIdCourant());
        r.setDateApprobation(LocalDateTime.now());
        historique(b.getEntiteId(), b.getId(), null, "REVISION", r.getMontantAvant().toPlainString(), r.getMontantApres().toPlainString(), r.getMotif());
        return revisions.save(r);
    }

    // ================================================================ exécution

    /**
     * Situation d'exécution par ligne : dotation, engagé, liquidé, ordonnancé, payé, disponible et taux.
     */
    public Map<String, Object> situation(Long entiteId, Long exerciceBudgetaireId, Long budgetId) {
        scope.verifierEntite(entiteId);
        StringBuilder sql = new StringBuilder("SELECT v.*, b.code AS budget_code, b.libelle AS budget_libelle, pg.code AS programme_code, "
                + "pg.libelle AS programme_libelle, a.code AS activite_code FROM v_execution_budgetaire v JOIN budgets b ON b.id = v.budget_id "
                + "JOIN lignes_budgetaires lb ON lb.id = v.ligne_budgetaire_id LEFT JOIN programmes_budgetaires pg ON pg.id = lb.programme_budgetaire_id "
                + "LEFT JOIN activites_ptba a ON a.id = lb.activite_ptba_id WHERE v.entite_id = ?");
        List<Object> args = new java.util.ArrayList<>(List.of(entiteId));
        if (exerciceBudgetaireId != null) {
            sql.append(" AND v.exercice_budgetaire_id = ?");
            args.add(exerciceBudgetaireId);
        }
        if (budgetId != null) {
            sql.append(" AND v.budget_id = ?");
            args.add(budgetId);
        }
        sql.append(" ORDER BY b.code, v.code");
        List<Map<String, Object>> rows = jdbc.queryForList(sql.toString(), args.toArray());
        BigDecimal dot = BigDecimal.ZERO;
        BigDecimal eng = BigDecimal.ZERO;
        BigDecimal liq = BigDecimal.ZERO;
        BigDecimal ord = BigDecimal.ZERO;
        BigDecimal pay = BigDecimal.ZERO;
        for (Map<String, Object> r : rows) {
            BigDecimal d = MoneyUtils.nz((BigDecimal) r.get("montant_revise")).signum() > 0 ? (BigDecimal) r.get("montant_revise")
                    : MoneyUtils.nz((BigDecimal) r.get("montant_initial"));
            r.put("dotation", d);
            r.put("taux_execution", MoneyUtils.taux((BigDecimal) r.get("montant_paye"), d));
            r.put("taux_liquidation", MoneyUtils.taux((BigDecimal) r.get("montant_liquide"), d));
            dot = dot.add(d);
            eng = eng.add(MoneyUtils.nz((BigDecimal) r.get("montant_engage")));
            liq = liq.add(MoneyUtils.nz((BigDecimal) r.get("montant_liquide")));
            ord = ord.add(MoneyUtils.nz((BigDecimal) r.get("montant_ordonnance")));
            pay = pay.add(MoneyUtils.nz((BigDecimal) r.get("montant_paye")));
        }
        Map<String, Object> out = new java.util.LinkedHashMap<>();
        out.put("lignes", rows);
        out.put("dotation", dot);
        out.put("engage", eng);
        out.put("liquide", liq);
        out.put("ordonnance", ord);
        out.put("paye", pay);
        out.put("disponible", dot.subtract(eng));
        out.put("tauxEngagement", MoneyUtils.taux(eng, dot));
        out.put("tauxExecution", MoneyUtils.taux(pay, dot));
        out.put("parProgramme", jdbc.queryForList("SELECT COALESCE(pg.libelle, 'Hors programme') AS programme, "
                + "SUM(CASE WHEN lb.montant_revise > 0 THEN lb.montant_revise ELSE lb.montant_initial END) AS dotation, SUM(lb.montant_engage) AS engage, "
                + "SUM(lb.montant_paye) AS paye FROM lignes_budgetaires lb JOIN budgets b ON b.id = lb.budget_id "
                + "LEFT JOIN programmes_budgetaires pg ON pg.id = lb.programme_budgetaire_id WHERE b.entite_id = ? AND lb.deleted_at IS NULL "
                + (exerciceBudgetaireId != null ? "AND b.exercice_budgetaire_id = " + exerciceBudgetaireId.longValue() + " " : "")
                + "GROUP BY COALESCE(pg.libelle, 'Hors programme')", entiteId));
        return out;
    }

    /**
     * Photographie de la situation dans executions_budgetaires (historique de l'exécution).
     */
    @Transactional
    public int photographier(Long entiteId, Long exerciceBudgetaireId) {
        scope.verifierEntite(entiteId);
        return jdbc.update("INSERT INTO executions_budgetaires (entite_id, exercice_budgetaire_id, ligne_budgetaire_id, date_situation, montant_initial, "
                + "montant_revise, montant_engage, montant_liquide, montant_ordonnance, montant_paye, credit_disponible, taux_execution, calcule_le, created_at) "
                + "SELECT b.entite_id, b.exercice_budgetaire_id, lb.id, CURDATE(), lb.montant_initial, lb.montant_revise, lb.montant_engage, lb.montant_liquide, "
                + "lb.montant_ordonnance, lb.montant_paye, (CASE WHEN lb.montant_revise > 0 THEN lb.montant_revise ELSE lb.montant_initial END) - lb.montant_engage, "
                + "CASE WHEN (CASE WHEN lb.montant_revise > 0 THEN lb.montant_revise ELSE lb.montant_initial END) > 0 THEN "
                + "ROUND(lb.montant_paye * 100 / (CASE WHEN lb.montant_revise > 0 THEN lb.montant_revise ELSE lb.montant_initial END), 4) ELSE 0 END, NOW(), NOW() "
                + "FROM lignes_budgetaires lb JOIN budgets b ON b.id = lb.budget_id WHERE b.entite_id = ? AND b.exercice_budgetaire_id = ? AND lb.deleted_at IS NULL",
                entiteId, exerciceBudgetaireId);
    }

    /**
     * Imputation du paiement effectif sur la ligne budgétaire (appelé par la trésorerie).
     */
    @Transactional
    public void imputerPaiement(Long ordonnancementId, BigDecimal montant) {
        if (ordonnancementId == null) {
            return;
        }
        Long liq = jdbc.queryForObject("SELECT liquidation_id FROM ordonnancements_budgetaires WHERE id = ?", Long.class, ordonnancementId);
        Long ligneId = jdbc.queryForObject("SELECT ligne_budgetaire_id FROM liquidations_budgetaires WHERE id = ?", Long.class, liq);
        LigneBudgetaire l = ligne(ligneId);
        l.setMontantPaye(MoneyUtils.nz(l.getMontantPaye()).add(montant));
        lignes.save(l);
    }

    // ================================================================ outils

    private BigDecimal dotation(LigneBudgetaire l) {
        return MoneyUtils.nz(l.getMontantRevise()).signum() > 0 ? l.getMontantRevise() : MoneyUtils.nz(l.getMontantInitial());
    }

    private Long compteCharge(LigneBudgetaire l, Long entite) {
        if (l.getCompteComptableId() != null) {
            return l.getCompteComptableId();
        }
        if (l.getClassificationEconomiqueId() != null) {
            List<Long> c = jdbc.queryForList("SELECT compte_comptable_id FROM classifications_economiques WHERE id = ? AND compte_comptable_id IS NOT NULL",
                    Long.class, l.getClassificationEconomiqueId());
            if (!c.isEmpty()) {
                return c.get(0);
            }
        }
        return parametres.compte(entite, "COMPTE_CHARGE_DEFAUT");
    }

    private Long deviseLigne(LigneBudgetaire l) {
        if (l.getDeviseId() != null) {
            return l.getDeviseId();
        }
        return jdbc.queryForList("SELECT devise_id FROM budgets WHERE id = ?", Long.class, l.getBudgetId()).stream().findFirst().orElse(1L);
    }

    private void verifierExerciceOuvert(Long exerciceBudgetaireId) {
        if (exerciceBudgetaireId == null) {
            return;
        }
        String st = jdbc.queryForObject("SELECT statut FROM exercices_budgetaires WHERE id = ?", String.class, exerciceBudgetaireId);
        if (!"OUVERT".equals(st)) {
            throw new BusinessException("EXERCICE_BUDGETAIRE", "L'exercice budgétaire n'est pas ouvert.");
        }
    }

    /** Refuse une opération datée dans un trimestre budgétaire clôturé (automatiquement ou manuellement). */
    private void verifierTrimestreOuvert(Long exerciceBudgetaireId, java.time.LocalDate date, String quoi) {
        if (exerciceBudgetaireId == null || date == null) {
            return;
        }
        List<String> l = jdbc.queryForList("SELECT libelle FROM periodes_budgetaires WHERE exercice_budgetaire_id = ? AND statut = 'CLOTUREE' "
                + "AND deleted_at IS NULL AND ? BETWEEN date_debut AND date_fin", String.class, exerciceBudgetaireId, date);
        if (!l.isEmpty()) {
            throw new BusinessException("TRIMESTRE_CLOTURE", "Le trimestre " + l.get(0) + " est clôturé : " + quoi
                    + " du " + date + " est impossible. Datez l'opération dans le trimestre en cours, ou demandez la réouverture du trimestre.");
        }
    }

    private BigDecimal totalLignes(Long budgetId) {
        return somme("SELECT COALESCE(SUM(montant_initial),0) FROM lignes_budgetaires WHERE budget_id = ? AND deleted_at IS NULL", budgetId);
    }

    private List<LigneBudgetaire> lignesDuBudget(Long budgetId) {
        List<LigneBudgetaire> out = new java.util.ArrayList<>();
        for (Long id : jdbc.queryForList("SELECT id FROM lignes_budgetaires WHERE budget_id = ? AND deleted_at IS NULL", Long.class, budgetId)) {
            out.add(ligne(id));
        }
        return out;
    }

    private BigDecimal somme(String sql, Object... args) {
        BigDecimal v = jdbc.queryForObject(sql, BigDecimal.class, args);
        return v == null ? BigDecimal.ZERO : v;
    }

    private Budget budget(Long id) {
        Budget b = budgets.findById(id).orElseThrow(() -> new ResourceNotFoundException("budgets", id));
        scope.verifierEntite(b.getEntiteId());
        return b;
    }

    private LigneBudgetaire ligne(Long id) {
        return lignes.findById(id).orElseThrow(() -> new ResourceNotFoundException("lignes_budgetaires", id));
    }

    private static void statut(String actuel, String... autorises) {
        for (String a : autorises) {
            if (a.equals(actuel)) {
                return;
            }
        }
        throw new BusinessException("STATUT_INVALIDE", "Opération impossible au statut « " + actuel + " ».");
    }

    private void historique(Long entite, Long budgetId, Long ligneId, String type, String ancien, String nouveau, String motif) {
        jdbc.update("INSERT INTO historique_budgetaire (entite_id, budget_id, ligne_budgetaire_id, type_operation, ancienne_valeur, nouvelle_valeur, motif, "
                        + "utilisateur_id, date_operation, created_at) VALUES (?,?,?,?,?,?,?,?,?,?)", entite, budgetId, ligneId, type, ancien, nouveau, motif,
                SecurityUtils.utilisateurIdCourant(), Timestamp.valueOf(LocalDateTime.now()), Timestamp.valueOf(LocalDateTime.now()));
        audit.action("budget", ligneId == null ? "budgets" : "lignes_budgetaires", ligneId == null ? budgetId : ligneId, entite, "VALIDATION",
                type + (motif == null ? "" : " — " + motif));
    }

    /** Petit utilitaire local de troncature. */
    static final class ComptabilisationServiceTronque {
        static String tronquer(String s, int n) {
            return s == null ? null : (s.length() > n ? s.substring(0, n) : s);
        }
    }
}
