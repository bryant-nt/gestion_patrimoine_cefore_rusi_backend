-- =====================================================================
-- ERP CEFORE-RUSI — comptabilite
-- Base MySQL 8.x (InnoDB, utf8mb4) — migration Flyway
-- =====================================================================

-- Plans comptables
CREATE TABLE IF NOT EXISTS `plans_comptables` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `code` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(150) NOT NULL,
  `description` TEXT NULL,
  `pays` VARCHAR(100) NULL,
  `date_debut` DATE NOT NULL,
  `date_fin` DATE NULL,
  `est_actif` BOOLEAN NOT NULL DEFAULT TRUE,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `numero_version` VARCHAR(30) NULL,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_plans_comptables_date_debut` (`date_debut`),
  KEY `ix_plans_comptables_date_fin` (`date_fin`),
  KEY `ix_plans_comptables_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Comptes comptables
CREATE TABLE IF NOT EXISTS `comptes_comptables` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `plan_comptable_id` BIGINT UNSIGNED NULL,
  `compte_parent_id` BIGINT UNSIGNED NULL,
  `numero_compte` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(200) NOT NULL,
  `classe` VARCHAR(10) NOT NULL,
  `type_compte` VARCHAR(30) NOT NULL,
  `nature_solde` VARCHAR(20) NULL,
  `accepte_ecriture` BOOLEAN NOT NULL DEFAULT TRUE,
  `exige_tiers` BOOLEAN NOT NULL DEFAULT FALSE,
  `exige_analytique` BOOLEAN NOT NULL DEFAULT FALSE,
  `est_collectif` BOOLEAN NOT NULL DEFAULT FALSE,
  `est_actif` BOOLEAN NOT NULL DEFAULT TRUE,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_comptes_comptables_plan_comptable_id_numero_compte` (`plan_comptable_id`, `numero_compte`),
  KEY `ix_comptes_comptables_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Journaux comptables
CREATE TABLE IF NOT EXISTS `journaux_comptables` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NULL,
  `code` VARCHAR(20) NOT NULL,
  `libelle` VARCHAR(150) NOT NULL,
  `type_journal` VARCHAR(30) NOT NULL,
  `compte_contrepartie_id` BIGINT UNSIGNED NULL,
  `numerotation_id` BIGINT UNSIGNED NULL,
  `est_automatique` BOOLEAN NOT NULL DEFAULT FALSE,
  `est_actif` BOOLEAN NOT NULL DEFAULT TRUE,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_journaux_comptables_entite_id_code` (`entite_id`, `code`),
  KEY `ix_journaux_comptables_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Pièces comptables
CREATE TABLE IF NOT EXISTS `pieces_comptables` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NOT NULL,
  `exercice_comptable_id` BIGINT UNSIGNED NOT NULL,
  `periode_comptable_id` BIGINT UNSIGNED NOT NULL,
  `journal_id` BIGINT UNSIGNED NOT NULL,
  `numero_piece` VARCHAR(50) NULL,
  `date_piece` DATE NOT NULL,
  `date_comptabilisation` DATETIME NULL,
  `libelle` VARCHAR(255) NOT NULL,
  `reference_externe` VARCHAR(100) NULL,
  `type_piece` VARCHAR(50) NOT NULL DEFAULT 'OD',
  `source_module` VARCHAR(50) NULL,
  `source_id` VARCHAR(100) NULL,
  `devise_id` BIGINT UNSIGNED NULL,
  `total_debit` DECIMAL(19,4) NOT NULL DEFAULT 0,
  `total_credit` DECIMAL(19,4) NOT NULL DEFAULT 0,
  `statut` VARCHAR(30) NOT NULL DEFAULT 'BROUILLON',
  `cree_par` BIGINT UNSIGNED NULL,
  `controle_par` BIGINT UNSIGNED NULL,
  `approuve_par` BIGINT UNSIGNED NULL,
  `comptabilise_par` BIGINT UNSIGNED NULL,
  `date_validation` DATETIME NULL,
  `piece_extournee_id` BIGINT UNSIGNED NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `date_echeance` DATE NULL,
  `motif_rejet` TEXT NULL,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_pieces_comptables_1dc4ecf6` (`entite_id`, `journal_id`, `exercice_comptable_id`, `numero_piece`),
  KEY `ix_pieces_comptables_date_piece` (`date_piece`),
  KEY `ix_pieces_comptables_date_comptabilisation` (`date_comptabilisation`),
  KEY `ix_pieces_comptables_statut` (`statut`),
  KEY `ix_pieces_comptables_date_validation` (`date_validation`),
  KEY `ix_pieces_comptables_date_echeance` (`date_echeance`),
  KEY `ix_pieces_comptables_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Pièces comptables lignes
