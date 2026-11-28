-- =====================================================================
-- ERP CEFORE-RUSI — ged workflow signature
-- Base MySQL 8.x (InnoDB, utf8mb4) — migration Flyway
-- =====================================================================

-- Documents
CREATE TABLE IF NOT EXISTS `documents` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Identifiant du document',
  `entite_id` BIGINT UNSIGNED NOT NULL COMMENT 'Entité propriétaire',
  `categorie_document_id` BIGINT UNSIGNED NULL COMMENT 'Catégorie du document',
  `code_document` VARCHAR(100) NOT NULL COMMENT 'Référence interne',
  `titre` VARCHAR(250) NOT NULL COMMENT 'Titre du document',
  `description` TEXT NULL COMMENT 'Description',
  `nom_fichier` VARCHAR(255) NOT NULL COMMENT 'Nom du fichier',
  `nom_fichier_stocke` VARCHAR(255) NOT NULL COMMENT 'Nom physique du fichier stocké',
  `extension` VARCHAR(20) NULL COMMENT 'Extension',
  `type_mime` VARCHAR(150) NULL COMMENT 'Type MIME',
  `taille_octets` BIGINT UNSIGNED NULL COMMENT 'Taille du fichier',
  `chemin_stockage` VARCHAR(500) NOT NULL COMMENT 'Emplacement du fichier',
  `empreinte_sha256` CHAR(64) NULL COMMENT 'Empreinte d''intégrité',
  `numero_document` VARCHAR(100) NULL COMMENT 'Numéro officiel',
  `date_document` DATE NULL COMMENT 'Date figurant sur le document',
  `date_reception` DATETIME NULL COMMENT 'Date de réception',
  `date_expiration` DATE NULL COMMENT 'Date d''expiration éventuelle',
  `confidentialite` VARCHAR(30) NULL DEFAULT 'INTERNE' COMMENT 'Niveau de confidentialité',
  `version_courante` INT UNSIGNED NOT NULL DEFAULT 1 COMMENT 'Version actuelle',
  `statut` VARCHAR(30) NULL DEFAULT 'ACTIF' COMMENT 'État du document',
  `cree_par` BIGINT UNSIGNED NOT NULL COMMENT 'Utilisateur créateur',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Date de création',
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP COMMENT 'Date de modification',
  `deleted_at` DATETIME NULL COMMENT 'Date de suppression logique',
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`),
  KEY `ix_documents_date_document` (`date_document`),
  KEY `ix_documents_date_reception` (`date_reception`),
  KEY `ix_documents_date_expiration` (`date_expiration`),
  KEY `ix_documents_statut` (`statut`),
  KEY `ix_documents_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Documents versions
CREATE TABLE IF NOT EXISTS `documents_versions` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Identifiant',
  `document_id` BIGINT UNSIGNED NOT NULL COMMENT 'Document concerné',
  `numero_version` INT UNSIGNED NOT NULL COMMENT 'Numéro de version',
  `nom_fichier` VARCHAR(255) NOT NULL COMMENT 'Nom du fichier',
  `nom_fichier_stocke` VARCHAR(255) NOT NULL COMMENT 'Nom physique',
  `chemin_stockage` VARCHAR(500) NOT NULL COMMENT 'Emplacement',
  `extension` VARCHAR(20) NULL COMMENT 'Extension',
  `type_mime` VARCHAR(150) NULL COMMENT 'Type MIME',
  `taille_octets` BIGINT UNSIGNED NULL COMMENT 'Taille',
  `empreinte_sha256` CHAR(64) NOT NULL COMMENT 'Empreinte du fichier',
  `motif_modification` TEXT NULL COMMENT 'Motif de création de la version',
  `est_version_courante` BOOLEAN NOT NULL DEFAULT FALSE COMMENT 'Indique la version actuelle',
  `ajoute_par` BIGINT UNSIGNED NOT NULL COMMENT 'Utilisateur ayant ajouté la version',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Date d''ajout',
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_documents_versions_document_id_numero_version` (`document_id`, `numero_version`),
  KEY `ix_documents_versions_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Documents liaisons
