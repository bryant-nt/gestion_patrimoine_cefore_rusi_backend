-- =====================================================================
-- ERP CEFORE-RUSI — vues et triggers
-- Base MySQL 8.x (InnoDB, utf8mb4) — migration Flyway
-- =====================================================================


-- Grand livre : vue sur les lignes des pièces comptabilisées (aucune seconde table d'écritures)
CREATE OR REPLACE VIEW `v_grand_livre` AS
SELECT l.id                     AS ligne_id,
       p.entite_id              AS entite_id,
       p.exercice_comptable_id  AS exercice_comptable_id,
       p.periode_comptable_id   AS periode_comptable_id,
       p.journal_id             AS journal_comptable_id,
       j.code                   AS journal_code,
       p.id                     AS piece_comptable_id,
       p.numero_piece           AS numero_piece,
       p.date_piece             AS date_comptable,
       p.reference_externe      AS reference_piece,
       l.compte_comptable_id    AS compte_comptable_id,
       c.numero_compte          AS numero_compte,
       c.libelle                AS compte_libelle,
       c.classe                 AS classe,
       l.tiers_id               AS tiers_id,
       t.code                   AS tiers_code,
       t.nom                    AS tiers_nom,
       l.projet_id              AS projet_id,
       l.axe_analytique_id      AS axe_analytique_id,
       l.centre_cout_id         AS centre_cout_id,
       l.libelle                AS libelle,
       l.debit                  AS debit,
       l.credit                 AS credit,
       l.devise_id              AS devise_id,
       l.montant_devise_origine AS montant_devise,
       l.taux_change            AS taux_change,
       l.code_lettrage          AS code_lettrage,
       l.date_echeance          AS date_echeance
FROM pieces_comptables_lignes l
JOIN pieces_comptables p ON p.id = l.piece_comptable_id
JOIN comptes_comptables c ON c.id = l.compte_comptable_id
JOIN journaux_comptables j ON j.id = p.journal_id
LEFT JOIN tiers t ON t.id = l.tiers_id
WHERE p.statut IN ('COMPTABILISEE', 'EXTOURNEE') AND p.deleted_at IS NULL;

-- Exécution budgétaire synthétique par ligne
CREATE OR REPLACE VIEW `v_execution_budgetaire` AS
SELECT lb.id AS ligne_budgetaire_id, b.entite_id, b.exercice_budgetaire_id, b.id AS budget_id, lb.code, lb.libelle,
       lb.montant_initial, lb.montant_revise, lb.montant_engage, lb.montant_liquide, lb.montant_ordonnance, lb.montant_paye,
       (CASE WHEN lb.montant_revise > 0 THEN lb.montant_revise ELSE lb.montant_initial END) - lb.montant_engage AS credit_disponible,
       CASE WHEN (CASE WHEN lb.montant_revise > 0 THEN lb.montant_revise ELSE lb.montant_initial END) > 0
            THEN ROUND(lb.montant_engage * 100 / (CASE WHEN lb.montant_revise > 0 THEN lb.montant_revise ELSE lb.montant_initial END), 2)
            ELSE 0 END AS taux_engagement
FROM lignes_budgetaires lb JOIN budgets b ON b.id = lb.budget_id
WHERE lb.deleted_at IS NULL AND b.deleted_at IS NULL;

DELIMITER $$

-- Immutabilité des lignes comptabilisées (seul le lettrage / l'échéance peut évoluer)
CREATE TRIGGER `trg_pcl_bi` BEFORE INSERT ON `pieces_comptables_lignes` FOR EACH ROW
BEGIN
  DECLARE v_statut VARCHAR(30);
  SELECT statut INTO v_statut FROM pieces_comptables WHERE id = NEW.piece_comptable_id;
  IF v_statut IN ('COMPTABILISEE','EXTOURNEE','ARCHIVEE') THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Ligne interdite : la piece est deja comptabilisee';
  END IF;
END$$

CREATE TRIGGER `trg_pcl_bu` BEFORE UPDATE ON `pieces_comptables_lignes` FOR EACH ROW
BEGIN
  DECLARE v_statut VARCHAR(30);
  SELECT statut INTO v_statut FROM pieces_comptables WHERE id = OLD.piece_comptable_id;
  IF v_statut IN ('COMPTABILISEE','EXTOURNEE','ARCHIVEE') AND (
       NEW.debit <> OLD.debit OR NEW.credit <> OLD.credit OR NEW.compte_comptable_id <> OLD.compte_comptable_id
       OR NOT (NEW.tiers_id <=> OLD.tiers_id) OR NEW.libelle <> OLD.libelle OR NEW.piece_comptable_id <> OLD.piece_comptable_id
       OR NOT (NEW.deleted_at <=> OLD.deleted_at)) THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Ligne comptabilisee immuable : corriger par extourne';
  END IF;
END$$

CREATE TRIGGER `trg_pcl_bd` BEFORE DELETE ON `pieces_comptables_lignes` FOR EACH ROW
BEGIN
  DECLARE v_statut VARCHAR(30);
  SELECT statut INTO v_statut FROM pieces_comptables WHERE id = OLD.piece_comptable_id;
  IF v_statut IN ('COMPTABILISEE','EXTOURNEE','ARCHIVEE') THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Suppression interdite : piece comptabilisee';
  END IF;
END$$

CREATE TRIGGER `trg_pc_bu` BEFORE UPDATE ON `pieces_comptables` FOR EACH ROW
BEGIN
  IF OLD.statut IN ('COMPTABILISEE','EXTOURNEE') AND (
       NEW.date_piece <> OLD.date_piece OR NEW.journal_id <> OLD.journal_id
       OR NEW.exercice_comptable_id <> OLD.exercice_comptable_id OR NOT (NEW.numero_piece <=> OLD.numero_piece)
       OR NEW.total_debit <> OLD.total_debit OR NEW.total_credit <> OLD.total_credit
       OR NOT (NEW.deleted_at <=> OLD.deleted_at)
       OR NEW.statut NOT IN ('COMPTABILISEE','EXTOURNEE','ARCHIVEE')) THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Piece comptabilisee immuable : corriger par extourne';
  END IF;
END$$

CREATE TRIGGER `trg_pc_bd` BEFORE DELETE ON `pieces_comptables` FOR EACH ROW
BEGIN
  IF OLD.statut IN ('COMPTABILISEE','EXTOURNEE','ARCHIVEE') THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Suppression interdite : piece comptabilisee';
  END IF;
END$$

-- Interdiction des chevauchements (exercices_comptables)
CREATE TRIGGER `trg_exercices_comptables_bi` BEFORE INSERT ON `exercices_comptables` FOR EACH ROW
BEGIN
  IF NEW.deleted_at IS NULL AND EXISTS (SELECT 1 FROM `exercices_comptables` x WHERE x.entite_id = NEW.entite_id AND x.id <> NEW.id
       AND x.deleted_at IS NULL AND x.date_debut <= NEW.date_fin AND x.date_fin >= NEW.date_debut) THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Chevauchement de dates interdit (exercices_comptables)';
  END IF;
END$$

-- Interdiction des chevauchements (exercices_comptables)
CREATE TRIGGER `trg_exercices_comptables_bu` BEFORE UPDATE ON `exercices_comptables` FOR EACH ROW
BEGIN
  IF NEW.deleted_at IS NULL AND EXISTS (SELECT 1 FROM `exercices_comptables` x WHERE x.entite_id = NEW.entite_id AND x.id <> NEW.id
       AND x.deleted_at IS NULL AND x.date_debut <= NEW.date_fin AND x.date_fin >= NEW.date_debut) THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Chevauchement de dates interdit (exercices_comptables)';
  END IF;
END$$

-- Interdiction des chevauchements (exercices_budgetaires)
CREATE TRIGGER `trg_exercices_budgetaires_bi` BEFORE INSERT ON `exercices_budgetaires` FOR EACH ROW
BEGIN
  IF NEW.deleted_at IS NULL AND EXISTS (SELECT 1 FROM `exercices_budgetaires` x WHERE x.entite_id = NEW.entite_id AND x.id <> NEW.id
       AND x.deleted_at IS NULL AND x.date_debut <= NEW.date_fin AND x.date_fin >= NEW.date_debut) THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Chevauchement de dates interdit (exercices_budgetaires)';
  END IF;
END$$

-- Interdiction des chevauchements (exercices_budgetaires)
CREATE TRIGGER `trg_exercices_budgetaires_bu` BEFORE UPDATE ON `exercices_budgetaires` FOR EACH ROW
BEGIN
  IF NEW.deleted_at IS NULL AND EXISTS (SELECT 1 FROM `exercices_budgetaires` x WHERE x.entite_id = NEW.entite_id AND x.id <> NEW.id
       AND x.deleted_at IS NULL AND x.date_debut <= NEW.date_fin AND x.date_fin >= NEW.date_debut) THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Chevauchement de dates interdit (exercices_budgetaires)';
  END IF;
END$$

-- Interdiction des chevauchements (periodes_comptables)
CREATE TRIGGER `trg_periodes_comptables_bi` BEFORE INSERT ON `periodes_comptables` FOR EACH ROW
BEGIN
  IF NEW.deleted_at IS NULL AND EXISTS (SELECT 1 FROM `periodes_comptables` x WHERE x.exercice_comptable_id = NEW.exercice_comptable_id AND x.id <> NEW.id
       AND x.deleted_at IS NULL AND x.date_debut <= NEW.date_fin AND x.date_fin >= NEW.date_debut) THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Chevauchement de dates interdit (periodes_comptables)';
  END IF;
END$$

-- Interdiction des chevauchements (periodes_comptables)
CREATE TRIGGER `trg_periodes_comptables_bu` BEFORE UPDATE ON `periodes_comptables` FOR EACH ROW
BEGIN
  IF NEW.deleted_at IS NULL AND EXISTS (SELECT 1 FROM `periodes_comptables` x WHERE x.exercice_comptable_id = NEW.exercice_comptable_id AND x.id <> NEW.id
       AND x.deleted_at IS NULL AND x.date_debut <= NEW.date_fin AND x.date_fin >= NEW.date_debut) THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Chevauchement de dates interdit (periodes_comptables)';
  END IF;
END$$

-- Interdiction des chevauchements (periodes_budgetaires)
CREATE TRIGGER `trg_periodes_budgetaires_bi` BEFORE INSERT ON `periodes_budgetaires` FOR EACH ROW
BEGIN
  IF NEW.deleted_at IS NULL AND EXISTS (SELECT 1 FROM `periodes_budgetaires` x WHERE x.exercice_budgetaire_id = NEW.exercice_budgetaire_id AND x.id <> NEW.id
       AND x.deleted_at IS NULL AND x.date_debut <= NEW.date_fin AND x.date_fin >= NEW.date_debut) THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Chevauchement de dates interdit (periodes_budgetaires)';
  END IF;
END$$

-- Interdiction des chevauchements (periodes_budgetaires)
CREATE TRIGGER `trg_periodes_budgetaires_bu` BEFORE UPDATE ON `periodes_budgetaires` FOR EACH ROW
BEGIN
  IF NEW.deleted_at IS NULL AND EXISTS (SELECT 1 FROM `periodes_budgetaires` x WHERE x.exercice_budgetaire_id = NEW.exercice_budgetaire_id AND x.id <> NEW.id
       AND x.deleted_at IS NULL AND x.date_debut <= NEW.date_fin AND x.date_fin >= NEW.date_debut) THEN
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Chevauchement de dates interdit (periodes_budgetaires)';
  END IF;
END$$

DELIMITER ;
