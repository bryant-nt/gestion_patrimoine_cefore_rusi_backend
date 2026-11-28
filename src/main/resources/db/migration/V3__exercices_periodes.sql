-- =====================================================================
-- ERP CEFORE-RUSI — exercices periodes
-- Base MySQL 8.x (InnoDB, utf8mb4) — migration Flyway
-- =====================================================================

-- Exercices budgétaires
CREATE TABLE IF NOT EXISTS `exercices_budgetaires` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NOT NULL,
  `code` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(150) NOT NULL,
  `date_debut` DATE NOT NULL,
  `date_fin` DATE NOT NULL,
  `statut` VARCHAR(30) NOT NULL DEFAULT 'OUVERT',
  `actif` BOOLEAN NOT NULL DEFAULT FALSE,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_exercices_budgetaires_entite_id_code` (`entite_id`, `code`),
  KEY `ix_exercices_budgetaires_date_debut` (`date_debut`),
  KEY `ix_exercices_budgetaires_date_fin` (`date_fin`),
  KEY `ix_exercices_budgetaires_statut` (`statut`),
  KEY `ix_exercices_budgetaires_deleted_at` (`deleted_at`),
  CONSTRAINT `chk_exercices_budgetaires_dates` CHECK (`date_debut` <= `date_fin`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Exercices comptables
CREATE TABLE IF NOT EXISTS `exercices_comptables` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NOT NULL,
  `exercice_budgetaire_id` BIGINT UNSIGNED NULL,
  `code` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(150) NULL,
  `date_debut` DATE NOT NULL,
  `date_fin` DATE NOT NULL,
  `statut` VARCHAR(30) NOT NULL DEFAULT 'OUVERT',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `plan_comptable_id` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_exercices_comptables_entite_id_code` (`entite_id`, `code`),
  KEY `ix_exercices_comptables_date_debut` (`date_debut`),
  KEY `ix_exercices_comptables_date_fin` (`date_fin`),
  KEY `ix_exercices_comptables_statut` (`statut`),
  KEY `ix_exercices_comptables_deleted_at` (`deleted_at`),
  CONSTRAINT `chk_exercices_comptables_dates` CHECK (`date_debut` <= `date_fin`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Périodes budgétaires
CREATE TABLE IF NOT EXISTS `periodes_budgetaires` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `exercice_budgetaire_id` BIGINT UNSIGNED NULL,
  `numero` INT UNSIGNED NOT NULL,
  `libelle` VARCHAR(100) NOT NULL,
  `date_debut` DATE NOT NULL,
  `date_fin` DATE NOT NULL,
  `statut` VARCHAR(30) NOT NULL DEFAULT 'OUVERTE',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_periodes_budgetaires_exercice_budgetaire_id_numero` (`exercice_budgetaire_id`, `numero`),
  KEY `ix_periodes_budgetaires_date_debut` (`date_debut`),
  KEY `ix_periodes_budgetaires_date_fin` (`date_fin`),
  KEY `ix_periodes_budgetaires_statut` (`statut`),
  KEY `ix_periodes_budgetaires_deleted_at` (`deleted_at`),
  CONSTRAINT `chk_periodes_budgetaires_dates` CHECK (`date_debut` <= `date_fin`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Périodes comptables
CREATE TABLE IF NOT EXISTS `periodes_comptables` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `exercice_comptable_id` BIGINT UNSIGNED NULL,
  `numero` INT UNSIGNED NOT NULL,
  `libelle` VARCHAR(100) NOT NULL,
  `date_debut` DATE NOT NULL,
  `date_fin` DATE NOT NULL,
  `statut` VARCHAR(30) NOT NULL DEFAULT 'OUVERTE',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_periodes_comptables_exercice_comptable_id_numero` (`exercice_comptable_id`, `numero`),
  KEY `ix_periodes_comptables_date_debut` (`date_debut`),
  KEY `ix_periodes_comptables_date_fin` (`date_fin`),
  KEY `ix_periodes_comptables_statut` (`statut`),
  KEY `ix_periodes_comptables_deleted_at` (`deleted_at`),
  CONSTRAINT `chk_periodes_comptables_dates` CHECK (`date_debut` <= `date_fin`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Clôtures budgétaires
CREATE TABLE IF NOT EXISTS `clotures_budgetaires` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `exercice_budgetaire_id` BIGINT UNSIGNED NULL,
  `entite_id` BIGINT UNSIGNED NULL,
  `date_cloture` DATETIME NULL,
  `cloture_par` BIGINT UNSIGNED NULL,
  `motif` TEXT NULL,
  `statut` VARCHAR(30) NOT NULL DEFAULT 'ACTIF',
  `approuve_par` BIGINT UNSIGNED NULL,
  `date_approbation` DATETIME NULL,
  `observations` TEXT NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_clotures_budgetaires_date_cloture` (`date_cloture`),
  KEY `ix_clotures_budgetaires_statut` (`statut`),
  KEY `ix_clotures_budgetaires_date_approbation` (`date_approbation`),
  KEY `ix_clotures_budgetaires_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Clôtures comptables
CREATE TABLE IF NOT EXISTS `clotures_comptables` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NULL,
  `exercice_comptable_id` BIGINT UNSIGNED NULL,
  `periode_comptable_id` BIGINT UNSIGNED NULL,
  `type_cloture` VARCHAR(30) NOT NULL,
  `date_cloture` DATETIME NULL,
  `cloture_par` BIGINT UNSIGNED NULL,
  `approuve_par` BIGINT UNSIGNED NULL,
  `date_approbation` DATETIME NULL,
  `statut` VARCHAR(30) NOT NULL DEFAULT 'ACTIF',
  `motif` TEXT NULL,
  `observations` TEXT NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_clotures_comptables_date_cloture` (`date_cloture`),
  KEY `ix_clotures_comptables_date_approbation` (`date_approbation`),
  KEY `ix_clotures_comptables_statut` (`statut`),
  KEY `ix_clotures_comptables_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Historique clôtures
CREATE TABLE IF NOT EXISTS `historique_clotures` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `cloture_budgetaire_id` BIGINT UNSIGNED NULL,
  `cloture_comptable_id` BIGINT UNSIGNED NULL,
  `utilisateur_id` BIGINT UNSIGNED NULL,
  `action` VARCHAR(50) NOT NULL,
  `ancien_statut` VARCHAR(30) NULL,
  `nouveau_statut` VARCHAR(30) NULL,
  `motif` TEXT NULL,
  `date_action` DATETIME NOT NULL,
  `adresse_ip` VARCHAR(45) NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_historique_clotures_date_action` (`date_action`),
  KEY `ix_historique_clotures_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Soldes ouverture
CREATE TABLE IF NOT EXISTS `soldes_ouverture` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NOT NULL,
  `exercice_comptable_id` BIGINT UNSIGNED NULL,
  `compte_comptable_id` BIGINT UNSIGNED NULL,
  `devise_id` BIGINT UNSIGNED NULL,
  `tiers_id` BIGINT UNSIGNED NULL,
  `debit` DECIMAL(19,4) NOT NULL DEFAULT 0,
  `credit` DECIMAL(19,4) NOT NULL DEFAULT 0,
  `montant_devise_origine` DECIMAL(19,4) NULL,
  `reference_origine` VARCHAR(100) NULL,
  `piece_comptable_id` BIGINT UNSIGNED NULL,
  `date_generation` DATETIME NULL,
  `genere_par` BIGINT UNSIGNED NULL,
  `statut` VARCHAR(30) NOT NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_soldes_ouverture_date_generation` (`date_generation`),
  KEY `ix_soldes_ouverture_statut` (`statut`),
  KEY `ix_soldes_ouverture_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Reports à nouveau
CREATE TABLE IF NOT EXISTS `reports_a_nouveau` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NULL,
  `exercice_origine_id` BIGINT UNSIGNED NULL,
  `exercice_destination_id` BIGINT UNSIGNED NULL,
  `compte_comptable_id` BIGINT UNSIGNED NULL,
  `tiers_id` BIGINT UNSIGNED NULL,
  `debit` DECIMAL(19,4) NOT NULL DEFAULT 0,
  `credit` DECIMAL(19,4) NOT NULL DEFAULT 0,
  `devise_id` BIGINT UNSIGNED NULL,
  `date_report` DATETIME NOT NULL,
  `piece_comptable_id` BIGINT UNSIGNED NULL,
  `genere_par` BIGINT UNSIGNED NULL,
  `statut` VARCHAR(30) NOT NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_reports_a_nouveau_date_report` (`date_report`),
  KEY `ix_reports_a_nouveau_statut` (`statut`),
  KEY `ix_reports_a_nouveau_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Préférences utilisateurs
CREATE TABLE IF NOT EXISTS `preferences_utilisateurs` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `utilisateur_id` BIGINT UNSIGNED NOT NULL,
  `exercice_budgetaire_id` BIGINT UNSIGNED NULL,
  `exercice_comptable_id` BIGINT UNSIGNED NULL,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `entite_id` BIGINT UNSIGNED NULL,
  `theme` VARCHAR(20) NULL DEFAULT 'clair',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_preferences_utilisateurs_utilisateur_id_entite_id` (`utilisateur_id`, `entite_id`),
  KEY `ix_preferences_utilisateurs_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