CREATE TABLE IF NOT EXISTS `documents_liaisons` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Identifiant',
  `document_id` BIGINT UNSIGNED NOT NULL COMMENT 'Document concerné',
  `module_source` VARCHAR(80) NOT NULL COMMENT 'Module d''origine',
  `table_source` VARCHAR(100) NOT NULL COMMENT 'Table concernée',
  `enregistrement_id` BIGINT UNSIGNED NOT NULL COMMENT 'Identifiant de l''enregistrement',
  `type_liaison` VARCHAR(50) NULL COMMENT 'Type de rattachement',
  `description` TEXT NULL COMMENT 'Description',
  `lie_par` BIGINT UNSIGNED NULL COMMENT 'Utilisateur ayant créé le lien',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Date de création',
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_documents_liaisons_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Catégories documents
CREATE TABLE IF NOT EXISTS `categories_documents` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Identifiant',
  `entite_id` BIGINT UNSIGNED NOT NULL COMMENT 'Entité concernée',
  `code` VARCHAR(50) NOT NULL COMMENT 'Code de catégorie',
  `libelle` VARCHAR(150) NOT NULL COMMENT 'Nom de la catégorie',
  `description` TEXT NULL COMMENT 'Description',
  `categorie_parent_id` BIGINT UNSIGNED NULL COMMENT 'Catégorie supérieure',
  `duree_conservation` INT UNSIGNED NULL COMMENT 'Durée de conservation en mois',
  `confidentialite_defaut` VARCHAR(30) NULL DEFAULT 'INTERNE' COMMENT 'Confidentialité par défaut',
  `extension_autorisees` VARCHAR(500) NULL COMMENT 'Extensions autorisées',
  `taille_maximale_octets` BIGINT UNSIGNED NULL COMMENT 'Taille maximale autorisée',
  `est_active` BOOLEAN NOT NULL DEFAULT TRUE COMMENT 'Statut',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Date de création',
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP COMMENT 'Date de modification',
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_categories_documents_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Workflows
CREATE TABLE IF NOT EXISTS `workflows` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Identifiant',
  `entite_id` BIGINT UNSIGNED NOT NULL COMMENT 'Entité propriétaire',
  `code` VARCHAR(50) NOT NULL COMMENT 'Code du workflow',
  `libelle` VARCHAR(200) NOT NULL COMMENT 'Nom du workflow',
  `description` TEXT NULL COMMENT 'Description',
  `module_concerne` VARCHAR(80) NOT NULL COMMENT 'Module concerné',
  `type_objet` VARCHAR(100) NOT NULL COMMENT 'Type d''objet traité',
  `est_automatique` BOOLEAN NOT NULL DEFAULT FALSE COMMENT 'Indique si certaines étapes sont automatisées',
  `est_actif` BOOLEAN NOT NULL DEFAULT TRUE COMMENT 'Statut',
  `cree_par` BIGINT UNSIGNED NULL COMMENT 'Auteur',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Date de création',
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP COMMENT 'Date de modification',
  `numero_version` INT UNSIGNED NOT NULL DEFAULT 1 COMMENT 'Version du circuit',
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_workflows_entite_id_code_version` (`entite_id`, `code`, `version`),
  KEY `ix_workflows_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Workflow étapes
