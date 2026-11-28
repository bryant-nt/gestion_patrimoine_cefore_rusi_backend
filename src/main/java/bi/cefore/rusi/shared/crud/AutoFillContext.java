package bi.cefore.rusi.shared.crud;

/**
 * Valeurs de contexte utilisées pour compléter automatiquement un enregistrement
 * (entité courante, exercice sélectionné, utilisateur connecté, numérotation).
 */
public interface AutoFillContext {

    Long entiteId();

    Long exerciceComptableId();

    Long exerciceBudgetaireId();

    Long utilisateurId();

    String prochainNumero(String typeDocument);
}
