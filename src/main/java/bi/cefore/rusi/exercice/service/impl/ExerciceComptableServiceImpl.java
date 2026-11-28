// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.service.impl;

import bi.cefore.rusi.exercice.dto.request.ExerciceComptableRequest;
import bi.cefore.rusi.exercice.dto.response.ExerciceComptableResponse;
import bi.cefore.rusi.exercice.entity.ExerciceComptable;
import bi.cefore.rusi.exercice.mapper.ExerciceComptableMapper;
import bi.cefore.rusi.exercice.repository.ExerciceComptableRepository;
import bi.cefore.rusi.exercice.service.ExerciceComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de exercices comptables (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ExerciceComptableServiceImpl extends AbstractCrudService<ExerciceComptable, ExerciceComptableRequest, ExerciceComptableResponse> implements ExerciceComptableService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("exercices_comptables", "exercice", "EXERCICES_COMPTABLES")
            .entite("entiteId")
            .search("code", "libelle", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .field("planComptableId", FieldType.LONG)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ExerciceComptableServiceImpl(ExerciceComptableRepository repository, ExerciceComptableMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
