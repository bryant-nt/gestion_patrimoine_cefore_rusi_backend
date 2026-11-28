-- =====================================================================
-- ERP CEFORE-RUSI — organisation securite
-- Base MySQL 8.x (InnoDB, utf8mb4) — migration Flyway
-- =====================================================================

-- Organisations
CREATE TABLE IF NOT EXISTS `organisations` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `code` VARCHAR(30) NOT NULL,
  `nom` VARCHAR(150) NOT NULL,
  `sigle` VARCHAR(30) NULL,
  `description` TEXT NULL,
  `adresse` VARCHAR(255) NULL,
  `telephone` VARCHAR(30) NULL,
  `email` VARCHAR(150) NULL,
  `pays` VARCHAR(100) NULL,
  `logo` VARCHAR(255) NULL,
  `statut` ENUM('ACTIF','INACTIF') NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` DATETIME NULL,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_organisations_code` (`code`),
  KEY `ix_organisations_statut` (`statut`),
  KEY `ix_organisations_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Entités
CREATE TABLE IF NOT EXISTS `entites` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `organisation_id` BIGINT UNSIGNED NOT NULL,
  `code` VARCHAR(30) NOT NULL,
  `nom` VARCHAR(150) NOT NULL,
  `sigle` VARCHAR(30) NULL,
  `type_entite` VARCHAR(50) NOT NULL,
  `entite_parent_id` BIGINT UNSIGNED NULL,
  `adresse` VARCHAR(255) NULL,
  `telephone` VARCHAR(30) NULL,
  `email` VARCHAR(150) NULL,
  `devise_base_id` BIGINT UNSIGNED NULL,
  `statut` ENUM('ACTIF','INACTIF') NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` DATETIME NULL,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_entites_organisation_id_code` (`organisation_id`, `code`),
  KEY `ix_entites_statut` (`statut`),
  KEY `ix_entites_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Services
CREATE TABLE IF NOT EXISTS `services` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NOT NULL,
  `service_parent_id` BIGINT UNSIGNED NULL,
  `code` VARCHAR(30) NOT NULL,
  `nom` VARCHAR(150) NOT NULL,
  `description` TEXT NULL,
  `responsable_id` BIGINT UNSIGNED NULL,
  `date_creation` DATE NULL,
  `statut` ENUM('ACTIF','INACTIF') NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` DATETIME NULL,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `ix_services_date_creation` (`date_creation`),
  KEY `ix_services_statut` (`statut`),
  KEY `ix_services_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Postes
CREATE TABLE IF NOT EXISTS `postes` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NOT NULL,
  `service_id` BIGINT UNSIGNED NULL,
  `code` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(150) NOT NULL,
  `description` TEXT NULL,
  `niveau_hierarchique` INT NULL,
  `est_responsable` BOOLEAN NOT NULL DEFAULT FALSE,
  `statut` ENUM('ACTIF','INACTIF') NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` DATETIME NULL,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `ix_postes_statut` (`statut`),
  KEY `ix_postes_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Fonctions
CREATE TABLE IF NOT EXISTS `fonctions` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `code` VARCHAR(30) NOT NULL,
  `libelle` VARCHAR(150) NOT NULL,
  `description` TEXT NULL,
  `statut` ENUM('ACTIF','INACTIF') NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_fonctions_code` (`code`),
  KEY `ix_fonctions_statut` (`statut`),
  KEY `ix_fonctions_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Utilisateurs
