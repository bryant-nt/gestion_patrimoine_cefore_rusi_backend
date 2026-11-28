// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.service.impl;

import bi.cefore.rusi.achats.dto.request.ConsultationFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.ConsultationFournisseurResponse;
import bi.cefore.rusi.achats.entity.ConsultationFournisseur;
import bi.cefore.rusi.achats.mapper.ConsultationFournisseurMapper;
import bi.cefore.rusi.achats.repository.ConsultationFournisseurRepository;
import bi.cefore.rusi.achats.service.ConsultationFournisseurService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de consultations fournisseurs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ConsultationFournisseurServiceImpl extends AbstractCrudService<ConsultationFournisseur, ConsultationFournisseurRequest, ConsultationFournisseurResponse> implements ConsultationFournisseurService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("consultations_fournisseurs", "achats", "CONSULTATIONS_FOURNISSEURS")
            .entite("entiteId")
            .search("numeroConsultation", "objet", "modeConsultation", "statut")
            .field("entiteId", FieldType.LONG)
            .field("demandeAchatId", FieldType.LONG)
            .field("numeroConsultation", FieldType.STRING)
            .field("objet", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("dateLancement", FieldType.DATE)
            .field("dateLimiteReponse", FieldType.DATETIME)
            .field("modeConsultation", FieldType.STRING)
            .field("criteresEvaluation", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("responsableId", FieldType.LONG)
            .field("dateCloture", FieldType.DATETIME)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ConsultationFournisseurServiceImpl(ConsultationFournisseurRepository repository, ConsultationFournisseurMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