CREATE TABLE IF NOT EXISTS `workflow_etapes` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Identifiant',
  `workflow_id` BIGINT UNSIGNED NOT NULL COMMENT 'Workflow concerné',
  `code` VARCHAR(50) NOT NULL COMMENT 'Code de l''étape',
  `libelle` VARCHAR(150) NOT NULL COMMENT 'Intitulé',
  `description` TEXT NULL COMMENT 'Description',
  `ordre` INT UNSIGNED NOT NULL COMMENT 'Ordre de passage',
  `type_etape` VARCHAR(40) NOT NULL COMMENT 'Contrôle, validation, signature, information',
  `mode_traitement` VARCHAR(30) NULL DEFAULT 'SEQUENTIEL' COMMENT 'Mode de traitement',
  `delai_heures` INT UNSIGNED NULL COMMENT 'Délai indicatif',
  `est_obligatoire` BOOLEAN NOT NULL DEFAULT TRUE COMMENT 'Étape obligatoire',
  `autorise_rejet` BOOLEAN NOT NULL DEFAULT TRUE COMMENT 'Autorise le rejet',
  `autorise_retour` BOOLEAN NOT NULL DEFAULT TRUE COMMENT 'Autorise le retour à une étape précédente',
  `est_active` BOOLEAN NOT NULL DEFAULT TRUE COMMENT 'Statut',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Date de création',
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_workflow_etapes_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Workflow affectations
CREATE TABLE IF NOT EXISTS `workflow_affectations` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Identifiant',
  `workflow_etape_id` BIGINT UNSIGNED NOT NULL COMMENT 'Étape concernée',
  `utilisateur_id` BIGINT UNSIGNED NULL COMMENT 'Utilisateur affecté',
  `service_id` BIGINT UNSIGNED NULL COMMENT 'Service concerné',
  `role_id` BIGINT UNSIGNED NULL COMMENT 'Rôle requis',
  `type_affectation` VARCHAR(30) NOT NULL COMMENT 'UTILISATEUR, SERVICE ou ROLE',
  `est_responsable` BOOLEAN NOT NULL DEFAULT FALSE COMMENT 'Affectation principale',
  `est_obligatoire` BOOLEAN NOT NULL DEFAULT TRUE COMMENT 'Participation obligatoire',
  `peut_deleguer` BOOLEAN NOT NULL DEFAULT FALSE COMMENT 'Autorisation de délégation',
  `delai_heures` INT UNSIGNED NULL COMMENT 'Délai de traitement',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Date de création',
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_workflow_affectations_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Workflow instances
CREATE TABLE IF NOT EXISTS `workflow_instances` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Identifiant',
  `entite_id` BIGINT UNSIGNED NOT NULL COMMENT 'Entité concernée',
  `workflow_id` BIGINT UNSIGNED NOT NULL COMMENT 'Workflow utilisé',
  `document_id` BIGINT UNSIGNED NULL COMMENT 'Document concerné',
  `module_source` VARCHAR(80) NULL COMMENT 'Module d''origine',
  `table_source` VARCHAR(100) NULL COMMENT 'Table d''origine',
  `enregistrement_id` BIGINT UNSIGNED NULL COMMENT 'Identifiant de l''objet traité',
  `reference_instance` VARCHAR(100) NOT NULL COMMENT 'Référence de l''instance',
  `etape_courante_id` BIGINT UNSIGNED NULL COMMENT 'Étape actuelle',
  `date_demarrage` DATETIME NOT NULL COMMENT 'Date de démarrage',
  `date_fin` DATETIME NULL COMMENT 'Date de fin',
  `demarre_par` BIGINT UNSIGNED NOT NULL COMMENT 'Initiateur',
  `statut` VARCHAR(30) NULL DEFAULT 'EN_COURS' COMMENT 'État de l''exécution',
  `commentaire` TEXT NULL COMMENT 'Observation',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Date de création',
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP COMMENT 'Date de modification',
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_workflow_instances_date_demarrage` (`date_demarrage`),
  KEY `ix_workflow_instances_date_fin` (`date_fin`),
  KEY `ix_workflow_instances_statut` (`statut`),
  KEY `ix_workflow_instances_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Workflow actions
CREATE TABLE IF NOT EXISTS `workflow_actions` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Identifiant',
  `workflow_instance_id` BIGINT UNSIGNED NOT NULL COMMENT 'Instance concernée',
  `workflow_etape_id` BIGINT UNSIGNED NOT NULL COMMENT 'Étape concernée',
  `utilisateur_id` BIGINT UNSIGNED NOT NULL COMMENT 'Utilisateur intervenant',
  `type_action` VARCHAR(40) NOT NULL COMMENT 'Action effectuée',
  `decision` VARCHAR(30) NULL COMMENT 'Décision',
  `commentaire` TEXT NULL COMMENT 'Commentaire',
  `date_action` DATETIME NOT NULL COMMENT 'Date de l''action',
  `date_debut_traitement` DATETIME NULL COMMENT 'Début du traitement',
  `date_fin_traitement` DATETIME NULL COMMENT 'Fin du traitement',
  `adresse_ip` VARCHAR(45) NULL COMMENT 'Adresse IP de l''intervenant',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Date d''enregistrement',
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_workflow_actions_date_action` (`date_action`),
  KEY `ix_workflow_actions_date_debut_traitement` (`date_debut_traitement`),
  KEY `ix_workflow_actions_date_fin_traitement` (`date_fin_traitement`),
  KEY `ix_workflow_actions_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Historique statuts
