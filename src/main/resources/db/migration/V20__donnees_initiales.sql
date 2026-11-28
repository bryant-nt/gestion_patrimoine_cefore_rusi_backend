-- =====================================================================
-- ERP CEFORE-RUSI — données initiales (paramétrage de démarrage, à adapter)
-- =====================================================================

INSERT INTO `devises` (`id`, `code`, `libelle`, `symbole`, `nombre_decimales`, `mode_arrondi`, `est_devise_base`, `statut`) VALUES
  (1, 'BIF', 'Franc burundais', 'FBu', 0, 'HALF_UP', TRUE, 'ACTIF'),
  (2, 'USD', 'Dollar américain', '$', 2, 'HALF_UP', FALSE, 'ACTIF'),
  (3, 'EUR', 'Euro', '€', 2, 'HALF_UP', FALSE, 'ACTIF');

INSERT INTO `organisations` (`id`, `code`, `nom`, `sigle`, `description`, `adresse`, `pays`, `statut`) VALUES
  (1, 'CEFORE-RUSI', 'CEFORE-RUSI', 'CEFORE-RUSI', 'Organisation principale', 'Bujumbura', 'Burundi', 'ACTIF');

INSERT INTO `entites` (`id`, `organisation_id`, `code`, `nom`, `sigle`, `type_entite`, `adresse`, `devise_base_id`, `statut`) VALUES
  (1, 1, 'SIEGE', 'Siège CEFORE-RUSI', 'SIEGE', 'SIEGE', 'Bujumbura', 1, 'ACTIF');

INSERT INTO `services` (`id`, `entite_id`, `code`, `nom`, `statut`) VALUES
  (1, 1, 'DG', 'Direction générale', 'ACTIF'),
  (2, 1, 'DAF', 'Direction administrative et financière', 'ACTIF'),
  (3, 1, 'COMPTA', 'Service comptabilité', 'ACTIF'),
  (4, 1, 'BUDGET', 'Service budget et planification', 'ACTIF'),
  (5, 1, 'TRESOR', 'Service trésorerie', 'ACTIF'),
  (6, 1, 'RH', 'Service ressources humaines', 'ACTIF'),
  (7, 1, 'LOGIST', 'Service logistique et achats', 'ACTIF'),
  (8, 1, 'INFO', 'Service informatique', 'ACTIF');

UPDATE `services` SET service_parent_id = 2 WHERE id IN (3,4,5,6,7);
UPDATE `services` SET service_parent_id = 1 WHERE id IN (2,8);

INSERT INTO `utilisateurs` (`id`, `entite_id`, `nom`, `prenom`, `nom_utilisateur`, `email`, `mot_de_passe_hash`, `statut`, `changement_mot_de_passe`) VALUES
  (1, 1, 'Administrateur', 'Système', 'admin', 'admin@cefore-rusi.bi', '$2a$10$EvXGEHwS66ozEkIkAVQ1vu6wiDpDAoa8.6mN1fgLH9gKgQpaQN6JG', 'ACTIF', TRUE);

INSERT INTO `roles` (`id`, `code`, `nom`, `description`, `est_systeme`, `statut`) VALUES
  (1, 'SUPER_ADMIN', 'Super administrateur', 'Accès total au système', TRUE, 'ACTIF'),
  (2, 'ADMIN', 'Administrateur fonctionnel', 'Paramétrage, utilisateurs, référentiels', TRUE, 'ACTIF'),
  (3, 'DIRECTEUR', 'Directeur / Ordonnateur', 'Consultation globale, approbations', TRUE, 'ACTIF'),
  (4, 'CHEF_COMPTABLE', 'Chef comptable', 'Contrôle, comptabilisation, clôtures', TRUE, 'ACTIF'),
  (5, 'COMPTABLE', 'Comptable', 'Saisie des pièces, lettrage, consultations', TRUE, 'ACTIF'),
  (6, 'RESPONSABLE_BUDGET', 'Responsable budget', 'Budget, PTBA, engagements', TRUE, 'ACTIF'),
  (7, 'TRESORIER', 'Trésorier', 'Banques, caisses, paiements, rapprochements', TRUE, 'ACTIF'),
  (8, 'RH', 'Responsable RH', 'Personnel, contrats, présences, congés', TRUE, 'ACTIF'),
  (9, 'GESTIONNAIRE_PAIE', 'Gestionnaire de paie', 'Calcul et validation de la paie, déclarations', TRUE, 'ACTIF'),
  (10, 'ACHETEUR', 'Acheteur', 'Cycle d''achat et fournisseurs', TRUE, 'ACTIF'),
  (11, 'MAGASINIER', 'Magasinier', 'Stocks et inventaires', TRUE, 'ACTIF'),
  (12, 'GESTIONNAIRE_PATRIMOINE', 'Gestionnaire du patrimoine', 'Immobilisations et amortissements', TRUE, 'ACTIF'),
  (13, 'AUDITEUR', 'Auditeur / contrôle interne', 'Consultation et pistes d''audit', TRUE, 'ACTIF'),
  (14, 'UTILISATEUR', 'Utilisateur standard', 'Demandes, congés, notifications', TRUE, 'ACTIF');

INSERT INTO `utilisateur_roles` (`utilisateur_id`, `role_id`, `entite_id`) VALUES
  (1, 1, 1);

INSERT INTO `plans_comptables` (`id`, `code`, `libelle`, `description`, `pays`, `numero_version`, `date_debut`, `est_actif`) VALUES
  (1, 'PCN-BI', 'Plan comptable de référence CEFORE-RUSI', 'Plan de référence (classes 1 à 7) à valider avec la direction financière selon le PCN applicable', 'Burundi', '2026', '2026-01-01', TRUE);