CREATE TABLE IF NOT EXISTS `utilisateurs` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NULL,
  `nom` VARCHAR(100) NOT NULL,
  `prenom` VARCHAR(100) NOT NULL,
  `nom_utilisateur` VARCHAR(80) NOT NULL,
  `email` VARCHAR(150) NOT NULL,
  `telephone` VARCHAR(30) NULL,
  `mot_de_passe_hash` VARCHAR(255) NOT NULL,
  `photo` VARCHAR(255) NULL,
  `statut` ENUM('ACTIF','INACTIF','BLOQUE') NULL DEFAULT 'ACTIF',
  `derniere_connexion` DATETIME NULL,
  `changement_mot_de_passe` BOOLEAN NOT NULL DEFAULT FALSE,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` DATETIME NULL,
  `employe_id` BIGINT UNSIGNED NULL,
  `tentatives_echec` INT UNSIGNED NOT NULL DEFAULT 0,
  `date_verrouillage` DATETIME NULL,
  `mfa_active` BOOLEAN NOT NULL DEFAULT FALSE,
  `mfa_secret` VARCHAR(128) NULL,
  `date_changement_mot_de_passe` DATETIME NULL,
  `jeton_reinitialisation_hash` VARCHAR(128) NULL,
  `date_expiration_reinitialisation` DATETIME NULL,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_utilisateurs_nom_utilisateur` (`nom_utilisateur`),
  UNIQUE KEY `uk_utilisateurs_email` (`email`),
  KEY `ix_utilisateurs_statut` (`statut`),
  KEY `ix_utilisateurs_deleted_at` (`deleted_at`),
  KEY `ix_utilisateurs_date_verrouillage` (`date_verrouillage`),
  KEY `ix_utilisateurs_date_changement_mot_de_passe` (`date_changement_mot_de_passe`),
  KEY `ix_utilisateurs_date_expiration_reinitialisation` (`date_expiration_reinitialisation`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Roles
CREATE TABLE IF NOT EXISTS `roles` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `code` VARCHAR(50) NOT NULL,
  `nom` VARCHAR(100) NOT NULL,
  `description` TEXT NULL,
  `est_systeme` BOOLEAN NOT NULL DEFAULT FALSE,
  `statut` ENUM('ACTIF','INACTIF') NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_roles_code` (`code`),
  KEY `ix_roles_statut` (`statut`),
  KEY `ix_roles_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Permissions
CREATE TABLE IF NOT EXISTS `permissions` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `code` VARCHAR(120) NOT NULL,
  `nom` VARCHAR(150) NOT NULL,
  `module` VARCHAR(80) NOT NULL,
  `description` TEXT NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `action` VARCHAR(40) NULL,
  `ressource` VARCHAR(80) NULL,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_permissions_code` (`code`),
  KEY `ix_permissions_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Role permissions
CREATE TABLE IF NOT EXISTS `role_permissions` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `role_id` BIGINT UNSIGNED NOT NULL,
  `permission_id` BIGINT UNSIGNED NOT NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_permissions_role_id_permission_id` (`role_id`, `permission_id`),
  KEY `ix_role_permissions_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Utilisateur roles
CREATE TABLE IF NOT EXISTS `utilisateur_roles` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `utilisateur_id` BIGINT UNSIGNED NOT NULL,
  `role_id` BIGINT UNSIGNED NOT NULL,
  `entite_id` BIGINT UNSIGNED NULL,
  `date_debut` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `date_fin` DATETIME NULL,
  `attribue_par` BIGINT UNSIGNED NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_utilisateur_roles_utilisateur_id_role_id_entite_id` (`utilisateur_id`, `role_id`, `entite_id`),
  KEY `ix_utilisateur_roles_date_debut` (`date_debut`),
  KEY `ix_utilisateur_roles_date_fin` (`date_fin`),
  KEY `ix_utilisateur_roles_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Délégations
CREATE TABLE IF NOT EXISTS `delegations` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NOT NULL,
  `delegant_id` BIGINT UNSIGNED NOT NULL,
  `delegataire_id` BIGINT UNSIGNED NOT NULL,
  `objet` VARCHAR(200) NOT NULL,
  `description` TEXT NULL,
  `date_debut` DATETIME NOT NULL,
  `date_fin` DATETIME NOT NULL,
  `statut` ENUM('EN_ATTENTE','ACTIVE','EXPIREE','ANNULEE') NOT NULL DEFAULT 'EN_ATTENTE',
  `approuve_par` BIGINT UNSIGNED NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_delegations_date_debut` (`date_debut`),
  KEY `ix_delegations_date_fin` (`date_fin`),
  KEY `ix_delegations_statut` (`statut`),
  KEY `ix_delegations_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Responsabilités
CREATE TABLE IF NOT EXISTS `responsabilites` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NOT NULL,
  `code` VARCHAR(50) NOT NULL,
  `libelle` VARCHAR(150) NOT NULL,
  `description` TEXT NULL,
  `statut` ENUM('ACTIF','INACTIF') NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_responsabilites_statut` (`statut`),
  KEY `ix_responsabilites_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Attributions responsabilités
CREATE TABLE IF NOT EXISTS `attributions_responsabilites` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `responsabilite_id` BIGINT UNSIGNED NOT NULL,
  `utilisateur_id` BIGINT UNSIGNED NOT NULL,
  `entite_id` BIGINT UNSIGNED NOT NULL,
  `service_id` BIGINT UNSIGNED NULL,
  `date_debut` DATE NOT NULL,
  `date_fin` DATE NULL,
  `attribue_par` BIGINT UNSIGNED NULL,
  `statut` ENUM('ACTIVE','TERMINEE','ANNULEE') NULL DEFAULT 'ACTIVE',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_attributions_responsabilites_date_debut` (`date_debut`),
  KEY `ix_attributions_responsabilites_date_fin` (`date_fin`),
  KEY `ix_attributions_responsabilites_statut` (`statut`),
  KEY `ix_attributions_responsabilites_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Utilisateur périmètres
CREATE TABLE IF NOT EXISTS `utilisateur_perimetres` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `utilisateur_id` BIGINT UNSIGNED NOT NULL,
  `entite_id` BIGINT UNSIGNED NULL,
  `service_id` BIGINT UNSIGNED NULL,
  `projet_id` BIGINT UNSIGNED NULL,
  `exercice_comptable_id` BIGINT UNSIGNED NULL,
  `exercice_budgetaire_id` BIGINT UNSIGNED NULL,
  `type_perimetre` VARCHAR(50) NOT NULL,
  `date_debut` DATETIME NOT NULL,
  `date_fin` DATETIME NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_utilisateur_perimetres_date_debut` (`date_debut`),
  KEY `ix_utilisateur_perimetres_date_fin` (`date_fin`),
  KEY `ix_utilisateur_perimetres_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Sessions utilisateurs
CREATE TABLE IF NOT EXISTS `sessions_utilisateurs` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `utilisateur_id` BIGINT UNSIGNED NOT NULL,
  `identifiant_session` VARCHAR(255) NOT NULL,
  `adresse_ip` VARCHAR(45) NULL,
  `user_agent` TEXT NULL,
  `date_connexion` DATETIME NOT NULL,
  `date_expiration` DATETIME NOT NULL,
  `date_deconnexion` DATETIME NULL,
  `statut` ENUM('ACTIVE','EXPIREE','REVOQUEE') NULL DEFAULT 'ACTIVE',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_sessions_utilisateurs_identifiant_session` (`identifiant_session`),
  KEY `ix_sessions_utilisateurs_date_connexion` (`date_connexion`),
  KEY `ix_sessions_utilisateurs_date_expiration` (`date_expiration`),
  KEY `ix_sessions_utilisateurs_date_deconnexion` (`date_deconnexion`),
  KEY `ix_sessions_utilisateurs_statut` (`statut`),
  KEY `ix_sessions_utilisateurs_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Groupes utilisateurs
CREATE TABLE IF NOT EXISTS `groupes_utilisateurs` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `entite_id` BIGINT UNSIGNED NOT NULL,
  `code` VARCHAR(50) NOT NULL,
  `nom` VARCHAR(120) NOT NULL,
  `description` TEXT NULL,
  `responsable_id` BIGINT UNSIGNED NULL,
  `statut` ENUM('ACTIF','INACTIF') NULL DEFAULT 'ACTIF',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_groupes_utilisateurs_statut` (`statut`),
  KEY `ix_groupes_utilisateurs_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Historique accès
CREATE TABLE IF NOT EXISTS `historique_acces` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `utilisateur_id` BIGINT UNSIGNED NULL,
  `session_utilisateur_id` BIGINT UNSIGNED NULL,
  `entite_id` BIGINT UNSIGNED NULL,
  `type_evenement` VARCHAR(60) NOT NULL,
  `adresse_ip` VARCHAR(45) NULL,
  `user_agent` TEXT NULL,
  `date_evenement` DATETIME(3) NOT NULL,
  `resultat` ENUM('SUCCES','ECHEC') NOT NULL,
  `details` TEXT NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_historique_acces_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Jetons rafraîchissement
CREATE TABLE IF NOT EXISTS `jetons_rafraichissement` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
  `utilisateur_id` BIGINT UNSIGNED NOT NULL,
  `session_utilisateur_id` BIGINT UNSIGNED NOT NULL,
  `jeton_hash` VARCHAR(255) NOT NULL,
  `date_creation` DATETIME NOT NULL,
  `date_expiration` DATETIME NOT NULL,
  `date_revocation` DATETIME NULL,
  `remplace_par_id` BIGINT UNSIGNED NULL,
  `adresse_ip` VARCHAR(45) NULL,
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_jetons_rafraichissement_jeton_hash` (`jeton_hash`),
  KEY `ix_jetons_rafraichissement_date_creation` (`date_creation`),
  KEY `ix_jetons_rafraichissement_date_expiration` (`date_expiration`),
  KEY `ix_jetons_rafraichissement_date_revocation` (`date_revocation`),
  KEY `ix_jetons_rafraichissement_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
