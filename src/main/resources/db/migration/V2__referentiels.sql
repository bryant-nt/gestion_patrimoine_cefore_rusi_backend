-- =====================================================================
-- ERP CEFORE-RUSI — referentiels
-- Base MySQL 8.x (InnoDB, utf8mb4) — migration Flyway
-- =====================================================================

-- Devises
CREATE TABLE IF NOT EXISTS `devises` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `code` CHAR(3) NOT NULL,
  `libelle` VARCHAR(100) NOT NULL,
  `symbole` VARCHAR(10) NULL,
  `nombre_decimales` TINYINT UNSIGNED NOT NULL DEFAULT 2,
  `mode_arrondi` VARCHAR(20) NOT NULL DEFAULT 'HALF_UP',
  `est_devise_base` BOOLEAN NOT NULL DEFAULT FALSE,
  `statut` VARCHAR(20) NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_devises_code` (`code`),
  KEY `ix_devises_statut` (`statut`),
  KEY `ix_devises_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Taux change
CREATE TABLE IF NOT EXISTS `taux_change` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `devise_source_id` BIGINT UNSIGNED NULL,
  `devise_cible_id` BIGINT UNSIGNED NULL,
  `taux` DECIMAL(20,10) NOT NULL,
  `date_application` DATE NOT NULL,
  `source_taux` VARCHAR(100) NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_taux_change_date_application` (`date_application`),
  KEY `ix_taux_change_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tiers