CREATE TABLE IF NOT EXISTS `pieces_comptables_lignes` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `piece_comptable_id` BIGINT UNSIGNED NULL,
  `compte_comptable_id` BIGINT UNSIGNED NULL,
  `tiers_id` BIGINT UNSIGNED NULL,
  `devise_id` BIGINT UNSIGNED NULL,
  `axe_analytique_id` BIGINT UNSIGNED NULL,
  `projet_id` BIGINT UNSIGNED NULL,
  `centre_cout_id` BIGINT UNSIGNED NULL,
  `libelle` VARCHAR(255) NOT NULL,
  `debit` DECIMAL(19,4) NOT NULL DEFAULT 0,
  `credit` DECIMAL(19,4) NOT NULL DEFAULT 0,
  `montant_devise_origine` DECIMAL(19,4) NULL,
  `taux_change` DECIMAL(20,10) NULL,
  `reference` VARCHAR(100) NULL,
  `ordre_ligne` INT UNSIGNED NOT NULL DEFAULT 1,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `code_lettrage` VARCHAR(10) NULL,
  `date_echeance` DATE NULL,
  `quantite` DECIMAL(19,4) NULL,
  `entite_id` BIGINT UNSIGNED NOT NULL,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_pieces_comptables_lignes_date_echeance` (`date_echeance`),
  KEY `ix_pieces_comptables_lignes_deleted_at` (`deleted_at`),
  CONSTRAINT `chk_pcl_debit_credit` CHECK (`debit` >= 0 AND `credit` >= 0 AND (`debit` = 0 OR `credit` = 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Modèles écritures
CREATE TABLE IF NOT EXISTS `modeles_ecritures` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NULL,
  `journal_id` BIGINT UNSIGNED NULL,
  `code` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(150) NOT NULL,
  `description` TEXT NULL,
  `type_operation` VARCHAR(50) NULL,
  `est_actif` BOOLEAN NOT NULL DEFAULT TRUE,
  `cree_par` BIGINT UNSIGNED NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_modeles_ecritures_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Modèles écritures lignes
CREATE TABLE IF NOT EXISTS `modeles_ecritures_lignes` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `modele_ecriture_id` BIGINT UNSIGNED NULL,
  `compte_comptable_id` BIGINT UNSIGNED NULL,
  `sens` VARCHAR(10) NOT NULL,
  `formule_montant` VARCHAR(255) NULL,
  `libelle` VARCHAR(255) NULL,
  `ordre_ligne` INT UNSIGNED NOT NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_modeles_ecritures_lignes_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Écritures récurrentes
CREATE TABLE IF NOT EXISTS `ecritures_recurrentes` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NULL,
  `modele_ecriture_id` BIGINT UNSIGNED NULL,
  `code` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(150) NOT NULL,
  `periodicite` VARCHAR(30) NOT NULL,
  `date_debut` DATE NOT NULL,
  `date_fin` DATE NULL,
  `prochaine_execution` DATE NULL,
  `derniere_execution` DATETIME NULL,
  `statut` VARCHAR(30) NOT NULL DEFAULT 'ACTIF',
  `cree_par` BIGINT UNSIGNED NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_ecritures_recurrentes_date_debut` (`date_debut`),
  KEY `ix_ecritures_recurrentes_date_fin` (`date_fin`),
  KEY `ix_ecritures_recurrentes_statut` (`statut`),
  KEY `ix_ecritures_recurrentes_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Lettrages
CREATE TABLE IF NOT EXISTS `lettrages` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NULL,
  `compte_comptable_id` BIGINT UNSIGNED NULL,
  `code_lettrage` VARCHAR(50) NOT NULL,
  `date_lettrage` DATE NOT NULL,
  `type_lettrage` VARCHAR(30) NOT NULL,
  `statut` VARCHAR(30) NOT NULL DEFAULT 'ACTIF',
  `utilisateur_id` BIGINT UNSIGNED NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_lettrages_date_lettrage` (`date_lettrage`),
  KEY `ix_lettrages_statut` (`statut`),
  KEY `ix_lettrages_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Lettrages lignes
CREATE TABLE IF NOT EXISTS `lettrages_lignes` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `lettrage_id` BIGINT UNSIGNED NULL,
  `piece_comptable_ligne_id` BIGINT UNSIGNED NULL,
  `montant_lettrage` DECIMAL(19,4) NOT NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_lettrages_lignes_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Opérations extourne
CREATE TABLE IF NOT EXISTS `operations_extourne` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `piece_origine_id` BIGINT UNSIGNED NULL,
  `piece_extourne_id` BIGINT UNSIGNED NULL,
  `date_extourne` DATE NOT NULL,
  `motif` TEXT NOT NULL,
  `utilisateur_id` BIGINT UNSIGNED NULL,
  `statut` VARCHAR(30) NOT NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_operations_extourne_date_extourne` (`date_extourne`),
  KEY `ix_operations_extourne_statut` (`statut`),
  KEY `ix_operations_extourne_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Règles comptabilisation
CREATE TABLE IF NOT EXISTS `regles_comptabilisation` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NOT NULL,
  `code` VARCHAR(50) NOT NULL,
  `libelle` VARCHAR(200) NOT NULL,
  `source_module` VARCHAR(50) NOT NULL,
  `type_operation` VARCHAR(60) NOT NULL,
  `journal_id` BIGINT UNSIGNED NULL,
  `description` TEXT NULL,
  `comptabilisation_automatique` BOOLEAN NOT NULL DEFAULT FALSE,
  `statut` VARCHAR(20) NOT NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_regles_comptabilisation_entite_id_code` (`entite_id`, `code`),
  KEY `ix_regles_comptabilisation_statut` (`statut`),
  KEY `ix_regles_comptabilisation_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Règles comptabilisation lignes
CREATE TABLE IF NOT EXISTS `regles_comptabilisation_lignes` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `regle_comptabilisation_id` BIGINT UNSIGNED NOT NULL,
  `compte_comptable_id` BIGINT UNSIGNED NULL,
  `sens` ENUM('DEBIT','CREDIT') NOT NULL,
  `source_montant` VARCHAR(60) NOT NULL DEFAULT 'MONTANT',
  `libelle` VARCHAR(255) NULL,
  `utilise_compte_tiers` BOOLEAN NOT NULL DEFAULT FALSE,
  `ordre_ligne` INT UNSIGNED NOT NULL DEFAULT 1,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_regles_comptabilisation_lignes_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Générations comptables
CREATE TABLE IF NOT EXISTS `generations_comptables` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NOT NULL,
  `regle_comptabilisation_id` BIGINT UNSIGNED NULL,
  `source_module` VARCHAR(50) NOT NULL,
  `source_table` VARCHAR(80) NOT NULL,
  `source_id` BIGINT UNSIGNED NOT NULL,
  `piece_comptable_id` BIGINT UNSIGNED NULL,
  `date_generation` DATETIME NOT NULL,
  `statut` VARCHAR(30) NOT NULL DEFAULT 'GENEREE',
  `message` TEXT NULL,
  `genere_par` BIGINT UNSIGNED NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_generations_comptables_fee6431d` (`source_table`, `source_id`, `piece_comptable_id`),
  KEY `ix_generations_comptables_date_generation` (`date_generation`),
  KEY `ix_generations_comptables_statut` (`statut`),
  KEY `ix_generations_comptables_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Correspondances comptes rubriques
CREATE TABLE IF NOT EXISTS `correspondances_comptes_rubriques` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NULL,
  `type_rubrique` VARCHAR(50) NOT NULL,
  `code_rubrique` VARCHAR(60) NOT NULL,
  `libelle_rubrique` VARCHAR(200) NULL,
  `compte_comptable_id` BIGINT UNSIGNED NOT NULL,
  `sens` ENUM('DEBIT','CREDIT','SOLDE') NULL,
  `date_debut` DATE NULL,
  `date_fin` DATE NULL,
  `statut` VARCHAR(20) NOT NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_correspondances_comptes_rubriques_date_debut` (`date_debut`),
  KEY `ix_correspondances_comptes_rubriques_date_fin` (`date_fin`),
  KEY `ix_correspondances_comptes_rubriques_statut` (`statut`),
  KEY `ix_correspondances_comptes_rubriques_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Auxiliaires comptables
CREATE TABLE IF NOT EXISTS `auxiliaires_comptables` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NULL,
  `compte_collectif_id` BIGINT UNSIGNED NOT NULL,
  `tiers_id` BIGINT UNSIGNED NOT NULL,
  `code_auxiliaire` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(200) NOT NULL,
  `date_echeance_jours` INT UNSIGNED NOT NULL DEFAULT 0,
  `statut` VARCHAR(20) NOT NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_auxiliaires_comptables_compte_collectif_id_tiers_id` (`compte_collectif_id`, `tiers_id`),
  KEY `ix_auxiliaires_comptables_statut` (`statut`),
  KEY `ix_auxiliaires_comptables_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