CREATE TABLE IF NOT EXISTS `historique_statuts` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Identifiant',
  `entite_id` BIGINT UNSIGNED NOT NULL COMMENT 'Entité concernée',
  `module_source` VARCHAR(80) NOT NULL COMMENT 'Module',
  `table_source` VARCHAR(100) NOT NULL COMMENT 'Table concernée',
  `enregistrement_id` BIGINT UNSIGNED NOT NULL COMMENT 'Identifiant de l''objet',
  `ancien_statut` VARCHAR(40) NULL COMMENT 'Ancien état',
  `nouveau_statut` VARCHAR(40) NOT NULL COMMENT 'Nouvel état',
  `motif` TEXT NULL COMMENT 'Motif du changement',
  `modifie_par` BIGINT UNSIGNED NOT NULL COMMENT 'Utilisateur responsable',
  `date_modification` DATETIME NOT NULL COMMENT 'Date du changement',
  `adresse_ip` VARCHAR(45) NULL COMMENT 'Adresse IP',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Date d''enregistrement',
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_historique_statuts_date_modification` (`date_modification`),
  KEY `ix_historique_statuts_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Circuits signature
CREATE TABLE IF NOT EXISTS `circuits_signature` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Identifiant',
  `entite_id` BIGINT UNSIGNED NOT NULL COMMENT 'Entité concernée',
  `code` VARCHAR(50) NOT NULL COMMENT 'Code du circuit',
  `libelle` VARCHAR(200) NOT NULL COMMENT 'Intitulé',
  `description` TEXT NULL COMMENT 'Description',
  `type_document` VARCHAR(100) NOT NULL COMMENT 'Type de document',
  `mode_signature` VARCHAR(30) NOT NULL COMMENT 'Mode de signature',
  `ordre_signature` VARCHAR(30) NULL DEFAULT 'SEQUENTIEL' COMMENT 'Ordre de signature',
  `nombre_signatures_requises` INT UNSIGNED NOT NULL DEFAULT 1 COMMENT 'Nombre de signatures',
  `est_actif` BOOLEAN NOT NULL DEFAULT TRUE COMMENT 'Statut',
  `cree_par` BIGINT UNSIGNED NULL COMMENT 'Auteur',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Date de création',
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP COMMENT 'Date de modification',
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_circuits_signature_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Signataires
CREATE TABLE IF NOT EXISTS `signataires` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Identifiant',
  `entite_id` BIGINT UNSIGNED NOT NULL COMMENT 'Entité de rattachement',
  `utilisateur_id` BIGINT UNSIGNED NOT NULL COMMENT 'Utilisateur concerné',
  `circuit_signature_id` BIGINT UNSIGNED NULL COMMENT 'Circuit autorisé',
  `fonction_signataire` VARCHAR(150) NULL COMMENT 'Fonction officielle',
  `niveau_autorisation` VARCHAR(50) NULL COMMENT 'Niveau d''autorisation',
  `identifiant_certificat` VARCHAR(255) NULL COMMENT 'Référence du certificat',
  `prestataire_certificat` VARCHAR(200) NULL COMMENT 'Prestataire de certification',
  `date_debut_validite` DATE NULL COMMENT 'Début de validité',
  `date_fin_validite` DATE NULL COMMENT 'Fin de validité',
  `est_actif` BOOLEAN NOT NULL DEFAULT TRUE COMMENT 'Autorisation active',
  `autorise_par` BIGINT UNSIGNED NULL COMMENT 'Autorité ayant accordé l''autorisation',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Date de création',
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP COMMENT 'Date de modification',
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_signataires_date_debut_validite` (`date_debut_validite`),
  KEY `ix_signataires_date_fin_validite` (`date_fin_validite`),
  KEY `ix_signataires_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Signatures électroniques