CREATE TABLE IF NOT EXISTS `tiers` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `code` VARCHAR(30) NOT NULL,
  `type_tiers` VARCHAR(30) NOT NULL,
  `nature` VARCHAR(20) NOT NULL,
  `nom` VARCHAR(150) NOT NULL,
  `prenom` VARCHAR(150) NULL,
  `denomination` VARCHAR(200) NULL,
  `numero_identification` VARCHAR(100) NULL,
  `adresse` TEXT NULL,
  `pays` VARCHAR(100) NULL,
  `telephone` VARCHAR(30) NULL,
  `email` VARCHAR(150) NULL,
  `site_web` VARCHAR(255) NULL,
  `statut` VARCHAR(20) NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` DATETIME NULL,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_tiers_code` (`code`),
  KEY `ix_tiers_statut` (`statut`),
  KEY `ix_tiers_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tiers fournisseurs
CREATE TABLE IF NOT EXISTS `tiers_fournisseurs` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `tiers_id` BIGINT UNSIGNED NOT NULL,
  `numero_agrement` VARCHAR(100) NULL,
  `domaine_activite` VARCHAR(150) NULL,
  `delai_paiement_jours` INT UNSIGNED NOT NULL DEFAULT 0,
  `plafond_credit` DECIMAL(19,4) NULL,
  `statut_fournisseur` VARCHAR(30) NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_tiers_fournisseurs_tiers_id` (`tiers_id`),
  KEY `ix_tiers_fournisseurs_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tiers clients
CREATE TABLE IF NOT EXISTS `tiers_clients` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `tiers_id` BIGINT UNSIGNED NOT NULL,
  `code_client` VARCHAR(30) NULL,
  `limite_credit` DECIMAL(19,4) NULL,
  `conditions_paiement` VARCHAR(150) NULL,
  `solde_initial` DECIMAL(19,4) NOT NULL DEFAULT 0,
  `statut_client` VARCHAR(30) NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_tiers_clients_tiers_id` (`tiers_id`),
  UNIQUE KEY `uk_tiers_clients_code_client` (`code_client`),
  KEY `ix_tiers_clients_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tiers bailleurs
CREATE TABLE IF NOT EXISTS `tiers_bailleurs` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `tiers_id` BIGINT UNSIGNED NOT NULL,
  `code_bailleur` VARCHAR(30) NULL,
  `type_bailleur` VARCHAR(100) NULL,
  `pays_origine` VARCHAR(100) NULL,
  `personne_contact` VARCHAR(150) NULL,
  `conditions_financement` TEXT NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_tiers_bailleurs_tiers_id` (`tiers_id`),
  UNIQUE KEY `uk_tiers_bailleurs_code_bailleur` (`code_bailleur`),
  KEY `ix_tiers_bailleurs_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tiers bénéficiaires
CREATE TABLE IF NOT EXISTS `tiers_beneficiaires` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `tiers_id` BIGINT UNSIGNED NOT NULL,
  `categorie_beneficiaire` VARCHAR(100) NULL,
  `numero_dossier` VARCHAR(100) NULL,
  `date_inscription` DATE NULL,
  `statut_beneficiaire` VARCHAR(30) NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_tiers_beneficiaires_tiers_id` (`tiers_id`),
  KEY `ix_tiers_beneficiaires_date_inscription` (`date_inscription`),
  KEY `ix_tiers_beneficiaires_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tiers contacts
CREATE TABLE IF NOT EXISTS `tiers_contacts` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `tiers_id` BIGINT UNSIGNED NOT NULL,
  `nom` VARCHAR(150) NOT NULL,
  `fonction` VARCHAR(100) NULL,
  `telephone` VARCHAR(30) NULL,
  `email` VARCHAR(150) NULL,
  `est_principal` BOOLEAN NOT NULL DEFAULT FALSE,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_tiers_contacts_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tiers bancaires
CREATE TABLE IF NOT EXISTS `tiers_bancaires` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `tiers_id` BIGINT UNSIGNED NULL,
  `banque_id` BIGINT UNSIGNED NULL,
  `nom_titulaire` VARCHAR(150) NOT NULL,
  `numero_compte` VARCHAR(255) NOT NULL,
  `iban` VARCHAR(255) NULL,
  `swift_bic` VARCHAR(20) NULL,
  `devise_id` BIGINT UNSIGNED NULL,
  `est_principal` BOOLEAN NOT NULL DEFAULT FALSE,
  `statut` VARCHAR(20) NULL DEFAULT 'ACTIF',
  `numero_masque` VARCHAR(40) NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_tiers_bancaires_statut` (`statut`),
  KEY `ix_tiers_bancaires_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Banques
CREATE TABLE IF NOT EXISTS `banques` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `code` VARCHAR(30) NOT NULL,
  `nom` VARCHAR(150) NOT NULL,
  `pays` VARCHAR(100) NULL,
  `adresse` TEXT NULL,
  `telephone` VARCHAR(30) NULL,
  `email` VARCHAR(150) NULL,
  `swift_bic` VARCHAR(20) NULL,
  `statut` VARCHAR(20) NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_banques_code` (`code`),
  KEY `ix_banques_statut` (`statut`),
  KEY `ix_banques_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Comptes bancaires
CREATE TABLE IF NOT EXISTS `comptes_bancaires` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NOT NULL,
  `banque_id` BIGINT UNSIGNED NULL,
  `devise_id` BIGINT UNSIGNED NULL,
  `journal_comptable_id` BIGINT UNSIGNED NULL,
  `compte_comptable_id` BIGINT UNSIGNED NULL,
  `code` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(150) NOT NULL,
  `numero_compte` VARCHAR(255) NOT NULL,
  `titulaire` VARCHAR(150) NULL,
  `solde_initial` DECIMAL(19,4) NOT NULL DEFAULT 0,
  `date_solde_initial` DATE NULL,
  `statut` VARCHAR(20) NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `numero_masque` VARCHAR(40) NULL,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_comptes_bancaires_date_solde_initial` (`date_solde_initial`),
  KEY `ix_comptes_bancaires_statut` (`statut`),
  KEY `ix_comptes_bancaires_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Caisses
CREATE TABLE IF NOT EXISTS `caisses` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NULL,
  `devise_id` BIGINT UNSIGNED NULL,
  `compte_comptable_id` BIGINT UNSIGNED NULL,
  `code` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(150) NOT NULL,
  `lieu` VARCHAR(150) NULL,
  `solde_initial` DECIMAL(19,4) NOT NULL DEFAULT 0,
  `plafond` DECIMAL(19,4) NULL,
  `responsable_id` BIGINT UNSIGNED NULL,
  `statut` VARCHAR(20) NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_caisses_statut` (`statut`),
  KEY `ix_caisses_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Modes paiement
CREATE TABLE IF NOT EXISTS `modes_paiement` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `code` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(100) NOT NULL,
  `description` TEXT NULL,
  `exige_reference` BOOLEAN NOT NULL DEFAULT FALSE,
  `statut` VARCHAR(20) NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_modes_paiement_code` (`code`),
  KEY `ix_modes_paiement_statut` (`statut`),
  KEY `ix_modes_paiement_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Catégories taxes
CREATE TABLE IF NOT EXISTS `categories_taxes` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `code` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(100) NOT NULL,
  `description` TEXT NULL,
  `statut` VARCHAR(20) NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_categories_taxes_code` (`code`),
  KEY `ix_categories_taxes_statut` (`statut`),
  KEY `ix_categories_taxes_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Taxes
CREATE TABLE IF NOT EXISTS `taxes` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `categorie_taxe_id` BIGINT UNSIGNED NULL,
  `code` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(150) NOT NULL,
  `taux` DECIMAL(9,4) NOT NULL,
  `base_calcul` VARCHAR(30) NOT NULL,
  `date_debut` DATE NOT NULL,
  `date_fin` DATE NULL,
  `est_inclusif` BOOLEAN NOT NULL DEFAULT FALSE,
  `statut` VARCHAR(20) NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_taxes_code` (`code`),
  KEY `ix_taxes_date_debut` (`date_debut`),
  KEY `ix_taxes_date_fin` (`date_fin`),
  KEY `ix_taxes_statut` (`statut`),
  KEY `ix_taxes_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Unités mesure
CREATE TABLE IF NOT EXISTS `unites_mesure` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `code` VARCHAR(20) NOT NULL,
  `libelle` VARCHAR(100) NOT NULL,
  `symbole` VARCHAR(20) NULL,
  `type_unite` VARCHAR(50) NULL,
  `statut` VARCHAR(20) NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_unites_mesure_code` (`code`),
  KEY `ix_unites_mesure_statut` (`statut`),
  KEY `ix_unites_mesure_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Catégories articles
CREATE TABLE IF NOT EXISTS `categories_articles` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `code` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(150) NOT NULL,
  `description` TEXT NULL,
  `categorie_parent_id` BIGINT UNSIGNED NULL,
  `statut` VARCHAR(20) NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_categories_articles_code` (`code`),
  KEY `ix_categories_articles_statut` (`statut`),
  KEY `ix_categories_articles_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Catégories immobilisations
CREATE TABLE IF NOT EXISTS `categories_immobilisations` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `code` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(150) NOT NULL,
  `duree_amortissement_mois` INT UNSIGNED NULL,
  `methode_amortissement` VARCHAR(50) NULL,
  `compte_immobilisation_id` BIGINT UNSIGNED NULL,
  `compte_amortissement_id` BIGINT UNSIGNED NULL,
  `compte_charge_id` BIGINT UNSIGNED NULL,
  `statut` VARCHAR(20) NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_categories_immobilisations_code` (`code`),
  KEY `ix_categories_immobilisations_statut` (`statut`),
  KEY `ix_categories_immobilisations_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Numérotations
CREATE TABLE IF NOT EXISTS `numerotations` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NULL,
  `exercice_comptable_id` BIGINT UNSIGNED NULL,
  `journal_id` BIGINT UNSIGNED NULL,
  `type_document` VARCHAR(50) NOT NULL,
  `prefixe` VARCHAR(30) NULL,
  `suffixe` VARCHAR(30) NULL,
  `dernier_numero` BIGINT UNSIGNED NOT NULL DEFAULT 0,
  `longueur_numero` TINYINT UNSIGNED NOT NULL DEFAULT 5,
  `format_numero` VARCHAR(100) NULL,
  `actif` BOOLEAN NOT NULL DEFAULT TRUE,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_numerotations_d848c50f` (`entite_id`, `exercice_comptable_id`, `journal_id`, `type_document`),
  KEY `ix_numerotations_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Paramètres système
CREATE TABLE IF NOT EXISTS `parametres_systeme` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NULL,
  `code` VARCHAR(100) NOT NULL,
  `libelle` VARCHAR(150) NOT NULL,
  `valeur` TEXT NULL,
  `type_valeur` VARCHAR(30) NOT NULL,
  `description` TEXT NULL,
  `modifiable` BOOLEAN NOT NULL DEFAULT TRUE,
  `updated_by` BIGINT UNSIGNED NULL,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_parametres_systeme_entite_id_code` (`entite_id`, `code`),
  KEY `ix_parametres_systeme_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Lieux géographiques
CREATE TABLE IF NOT EXISTS `lieux_geographiques` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `lieu_parent_id` BIGINT UNSIGNED NULL,
  `code` VARCHAR(30) NULL,
  `nom` VARCHAR(150) NOT NULL,
  `type_lieu` VARCHAR(50) NOT NULL,
  `pays` VARCHAR(100) NULL,
  `latitude` DECIMAL(10,7) NULL,
  `longitude` DECIMAL(10,7) NULL,
  `statut` VARCHAR(20) NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_lieux_geographiques_statut` (`statut`),
  KEY `ix_lieux_geographiques_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
