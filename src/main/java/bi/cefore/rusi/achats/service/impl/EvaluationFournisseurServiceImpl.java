// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.service.impl;

import bi.cefore.rusi.achats.dto.request.EvaluationFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.EvaluationFournisseurResponse;
import bi.cefore.rusi.achats.entity.EvaluationFournisseur;
import bi.cefore.rusi.achats.mapper.EvaluationFournisseurMapper;
import bi.cefore.rusi.achats.repository.EvaluationFournisseurRepository;
import bi.cefore.rusi.achats.service.EvaluationFournisseurService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de évaluations fournisseurs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class EvaluationFournisseurServiceImpl extends AbstractCrudService<EvaluationFournisseur, EvaluationFournisseurRequest, EvaluationFournisseurResponse> implements EvaluationFournisseurService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("evaluations_fournisseurs", "achats", "EVALUATIONS_FOURNISSEURS")
            .entite("entiteId")
            .search("appreciation", "statut")
            .field("entiteId", FieldType.LONG)
            .field("fournisseurId", FieldType.LONG)
            .field("commandeAchatId", FieldType.LONG)
            .field("contratFournisseurId", FieldType.LONG)
            .field("dateEvaluation", FieldType.DATE)
            .field("qualiteProduitsServices", FieldType.DECIMAL)
            .field("respectDelais", FieldType.DECIMAL)
            .field("respectConditions", FieldType.DECIMAL)
            .field("rapportQualitePrix", FieldType.DECIMAL)
            .field("noteGlobale", FieldType.DECIMAL)
            .field("appreciation", FieldType.STRING)
            .field("pointsForts", FieldType.STRING)
            .field("pointsFaibles", FieldType.STRING)
            .field("recommandations", FieldType.STRING)
            .field("evaluePar", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public EvaluationFournisseurServiceImpl(EvaluationFournisseurRepository repository, EvaluationFournisseurMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
