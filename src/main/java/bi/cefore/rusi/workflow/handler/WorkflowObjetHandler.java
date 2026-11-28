package bi.cefore.rusi.workflow.handler;

/**
 * Action métier déclenchée à la fin d'un circuit de validation pour un type d'objet (table).
 */
public interface WorkflowObjetHandler {

    String table();

    void approuver(Long id);

    void rejeter(Long id, String motif);
}