INSERT INTO `comptes_comptables` (`id`, `plan_comptable_id`, `compte_parent_id`, `numero_compte`, `libelle`, `classe`, `type_compte`, `nature_solde`, `accepte_ecriture`, `exige_tiers`, `exige_analytique`, `est_collectif`, `est_actif`) VALUES
  (1, 1, NULL, '1', 'Comptes de ressources durables', '1', 'CAPITAUX', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (2, 1, 1, '10', 'Capital et dotations', '1', 'CAPITAUX', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (3, 1, 2, '101', 'Capital / dotation initiale', '1', 'CAPITAUX', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (4, 1, 2, '106', 'Réserves', '1', 'CAPITAUX', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (5, 1, 1, '11', 'Report à nouveau', '1', 'CAPITAUX', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (6, 1, 5, '110', 'Report à nouveau créditeur', '1', 'CAPITAUX', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (7, 1, 5, '119', 'Report à nouveau débiteur', '1', 'CAPITAUX', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (8, 1, 1, '12', 'Résultat net de l''exercice', '1', 'CAPITAUX', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (9, 1, 8, '121', 'Résultat net : bénéfice', '1', 'CAPITAUX', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (10, 1, 8, '129', 'Résultat net : perte', '1', 'CAPITAUX', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (11, 1, 1, '13', 'Subventions d''investissement', '1', 'CAPITAUX', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (12, 1, 11, '131', 'Subventions d''équipement reçues', '1', 'CAPITAUX', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (13, 1, 1, '16', 'Emprunts et dettes assimilées', '1', 'DETTES_FINANCIERES', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (14, 1, 13, '162', 'Emprunts auprès des établissements de crédit', '1', 'DETTES_FINANCIERES', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (15, 1, NULL, '2', 'Comptes d''actif immobilisé', '2', 'IMMOBILISATION', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (16, 1, 15, '21', 'Immobilisations incorporelles', '2', 'IMMOBILISATION', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (17, 1, 16, '213', 'Logiciels', '2', 'IMMOBILISATION', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (18, 1, 15, '22', 'Terrains', '2', 'IMMOBILISATION', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (19, 1, 18, '221', 'Terrains', '2', 'IMMOBILISATION', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (20, 1, 15, '23', 'Bâtiments et installations', '2', 'IMMOBILISATION', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (21, 1, 20, '231', 'Bâtiments', '2', 'IMMOBILISATION', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (22, 1, 15, '24', 'Matériel', '2', 'IMMOBILISATION', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (23, 1, 22, '241', 'Matériel et outillage', '2', 'IMMOBILISATION', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (24, 1, 22, '2441', 'Matériel de bureau', '2', 'IMMOBILISATION', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (25, 1, 22, '2442', 'Matériel informatique', '2', 'IMMOBILISATION', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (26, 1, 22, '2444', 'Mobilier de bureau', '2', 'IMMOBILISATION', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (27, 1, 22, '245', 'Matériel de transport', '2', 'IMMOBILISATION', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (28, 1, 15, '28', 'Amortissements', '2', 'AMORTISSEMENT', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (29, 1, 28, '2813', 'Amortissements des logiciels', '2', 'AMORTISSEMENT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (30, 1, 28, '2831', 'Amortissements des bâtiments', '2', 'AMORTISSEMENT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (31, 1, 28, '2841', 'Amortissements du matériel et outillage', '2', 'AMORTISSEMENT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (32, 1, 28, '2844', 'Amortissements du matériel et mobilier de bureau', '2', 'AMORTISSEMENT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (33, 1, 28, '2845', 'Amortissements du matériel de transport', '2', 'AMORTISSEMENT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (34, 1, NULL, '3', 'Comptes de stocks', '3', 'STOCK', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (35, 1, 34, '31', 'Marchandises', '3', 'STOCK', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (36, 1, 34, '32', 'Matières premières', '3', 'STOCK', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (37, 1, 34, '33', 'Autres approvisionnements (fournitures)', '3', 'STOCK', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (38, 1, NULL, '4', 'Comptes de tiers', '4', 'TIERS', 'MIXTE', FALSE, FALSE, FALSE, FALSE, TRUE),
  (39, 1, 38, '40', 'Fournisseurs et comptes rattachés', '4', 'TIERS', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (40, 1, 39, '401', 'Fournisseurs', '4', 'TIERS', 'CREDITEUR', TRUE, TRUE, FALSE, TRUE, TRUE),
  (41, 1, 39, '404', 'Fournisseurs d''investissements', '4', 'TIERS', 'CREDITEUR', TRUE, TRUE, FALSE, TRUE, TRUE),
  (42, 1, 39, '408', 'Fournisseurs, factures non parvenues', '4', 'TIERS', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (43, 1, 39, '409', 'Fournisseurs débiteurs, avances versées', '4', 'TIERS', 'DEBITEUR', TRUE, TRUE, FALSE, TRUE, TRUE),
  (44, 1, 38, '41', 'Clients et comptes rattachés', '4', 'TIERS', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (45, 1, 44, '411', 'Clients', '4', 'TIERS', 'DEBITEUR', TRUE, TRUE, FALSE, TRUE, TRUE),
  (46, 1, 44, '419', 'Clients créditeurs, avances reçues', '4', 'TIERS', 'CREDITEUR', TRUE, TRUE, FALSE, TRUE, TRUE),
  (47, 1, 38, '42', 'Personnel', '4', 'TIERS', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (48, 1, 47, '421', 'Personnel, avances et acomptes', '4', 'TIERS', 'DEBITEUR', TRUE, TRUE, FALSE, TRUE, TRUE),
  (49, 1, 47, '422', 'Personnel, rémunérations dues', '4', 'TIERS', 'CREDITEUR', TRUE, TRUE, FALSE, TRUE, TRUE),
  (50, 1, 38, '43', 'Organismes sociaux', '4', 'TIERS', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (51, 1, 50, '431', 'INSS — cotisations sociales', '4', 'TIERS', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (52, 1, 38, '44', 'État et collectivités publiques', '4', 'TIERS', 'MIXTE', FALSE, FALSE, FALSE, FALSE, TRUE),
  (53, 1, 52, '4431', 'TVA facturée', '4', 'TIERS', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (54, 1, 52, '4451', 'TVA récupérable sur achats', '4', 'TIERS', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (55, 1, 52, '4452', 'TVA récupérable sur immobilisations', '4', 'TIERS', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (56, 1, 52, '4471', 'OBR — impôt professionnel sur rémunérations (IPR) retenu', '4', 'TIERS', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (57, 1, 52, '4472', 'OBR — retenues à la source fournisseurs', '4', 'TIERS', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (58, 1, 38, '45', 'Bailleurs et partenaires', '4', 'TIERS', 'MIXTE', FALSE, FALSE, FALSE, FALSE, TRUE),
  (59, 1, 58, '4581', 'Bailleurs, subventions à recevoir', '4', 'TIERS', 'DEBITEUR', TRUE, TRUE, FALSE, TRUE, TRUE),
  (60, 1, 38, '47', 'Débiteurs et créditeurs divers', '4', 'TIERS', 'MIXTE', FALSE, FALSE, FALSE, FALSE, TRUE),
  (61, 1, 60, '4711', 'Compte d''attente', '4', 'TIERS', 'MIXTE', TRUE, FALSE, FALSE, FALSE, TRUE),
  (62, 1, 60, '476', 'Charges constatées d''avance', '4', 'TIERS', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (63, 1, 60, '477', 'Produits constatés d''avance', '4', 'TIERS', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (64, 1, NULL, '5', 'Comptes de trésorerie', '5', 'TRESORERIE', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (65, 1, 64, '52', 'Banques', '5', 'TRESORERIE', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (66, 1, 65, '5211', 'Banque — compte principal', '5', 'TRESORERIE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (67, 1, 65, '5212', 'Banque — compte projets', '5', 'TRESORERIE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (68, 1, 64, '57', 'Caisse', '5', 'TRESORERIE', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (69, 1, 68, '571', 'Caisse principale', '5', 'TRESORERIE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (70, 1, 64, '58', 'Virements internes', '5', 'TRESORERIE', 'MIXTE', FALSE, FALSE, FALSE, FALSE, TRUE),
  (71, 1, 70, '585', 'Virements de fonds', '5', 'TRESORERIE', 'MIXTE', TRUE, FALSE, FALSE, FALSE, TRUE),
  (72, 1, NULL, '6', 'Comptes de charges', '6', 'CHARGE', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (73, 1, 72, '60', 'Achats et variations de stocks', '6', 'CHARGE', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (74, 1, 73, '601', 'Achats de marchandises', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (75, 1, 73, '6031', 'Variation des stocks', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (76, 1, 73, '604', 'Achats stockés de matières et fournitures', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (77, 1, 73, '6051', 'Eau', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (78, 1, 73, '6052', 'Électricité', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (79, 1, 73, '6053', 'Carburants et lubrifiants', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (80, 1, 73, '6055', 'Fournitures de bureau', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (81, 1, 72, '61', 'Transports', '6', 'CHARGE', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (82, 1, 81, '614', 'Transport du personnel', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (83, 1, 81, '618', 'Missions et déplacements', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (84, 1, 72, '62', 'Services extérieurs A', '6', 'CHARGE', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (85, 1, 84, '622', 'Locations et charges locatives', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (86, 1, 84, '624', 'Entretien, réparations et maintenance', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (87, 1, 84, '625', 'Primes d''assurance', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (88, 1, 84, '626', 'Études, recherches et documentation', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (89, 1, 84, '628', 'Frais de télécommunications', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (90, 1, 72, '63', 'Services extérieurs B', '6', 'CHARGE', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (91, 1, 90, '631', 'Frais bancaires', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (92, 1, 90, '632', 'Honoraires et rémunérations d''intermédiaires', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (93, 1, 90, '633', 'Frais de formation du personnel', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (94, 1, 90, '638', 'Autres charges externes', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (95, 1, 72, '64', 'Impôts et taxes', '6', 'CHARGE', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (96, 1, 95, '641', 'Impôts et taxes directs', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (97, 1, 72, '65', 'Autres charges', '6', 'CHARGE', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (98, 1, 97, '658', 'Charges diverses', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (99, 1, 98, '6588', 'Charges diverses — écarts d''arrondi et de caisse', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (100, 1, 72, '66', 'Charges de personnel', '6', 'CHARGE', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (101, 1, 100, '661', 'Rémunérations directes versées au personnel', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (102, 1, 100, '663', 'Indemnités forfaitaires et avantages', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (103, 1, 100, '664', 'Charges sociales patronales (INSS)', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (104, 1, 100, '668', 'Autres charges sociales', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (105, 1, 72, '67', 'Frais financiers', '6', 'CHARGE', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (106, 1, 105, '671', 'Intérêts des emprunts', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (107, 1, 105, '676', 'Pertes de change', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (108, 1, 72, '68', 'Dotations aux amortissements', '6', 'CHARGE', 'DEBITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (109, 1, 108, '681', 'Dotations aux amortissements d''exploitation', '6', 'CHARGE', 'DEBITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (110, 1, NULL, '7', 'Comptes de produits', '7', 'PRODUIT', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (111, 1, 110, '70', 'Ventes et prestations', '7', 'PRODUIT', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (112, 1, 111, '701', 'Ventes de marchandises', '7', 'PRODUIT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (113, 1, 111, '706', 'Prestations de services', '7', 'PRODUIT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (114, 1, 111, '707', 'Produits des activités annexes', '7', 'PRODUIT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (115, 1, 110, '71', 'Subventions d''exploitation', '7', 'PRODUIT', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (116, 1, 115, '711', 'Subventions d''exploitation reçues des bailleurs', '7', 'PRODUIT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (117, 1, 115, '712', 'Subventions de l''État', '7', 'PRODUIT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (118, 1, 110, '75', 'Autres produits', '7', 'PRODUIT', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (119, 1, 118, '754', 'Cotisations et contributions reçues', '7', 'PRODUIT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (120, 1, 118, '758', 'Produits divers', '7', 'PRODUIT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (121, 1, 120, '7588', 'Produits divers — écarts d''arrondi et de caisse', '7', 'PRODUIT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (122, 1, 110, '77', 'Revenus financiers', '7', 'PRODUIT', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (123, 1, 122, '771', 'Intérêts reçus', '7', 'PRODUIT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (124, 1, 122, '776', 'Gains de change', '7', 'PRODUIT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (125, 1, 110, '78', 'Reprises', '7', 'PRODUIT', 'CREDITEUR', FALSE, FALSE, FALSE, FALSE, TRUE),
  (126, 1, 125, '781', 'Reprises de provisions', '7', 'PRODUIT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE),
  (127, 1, 110, '799', 'Quote-part des subventions d''investissement virée au résultat', '7', 'PRODUIT', 'CREDITEUR', TRUE, FALSE, FALSE, FALSE, TRUE);

INSERT INTO `journaux_comptables` (`id`, `entite_id`, `code`, `libelle`, `type_journal`, `compte_contrepartie_id`, `est_automatique`, `est_actif`) VALUES
  (1, 1, 'ACH', 'Journal des achats', 'ACHAT', NULL, FALSE, TRUE),
  (2, 1, 'VTE', 'Journal des ventes et recettes', 'VENTE', NULL, FALSE, TRUE),
  (3, 1, 'BQ1', 'Banque — compte principal', 'BANQUE', 66, FALSE, TRUE),
  (4, 1, 'CAI', 'Caisse principale', 'CAISSE', 69, FALSE, TRUE),
  (5, 1, 'OD', 'Opérations diverses', 'OD', NULL, FALSE, TRUE),
  (6, 1, 'PAI', 'Journal de paie', 'PAIE', NULL, TRUE, TRUE),
  (7, 1, 'AN', 'À-nouveaux', 'A_NOUVEAU', NULL, TRUE, TRUE),
  (8, 1, 'IMM', 'Immobilisations et amortissements', 'IMMOBILISATION', NULL, TRUE, TRUE),
  (9, 1, 'STK', 'Stocks', 'STOCK', NULL, TRUE, TRUE),
  (10, 1, 'BQ2', 'Banque — compte projets', 'BANQUE', 67, FALSE, TRUE);

INSERT INTO `exercices_budgetaires` (`id`, `entite_id`, `code`, `libelle`, `date_debut`, `date_fin`, `statut`, `actif`, `created_by`) VALUES
  (1, 1, 'EB2026', 'Exercice budgétaire 2026', '2026-01-01', '2026-12-31', 'OUVERT', TRUE, 1);

INSERT INTO `exercices_comptables` (`id`, `entite_id`, `exercice_budgetaire_id`, `plan_comptable_id`, `code`, `libelle`, `date_debut`, `date_fin`, `statut`, `created_by`) VALUES
  (1, 1, 1, 1, 'EC2026', 'Exercice comptable 2026', '2026-01-01', '2026-12-31', 'OUVERT', 1);

INSERT INTO `periodes_comptables` (`id`, `exercice_comptable_id`, `numero`, `libelle`, `date_debut`, `date_fin`, `statut`) VALUES
  (1, 1, 1, 'Janvier 2026', '2026-01-01', '2026-01-31', 'OUVERTE'),
  (2, 1, 2, 'Février 2026', '2026-02-01', '2026-02-28', 'OUVERTE'),
  (3, 1, 3, 'Mars 2026', '2026-03-01', '2026-03-31', 'OUVERTE'),
  (4, 1, 4, 'Avril 2026', '2026-04-01', '2026-04-30', 'OUVERTE'),
  (5, 1, 5, 'Mai 2026', '2026-05-01', '2026-05-31', 'OUVERTE'),
  (6, 1, 6, 'Juin 2026', '2026-06-01', '2026-06-30', 'OUVERTE'),
  (7, 1, 7, 'Juillet 2026', '2026-07-01', '2026-07-31', 'OUVERTE'),
  (8, 1, 8, 'Août 2026', '2026-08-01', '2026-08-31', 'OUVERTE'),
  (9, 1, 9, 'Septembre 2026', '2026-09-01', '2026-09-30', 'OUVERTE'),
  (10, 1, 10, 'Octobre 2026', '2026-10-01', '2026-10-31', 'OUVERTE'),
  (11, 1, 11, 'Novembre 2026', '2026-11-01', '2026-11-30', 'OUVERTE'),
  (12, 1, 12, 'Décembre 2026', '2026-12-01', '2026-12-31', 'OUVERTE');

INSERT INTO `periodes_budgetaires` (`id`, `exercice_budgetaire_id`, `numero`, `libelle`, `date_debut`, `date_fin`, `statut`) VALUES
  (1, 1, 1, 'Janvier 2026', '2026-01-01', '2026-01-31', 'OUVERTE'),
  (2, 1, 2, 'Février 2026', '2026-02-01', '2026-02-28', 'OUVERTE'),
  (3, 1, 3, 'Mars 2026', '2026-03-01', '2026-03-31', 'OUVERTE'),
  (4, 1, 4, 'Avril 2026', '2026-04-01', '2026-04-30', 'OUVERTE'),
  (5, 1, 5, 'Mai 2026', '2026-05-01', '2026-05-31', 'OUVERTE'),
  (6, 1, 6, 'Juin 2026', '2026-06-01', '2026-06-30', 'OUVERTE'),
  (7, 1, 7, 'Juillet 2026', '2026-07-01', '2026-07-31', 'OUVERTE'),
  (8, 1, 8, 'Août 2026', '2026-08-01', '2026-08-31', 'OUVERTE'),
  (9, 1, 9, 'Septembre 2026', '2026-09-01', '2026-09-30', 'OUVERTE'),
  (10, 1, 10, 'Octobre 2026', '2026-10-01', '2026-10-31', 'OUVERTE'),
  (11, 1, 11, 'Novembre 2026', '2026-11-01', '2026-11-30', 'OUVERTE'),
  (12, 1, 12, 'Décembre 2026', '2026-12-01', '2026-12-31', 'OUVERTE');

INSERT INTO `preferences_utilisateurs` (`utilisateur_id`, `entite_id`, `exercice_budgetaire_id`, `exercice_comptable_id`) VALUES
  (1, 1, 1, 1);

INSERT INTO `modes_paiement` (`code`, `libelle`, `exige_reference`, `statut`) VALUES
  ('ESPECES', 'Espèces', FALSE, 'ACTIF'),
  ('VIREMENT', 'Virement bancaire', TRUE, 'ACTIF'),
  ('CHEQUE', 'Chèque', TRUE, 'ACTIF'),
  ('MOBILE_MONEY', 'Mobile money (Lumicash, Ecocash…)', TRUE, 'ACTIF'),
  ('COMPENSATION', 'Compensation', FALSE, 'ACTIF');

INSERT INTO `banques` (`code`, `nom`, `pays`, `swift_bic`, `statut`) VALUES
  ('BRB', 'Banque de la République du Burundi', 'Burundi', 'BRBUBIBI', 'ACTIF'),
  ('BCB', 'Banque de Crédit de Bujumbura', 'Burundi', 'BCBIBIBI', 'ACTIF'),
  ('BANCOBU', 'Banque Commerciale du Burundi', 'Burundi', 'BCOBBIBI', 'ACTIF'),
  ('IBB', 'Interbank Burundi', 'Burundi', 'IBBUBIBI', 'ACTIF'),
  ('KCB', 'KCB Bank Burundi', 'Burundi', 'KCBLBIBI', 'ACTIF'),
  ('CRDB', 'CRDB Bank Burundi', 'Burundi', 'CORUBIBI', 'ACTIF'),
  ('ECOBANK', 'Ecobank Burundi', 'Burundi', 'ECOCBIBI', 'ACTIF'),
  ('FINBANK', 'FinBank', 'Burundi', NULL, 'ACTIF');

INSERT INTO `categories_taxes` (`id`, `code`, `libelle`, `statut`) VALUES
  (1, 'TVA', 'Taxe sur la valeur ajoutée', 'ACTIF'),
  (2, 'RAS', 'Retenues à la source', 'ACTIF');

INSERT INTO `taxes` (`categorie_taxe_id`, `code`, `libelle`, `taux`, `base_calcul`, `date_debut`, `est_inclusif`, `statut`) VALUES
  (1, 'TVA18', 'TVA taux normal 18 % (à valider)', 18, 'HT', '2026-01-01', FALSE, 'ACTIF'),
  (1, 'TVA10', 'TVA taux réduit 10 % (à valider)', 10, 'HT', '2026-01-01', FALSE, 'ACTIF'),
  (1, 'TVA0', 'Exonéré', 0, 'HT', '2026-01-01', FALSE, 'ACTIF'),
  (2, 'RAS3', 'Retenue à la source 3 % (à valider)', 3, 'HT', '2026-01-01', FALSE, 'ACTIF');

INSERT INTO `unites_mesure` (`code`, `libelle`, `symbole`, `type_unite`, `statut`) VALUES
  ('U', 'Unité', 'u', 'QUANTITE', 'ACTIF'),
  ('KG', 'Kilogramme', 'kg', 'POIDS', 'ACTIF'),
  ('L', 'Litre', 'l', 'VOLUME', 'ACTIF'),
  ('M', 'Mètre', 'm', 'LONGUEUR', 'ACTIF'),
  ('RAME', 'Rame', 'rame', 'QUANTITE', 'ACTIF'),
  ('CART', 'Carton', 'ctn', 'QUANTITE', 'ACTIF'),
  ('JOUR', 'Jour', 'j', 'TEMPS', 'ACTIF'),
  ('H', 'Heure', 'h', 'TEMPS', 'ACTIF'),
  ('FORF', 'Forfait', 'forf', 'QUANTITE', 'ACTIF');

INSERT INTO `categories_immobilisations` (`code`, `libelle`, `duree_amortissement_mois`, `methode_amortissement`, `compte_immobilisation_id`, `compte_amortissement_id`, `compte_charge_id`, `statut`) VALUES
  ('LOG', 'Logiciels', 36, 'LINEAIRE', 17, 29, 109, 'ACTIF'),
  ('BAT', 'Bâtiments', 240, 'LINEAIRE', 21, 30, 109, 'ACTIF'),
  ('MOB', 'Mobilier de bureau', 120, 'LINEAIRE', 26, 32, 109, 'ACTIF'),
  ('INFO', 'Matériel informatique', 36, 'LINEAIRE', 25, 32, 109, 'ACTIF'),
  ('BUR', 'Matériel de bureau', 60, 'LINEAIRE', 24, 32, 109, 'ACTIF'),
  ('VEH', 'Matériel de transport', 60, 'LINEAIRE', 27, 33, 109, 'ACTIF'),
  ('OUT', 'Matériel et outillage', 60, 'LINEAIRE', 23, 31, 109, 'ACTIF');

INSERT INTO `categories_articles` (`code`, `libelle`, `statut`) VALUES
  ('FOURN', 'Fournitures de bureau', 'ACTIF'),
  ('CONSO', 'Consommables informatiques', 'ACTIF'),
  ('CARB', 'Carburants et lubrifiants', 'ACTIF'),
  ('ENTR', 'Produits d''entretien', 'ACTIF');

INSERT INTO `parametres_systeme` (`entite_id`, `code`, `libelle`, `valeur`, `type_valeur`, `modifiable`) VALUES
  (NULL, 'COMPTE_FOURNISSEUR', 'Compte collectif fournisseurs', '401', 'TEXTE', TRUE),
  (NULL, 'COMPTE_CLIENT', 'Compte collectif clients', '411', 'TEXTE', TRUE),
  (NULL, 'COMPTE_PERSONNEL_DU', 'Personnel, rémunérations dues', '422', 'TEXTE', TRUE),
  (NULL, 'COMPTE_PERSONNEL_AVANCE', 'Personnel, avances', '421', 'TEXTE', TRUE),
  (NULL, 'COMPTE_INSS', 'Organisme social INSS', '431', 'TEXTE', TRUE),
  (NULL, 'COMPTE_IPR', 'IPR retenu', '4471', 'TEXTE', TRUE),
  (NULL, 'COMPTE_RAS_FOURNISSEUR', 'Retenue à la source fournisseurs', '4472', 'TEXTE', TRUE),
  (NULL, 'COMPTE_SALAIRES', 'Rémunérations du personnel', '661', 'TEXTE', TRUE),
  (NULL, 'COMPTE_INDEMNITES', 'Indemnités et avantages', '663', 'TEXTE', TRUE),
  (NULL, 'COMPTE_CHARGES_SOCIALES', 'Charges sociales patronales', '664', 'TEXTE', TRUE),
  (NULL, 'COMPTE_TVA_COLLECTEE', 'TVA facturée', '4431', 'TEXTE', TRUE),
  (NULL, 'COMPTE_TVA_DEDUCTIBLE', 'TVA récupérable', '4451', 'TEXTE', TRUE),
  (NULL, 'COMPTE_RESULTAT_BENEFICE', 'Résultat bénéficiaire', '121', 'TEXTE', TRUE),
  (NULL, 'COMPTE_RESULTAT_PERTE', 'Résultat déficitaire', '129', 'TEXTE', TRUE),
  (NULL, 'COMPTE_RAN_CREDITEUR', 'Report à nouveau créditeur', '110', 'TEXTE', TRUE),
  (NULL, 'COMPTE_RAN_DEBITEUR', 'Report à nouveau débiteur', '119', 'TEXTE', TRUE),
  (NULL, 'COMPTE_ECART_CHARGE', 'Écarts d''arrondi / caisse (charge)', '6588', 'TEXTE', TRUE),
  (NULL, 'COMPTE_ECART_PRODUIT', 'Écarts d''arrondi / caisse (produit)', '7588', 'TEXTE', TRUE),
  (NULL, 'COMPTE_DOTATION_AMORTISSEMENT', 'Dotations aux amortissements', '681', 'TEXTE', TRUE),
  (NULL, 'COMPTE_ATTENTE', 'Compte d''attente', '4711', 'TEXTE', TRUE),
  (NULL, 'COMPTE_VARIATION_STOCK', 'Variation des stocks', '6031', 'TEXTE', TRUE),
  (NULL, 'COMPTE_STOCK_DEFAUT', 'Stock de fournitures', '33', 'TEXTE', TRUE),
  (NULL, 'COMPTE_CHARGE_DEFAUT', 'Charge par défaut', '638', 'TEXTE', TRUE),
  (NULL, 'COMPTE_PRODUIT_DEFAUT', 'Produit par défaut', '706', 'TEXTE', TRUE),
  (NULL, 'COMPTE_FRAIS_BANCAIRES', 'Frais bancaires', '631', 'TEXTE', TRUE),
  (NULL, 'COMPTE_VIREMENT_INTERNE', 'Virements de fonds', '585', 'TEXTE', TRUE),
  (NULL, 'COMPTE_BAILLEUR', 'Bailleurs, subventions à recevoir', '4581', 'TEXTE', TRUE),
  (NULL, 'COMPTE_SUBVENTION', 'Subventions d''exploitation', '711', 'TEXTE', TRUE),
  (NULL, 'JOURNAL_ACHAT', 'Journal des achats', 'ACH', 'TEXTE', TRUE),
  (NULL, 'JOURNAL_VENTE', 'Journal des ventes', 'VTE', 'TEXTE', TRUE),
  (NULL, 'JOURNAL_PAIE', 'Journal de paie', 'PAI', 'TEXTE', TRUE),
  (NULL, 'JOURNAL_OD', 'Journal des OD', 'OD', 'TEXTE', TRUE),
  (NULL, 'JOURNAL_AN', 'Journal des à-nouveaux', 'AN', 'TEXTE', TRUE),
  (NULL, 'JOURNAL_IMMOBILISATION', 'Journal immobilisations', 'IMM', 'TEXTE', TRUE),
  (NULL, 'JOURNAL_STOCK', 'Journal des stocks', 'STK', 'TEXTE', TRUE),
  (NULL, 'JOURNAL_BANQUE', 'Journal de banque par défaut', 'BQ1', 'TEXTE', TRUE),
  (NULL, 'JOURNAL_CAISSE', 'Journal de caisse par défaut', 'CAI', 'TEXTE', TRUE),
  (NULL, 'COMPTABILISATION_AUTOMATIQUE', 'Les pièces générées par les modules sont comptabilisées directement', 'true', 'BOOLEAN', TRUE),
  (NULL, 'SEPARATION_TACHES_PIECES', 'Le créateur d''une pièce ne peut pas la comptabiliser', 'false', 'BOOLEAN', TRUE),
  (NULL, 'CONTROLE_BUDGETAIRE_BLOQUANT', 'Bloquer un engagement au-delà du crédit disponible', 'true', 'BOOLEAN', TRUE),
  (NULL, 'JOURS_CONGE_ANNUEL', 'Jours de congé annuel acquis par an', '20', 'NOMBRE', TRUE),
  (NULL, 'MOT_DE_PASSE_LONGUEUR_MIN', 'Longueur minimale du mot de passe', '8', 'NOMBRE', TRUE),
  (NULL, 'SESSION_TENTATIVES_MAX', 'Tentatives de connexion avant blocage', '5', 'NOMBRE', TRUE),
  (NULL, 'SESSION_DUREE_BLOCAGE_MIN', 'Durée de blocage du compte (minutes)', '15', 'NOMBRE', TRUE),
  (NULL, 'DEVISE_BASE', 'Devise de base', 'BIF', 'TEXTE', TRUE);

INSERT INTO `numerotations` (`entite_id`, `type_document`, `prefixe`, `dernier_numero`, `longueur_numero`, `actif`) VALUES
  (1, 'engagements_budgetaires', 'ENG-', 0, 5, TRUE),
  (1, 'liquidations_budgetaires', 'LIQ-', 0, 5, TRUE),
  (1, 'ordonnancements_budgetaires', 'ORD-', 0, 5, TRUE),
  (1, 'ordres_paiement', 'OP-', 0, 5, TRUE),
  (1, 'paiements', 'PAY-', 0, 5, TRUE),
  (1, 'demandes_achat', 'DA-', 0, 5, TRUE),
  (1, 'commandes_achat', 'BC-', 0, 5, TRUE),
  (1, 'factures_clients', 'FAC-', 0, 5, TRUE),
  (1, 'bulletins_paie', 'BUL-', 0, 6, TRUE);

INSERT INTO `categories_personnel` (`entite_id`, `code`, `libelle`, `est_actif`) VALUES
  (1, 'PERMANENT', 'Personnel permanent (temps plein)', TRUE),
  (1, 'TEMPS_PARTIEL', 'Temps partiel', TRUE),
  (1, 'CONTRACTUEL', 'Contractuel', TRUE),
  (1, 'JOURNALIER', 'Journalier', TRUE),
  (1, 'STAGIAIRE', 'Stagiaire', TRUE),
  (1, 'OCCASIONNEL', 'Occasionnel', TRUE);

INSERT INTO `types_contrats` (`entite_id`, `code`, `libelle`, `duree_determinable`, `duree_max_mois`, `renouvelable`, `est_actif`) VALUES
  (1, 'CDI', 'Contrat à durée indéterminée', FALSE, NULL, FALSE, TRUE),
  (1, 'CDD', 'Contrat à durée déterminée', TRUE, 24, TRUE, TRUE),
  (1, 'STAGE', 'Convention de stage', TRUE, 12, TRUE, TRUE),
  (1, 'JOURNALIER', 'Contrat journalier', TRUE, 3, TRUE, TRUE),
  (1, 'CONSULTANT', 'Contrat de consultance', TRUE, 12, TRUE, TRUE);

INSERT INTO `types_absences` (`entite_id`, `code`, `libelle`, `justificatif_obligatoire`, `impacte_paie`, `est_remuneree`, `est_actif`) VALUES
  (1, 'MALADIE', 'Maladie', TRUE, FALSE, TRUE, TRUE),
  (1, 'INJUSTIFIEE', 'Absence injustifiée', FALSE, TRUE, FALSE, TRUE),
  (1, 'AUTORISEE', 'Absence autorisée', FALSE, FALSE, TRUE, TRUE),
  (1, 'SANS_SOLDE', 'Congé sans solde', TRUE, TRUE, FALSE, TRUE);

INSERT INTO `organismes_declaratifs` (`id`, `entite_id`, `code`, `nom`, `type_organisme`, `pays`, `est_actif`) VALUES
  (1, 1, 'OBR', 'Office Burundais des Recettes', 'FISCAL', 'Burundi', TRUE),
  (2, 1, 'INSS', 'Institut National de Sécurité Sociale', 'SOCIAL', 'Burundi', TRUE),
  (3, 1, 'MFP', 'Mutuelle de la Fonction Publique', 'SOCIAL', 'Burundi', TRUE);

INSERT INTO `categories_rubriques_paie` (`id`, `entite_id`, `code`, `libelle`, `nature`, `est_actif`) VALUES
  (1, 1, 'GAINS', 'Éléments de rémunération', 'GAIN', TRUE),
  (2, 1, 'RETENUES', 'Retenues salariales', 'RETENUE', TRUE),
  (3, 1, 'COTISATIONS', 'Cotisations sociales', 'COTISATION', TRUE),
  (4, 1, 'INFO', 'Informations', 'INFORMATION', TRUE);

INSERT INTO `modes_calcul_paie` (`id`, `entite_id`, `code`, `libelle`, `type_calcul`, `est_actif`) VALUES
  (1, 1, 'FIXE', 'Montant fixe', 'FIXE', TRUE),
  (2, 1, 'POURCENT', 'Pourcentage d''une base', 'POURCENTAGE', TRUE),
  (3, 1, 'QUANTITE', 'Quantité × taux', 'QUANTITE', TRUE),
  (4, 1, 'BAREME', 'Barème progressif', 'BAREME', TRUE),
  (5, 1, 'HORAIRE', 'Taux horaire', 'TAUX_HORAIRE', TRUE);

INSERT INTO `rubriques_paie` (`entite_id`, `code`, `libelle`, `categorie_rubrique_id`, `mode_calcul_id`, `nature`, `est_imposable`, `est_cotisable`, `entre_dans_brut`, `entre_dans_net`, `est_recurrente`, `ordre_affichage`, `compte_comptable_id`, `est_actif`) VALUES
  (1, 'SAL_BASE', 'Salaire de base', 1, 1, 'GAIN', TRUE, TRUE, TRUE, TRUE, TRUE, 10, 101, TRUE),
  (1, 'IND_LOGEMENT', 'Indemnité de logement', 1, 1, 'GAIN', FALSE, FALSE, TRUE, TRUE, TRUE, 20, 102, TRUE),
  (1, 'IND_TRANSPORT', 'Indemnité de transport', 1, 1, 'GAIN', FALSE, FALSE, TRUE, TRUE, TRUE, 30, 102, TRUE),
  (1, 'IND_FONCTION', 'Indemnité de fonction', 1, 1, 'GAIN', TRUE, TRUE, TRUE, TRUE, TRUE, 40, 102, TRUE),
  (1, 'IND_COMMUNICATION', 'Indemnité de communication', 1, 1, 'GAIN', TRUE, FALSE, TRUE, TRUE, TRUE, 45, 102, TRUE),
  (1, 'PRIME_RENDEMENT', 'Prime de rendement', 1, 1, 'GAIN', TRUE, TRUE, TRUE, TRUE, FALSE, 50, 101, TRUE),
  (1, 'PRIME_ANCIENNETE', 'Prime d''ancienneté', 1, 2, 'GAIN', TRUE, TRUE, TRUE, TRUE, TRUE, 55, 101, TRUE),
  (1, 'HEURES_SUP', 'Heures supplémentaires', 1, 3, 'GAIN', TRUE, TRUE, TRUE, TRUE, FALSE, 60, 101, TRUE),
  (1, 'ALLOC_FAMILIALES', 'Allocations familiales', 1, 1, 'GAIN', FALSE, FALSE, TRUE, TRUE, TRUE, 70, 104, TRUE),
  (1, 'INSS_PENSION_SAL', 'INSS pension (part salariale)', 3, 2, 'RETENUE', FALSE, FALSE, FALSE, TRUE, TRUE, 100, 51, TRUE),
  (1, 'INSS_PENSION_PAT', 'INSS pension (part patronale)', 3, 2, 'COTISATION_PATRONALE', FALSE, FALSE, FALSE, FALSE, TRUE, 110, 103, TRUE),
  (1, 'INSS_RISQUE_PAT', 'INSS risques professionnels (patronal)', 3, 2, 'COTISATION_PATRONALE', FALSE, FALSE, FALSE, FALSE, TRUE, 120, 103, TRUE),
  (1, 'IPR', 'Impôt professionnel sur les rémunérations', 2, 4, 'RETENUE', FALSE, FALSE, FALSE, TRUE, TRUE, 130, 56, TRUE),
  (1, 'AVANCE_SALAIRE', 'Remboursement avance sur salaire', 2, 1, 'RETENUE', FALSE, FALSE, FALSE, TRUE, FALSE, 140, 48, TRUE),
  (1, 'PRET', 'Remboursement prêt', 2, 1, 'RETENUE', FALSE, FALSE, FALSE, TRUE, FALSE, 150, 48, TRUE),
  (1, 'AUTRE_RETENUE', 'Autres retenues', 2, 1, 'RETENUE', FALSE, FALSE, FALSE, TRUE, FALSE, 160, 49, TRUE);

INSERT INTO `taux_cotisations` (`entite_id`, `code`, `libelle`, `organisme_id`, `taux_salarial`, `taux_patronal`, `base_calcul`, `plafond`, `date_debut`, `est_actif`) VALUES
  (1, 'INSS_PENSION', 'INSS — régime des pensions (taux à valider)', 2, 4, 6, 'BRUT_COTISABLE', 450000, '2026-01-01', TRUE),
  (1, 'INSS_RISQUES', 'INSS — risques professionnels (taux à valider)', 2, 0, 3, 'BRUT_COTISABLE', 80000, '2026-01-01', TRUE);

INSERT INTO `baremes_paie` (`id`, `entite_id`, `code`, `libelle`, `description`, `type_bareme`, `devise_id`, `date_debut_application`, `statut`) VALUES
  (1, 1, 'IPR', 'Barème IPR mensuel', 'Barème progressif de l''impôt professionnel sur les rémunérations — tranches à valider avec l''OBR', 'IMPOT', 1, '2026-01-01', 'ACTIF');

INSERT INTO `baremes_paie_lignes` (`bareme_id`, `numero_tranche`, `borne_inferieure`, `borne_superieure`, `taux`, `montant_fixe`, `montant_deduction`) VALUES
  (1, 1, 0, 150000, 0, 0, 0),
  (1, 2, 150000, 300000, 20, 0, 0),
  (1, 3, 300000, NULL, 30, 0, 0);

INSERT INTO `categories_documents` (`entite_id`, `code`, `libelle`, `duree_conservation`, `confidentialite_defaut`, `extension_autorisees`, `taille_maximale_octets`, `est_active`) VALUES
  (1, 'PIECE_JUST', 'Pièce justificative comptable', 120, 'INTERNE', 'pdf,jpg,jpeg,png', 10485760, TRUE),
  (1, 'FACTURE', 'Facture', 120, 'INTERNE', 'pdf,jpg,jpeg,png', 10485760, TRUE),
  (1, 'CONTRAT', 'Contrat', 120, 'CONFIDENTIEL', 'pdf,docx', 10485760, TRUE),
  (1, 'RH', 'Document RH', 600, 'CONFIDENTIEL', 'pdf,jpg,png,docx', 10485760, TRUE),
  (1, 'RELEVE', 'Relevé bancaire', 120, 'CONFIDENTIEL', 'pdf,csv,xlsx', 10485760, TRUE),
  (1, 'AUTRE', 'Autre document', 60, 'INTERNE', NULL, 20971520, TRUE);

INSERT INTO `methodes_valorisation` (`code`, `libelle`, `methode`, `est_methode_par_defaut`, `est_active`) VALUES
  ('CUMP', 'Coût unitaire moyen pondéré', 'CUMP', TRUE, TRUE),
  ('FIFO', 'Premier entré, premier sorti', 'FIFO', FALSE, TRUE);

INSERT INTO `axes_analytiques` (`entite_id`, `code`, `libelle`, `type_axe`, `niveau`, `est_actif`) VALUES
  (1, 'ACTIVITE', 'Activités', 'ACTIVITE', 1, TRUE),
  (1, 'SITE', 'Sites géographiques', 'GEOGRAPHIQUE', 1, TRUE);

INSERT INTO `workflows` (`id`, `entite_id`, `code`, `libelle`, `module_concerne`, `type_objet`, `est_actif`, `cree_par`) VALUES
  (1, 1, 'WF_PIECE', 'Validation des pièces comptables', 'comptabilite', 'pieces_comptables', TRUE, 1),
  (2, 1, 'WF_ENGAGEMENT', 'Validation des engagements', 'budget', 'engagements_budgetaires', TRUE, 1),
  (3, 1, 'WF_CONGE', 'Demande de congé', 'rh', 'demandes_conges', TRUE, 1),
  (4, 1, 'WF_ACHAT', 'Demande d''achat', 'achats', 'demandes_achat', TRUE, 1),
  (5, 1, 'WF_PAIE', 'Validation de la paie', 'paie', 'lots_paie', TRUE, 1);

INSERT INTO `workflow_etapes` (`id`, `workflow_id`, `code`, `libelle`, `ordre`, `type_etape`, `mode_traitement`, `delai_heures`, `est_obligatoire`) VALUES
  (1, 1, 'SAISIE', 'Saisie', 1, 'SAISIE', 'SEQUENTIEL', 48, TRUE),
  (2, 1, 'CONTROLE', 'Contrôle comptable', 2, 'VALIDATION', 'SEQUENTIEL', 48, TRUE),
  (3, 1, 'APPROBATION', 'Approbation', 3, 'APPROBATION', 'SEQUENTIEL', 48, TRUE),
  (4, 2, 'DEMANDE', 'Demande', 1, 'SAISIE', 'SEQUENTIEL', 48, TRUE),
  (5, 2, 'BUDGET', 'Contrôle budgétaire', 2, 'VALIDATION', 'SEQUENTIEL', 48, TRUE),
  (6, 2, 'ORDONNATEUR', 'Ordonnateur', 3, 'APPROBATION', 'SEQUENTIEL', 48, TRUE),
  (7, 3, 'DEMANDE', 'Employé', 1, 'SAISIE', 'SEQUENTIEL', 48, TRUE),
  (8, 3, 'RH', 'Ressources humaines', 2, 'APPROBATION', 'SEQUENTIEL', 48, TRUE),
  (9, 4, 'DEMANDE', 'Demandeur', 1, 'SAISIE', 'SEQUENTIEL', 48, TRUE),
  (10, 4, 'BUDGET', 'Budget', 2, 'VALIDATION', 'SEQUENTIEL', 48, TRUE),
  (11, 4, 'APPROBATION', 'Direction', 3, 'APPROBATION', 'SEQUENTIEL', 48, TRUE),
  (12, 5, 'PREPARATION', 'Préparation RH', 1, 'SAISIE', 'SEQUENTIEL', 48, TRUE),
  (13, 5, 'CONTROLE', 'Contrôle finances', 2, 'VALIDATION', 'SEQUENTIEL', 48, TRUE),
  (14, 5, 'APPROBATION', 'Approbation', 3, 'APPROBATION', 'SEQUENTIEL', 48, TRUE);

INSERT INTO `workflow_affectations` (`workflow_etape_id`, `role_id`, `type_affectation`) VALUES
  (1, 5, 'ROLE'),
  (2, 4, 'ROLE'),
  (3, 3, 'ROLE'),
  (4, 14, 'ROLE'),
  (5, 6, 'ROLE'),
  (6, 3, 'ROLE'),
  (7, 14, 'ROLE'),
  (8, 8, 'ROLE'),
  (9, 14, 'ROLE'),
  (10, 6, 'ROLE'),
  (11, 3, 'ROLE'),
  (12, 9, 'ROLE'),
  (13, 4, 'ROLE'),
  (14, 3, 'ROLE');

INSERT INTO `regles_alertes` (`entite_id`, `code`, `nom`, `description`, `module`, `type_declencheur`, `seuil_valeur`, `unite_seuil`, `frequence_verification`, `niveau_gravite`, `message_modele`, `est_active`, `cree_par`) VALUES
  (1, 'BUDGET_SEUIL', 'Seuil d''exécution budgétaire', 'Ligne budgétaire engagée au-delà du seuil', 'budget', 'SEUIL', 90, '%', 'QUOTIDIENNE', 'ELEVE', 'La ligne {code} est engagée à {taux} %', TRUE, 1),
  (1, 'CONTRAT_ECHEANCE', 'Contrat arrivant à échéance', 'Contrats de travail expirant sous 30 jours', 'rh', 'ECHEANCE', 30, 'jours', 'QUOTIDIENNE', 'MOYEN', 'Le contrat {numero} expire le {date}', TRUE, 1),
  (1, 'STOCK_SEUIL', 'Stock sous le seuil minimum', 'Article en dessous du seuil d''alerte', 'stocks', 'SEUIL', 0, 'qte', 'QUOTIDIENNE', 'MOYEN', 'Stock bas : {article}', TRUE, 1),
  (1, 'AVANCE_ECHEANCE', 'Avance non justifiée', 'Avance dont la date de justification est dépassée', 'tresorerie', 'ECHEANCE', 0, 'jours', 'QUOTIDIENNE', 'ELEVE', 'Avance {numero} non justifiée', TRUE, 1),
  (1, 'ERREURS_APPLICATIVES', 'Erreurs applicatives', 'Plus de N erreurs ERROR/FATAL sur une heure', 'journalisation', 'SEUIL', 20, 'erreurs/h', 'HORAIRE', 'CRITIQUE', '{n} erreurs applicatives sur la dernière heure', TRUE, 1);