CREATE TABLE IF NOT EXISTS `signatures_electroniques` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Identifiant',
  `entite_id` BIGINT UNSIGNED NOT NULL COMMENT 'Entité concernée',
  `document_id` BIGINT UNSIGNED NOT NULL COMMENT 'Document signé',
  `document_version_id` BIGINT UNSIGNED NOT NULL COMMENT 'Version exacte signée',
  `signataire_id` BIGINT UNSIGNED NOT NULL COMMENT 'Signataire',
  `circuit_signature_id` BIGINT UNSIGNED NULL COMMENT 'Circuit concerné',
  `reference_signature` VARCHAR(150) NOT NULL COMMENT 'Référence de signature',
  `type_signature` VARCHAR(30) NOT NULL COMMENT 'Type de signature',
  `algorithme_signature` VARCHAR(100) NULL COMMENT 'Algorithme utilisé',
  `empreinte_document` CHAR(64) NOT NULL COMMENT 'Empreinte du document signé',
  `empreinte_signature` TEXT NULL COMMENT 'Empreinte ou référence de signature',
  `identifiant_certificat` VARCHAR(255) NULL COMMENT 'Référence du certificat',
  `prestataire_signature` VARCHAR(200) NULL COMMENT 'Prestataire utilisé',
  `date_demande` DATETIME NOT NULL COMMENT 'Date de demande',
  `date_signature` DATETIME NULL COMMENT 'Date effective',
  `statut` VARCHAR(30) NULL DEFAULT 'EN_ATTENTE' COMMENT 'Résultat',
  `motif_echec` TEXT NULL COMMENT 'Motif d''échec éventuel',
  `reference_externe` VARCHAR(255) NULL COMMENT 'Identifiant chez le prestataire',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Date de création',
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_signatures_electroniques_date_demande` (`date_demande`),
  KEY `ix_signatures_electroniques_date_signature` (`date_signature`),
  KEY `ix_signatures_electroniques_statut` (`statut`),
  KEY `ix_signatures_electroniques_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Preuves signature
CREATE TABLE IF NOT EXISTS `preuves_signature` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Identifiant',
  `signature_electronique_id` BIGINT UNSIGNED NOT NULL COMMENT 'Signature concernée',
  `type_preuve` VARCHAR(50) NOT NULL COMMENT 'Type de preuve',
  `reference_preuve` VARCHAR(255) NULL COMMENT 'Référence',
  `description` TEXT NULL COMMENT 'Description',
  `chemin_stockage` VARCHAR(500) NULL COMMENT 'Emplacement de la preuve',
  `empreinte_sha256` CHAR(64) NULL COMMENT 'Empreinte du fichier',
  `donnees_validation` JSON NULL COMMENT 'Résultat technique de validation',
  `date_generation` DATETIME NOT NULL COMMENT 'Date de génération',
  `prestataire` VARCHAR(200) NULL COMMENT 'Organisme émetteur',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Date d''enregistrement',
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_preuves_signature_date_generation` (`date_generation`),
  KEY `ix_preuves_signature_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Horodatages signature
CREATE TABLE IF NOT EXISTS `horodatages_signature` (
  `id` BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT 'Identifiant',
  `signature_electronique_id` BIGINT UNSIGNED NOT NULL COMMENT 'Signature concernée',
  `reference_horodatage` VARCHAR(255) NOT NULL COMMENT 'Référence de l''horodatage',
  `date_heure_utc` DATETIME(3) NOT NULL COMMENT 'Date et heure UTC',
  `fuseau_horaire` VARCHAR(50) NULL DEFAULT 'UTC' COMMENT 'Fuseau horaire',
  `autorite_horodatage` VARCHAR(200) NULL COMMENT 'Autorité émettrice',
  `empreinte_document` CHAR(64) NULL COMMENT 'Empreinte concernée',
  `jeton_horodatage` LONGTEXT NULL COMMENT 'Jeton ou donnée de validation',
  `algorithme` VARCHAR(100) NULL COMMENT 'Algorithme utilisé',
  `statut_validation` VARCHAR(30) NULL DEFAULT 'A_VERIFIER' COMMENT 'État de validation',
  `date_verification` DATETIME NULL COMMENT 'Date de vérification',
  `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Date d''enregistrement',
  `updated_at` DATETIME NULL ON UPDATE CURRENT_TIMESTAMP,
  `created_by` BIGINT UNSIGNED NULL,
  `updated_by` BIGINT UNSIGNED NULL,
  `version` BIGINT NOT NULL DEFAULT 0,
  `deleted_at` DATETIME NULL,
  PRIMARY KEY (`id`),
  KEY `ix_horodatages_signature_date_verification` (`date_verification`),
  KEY `ix_horodatages_signature_deleted_at` (`deleted_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
