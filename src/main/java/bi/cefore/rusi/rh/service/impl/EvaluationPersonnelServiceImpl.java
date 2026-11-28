// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.EvaluationPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.EvaluationPersonnelResponse;
import bi.cefore.rusi.rh.entity.EvaluationPersonnel;
import bi.cefore.rusi.rh.mapper.EvaluationPersonnelMapper;
import bi.cefore.rusi.rh.repository.EvaluationPersonnelRepository;
import bi.cefore.rusi.rh.service.EvaluationPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de évaluations personnel (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class EvaluationPersonnelServiceImpl extends AbstractCrudService<EvaluationPersonnel, EvaluationPersonnelRequest, EvaluationPersonnelResponse> implements EvaluationPersonnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("evaluations_personnel", "rh", "EVALUATIONS_PERSONNEL")
            .entite("entiteId")
            .search("statut")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("evaluateurId", FieldType.LONG)
            .field("periodeDebut", FieldType.DATE)
            .field("periodeFin", FieldType.DATE)
            .field("dateEvaluation", FieldType.DATE)
            .field("noteGlobale", FieldType.DECIMAL)
            .field("objectifsAtteints", FieldType.STRING)
            .field("pointsForts", FieldType.STRING)
            .field("pointsAmelioration", FieldType.STRING)
            .field("recommandations", FieldType.STRING)
            .field("commentaireEmploye", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .statutsVerrouilles("VALIDEE")
            .sensible()
            .build();

    public EvaluationPersonnelServiceImpl(EvaluationPersonnelRepository repository, EvaluationPersonnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
