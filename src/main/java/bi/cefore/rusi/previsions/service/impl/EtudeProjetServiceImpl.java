// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.EtudeProjetRequest;
import bi.cefore.rusi.previsions.dto.response.EtudeProjetResponse;
import bi.cefore.rusi.previsions.entity.EtudeProjet;
import bi.cefore.rusi.previsions.mapper.EtudeProjetMapper;
import bi.cefore.rusi.previsions.repository.EtudeProjetRepository;
import bi.cefore.rusi.previsions.service.EtudeProjetService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de études projets (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class EtudeProjetServiceImpl extends AbstractCrudService<EtudeProjet, EtudeProjetRequest, EtudeProjetResponse> implements EtudeProjetService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("etudes_projets", "previsions", "ETUDES_PROJETS")
            .entite("entiteId")
            .search("referenceEtude", "titre", "typeEtude", "organismeRealisation", "statut")
            .field("entiteId", FieldType.LONG)
            .field("projetPrevisionId", FieldType.LONG)
            .field("referenceEtude", FieldType.STRING)
            .field("titre", FieldType.STRING)
            .field("typeEtude", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("organismeRealisation", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("coutEtude", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("conclusion", FieldType.STRING)
            .field("recommandations", FieldType.STRING)
            .field("documentId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("creePar", FieldType.LONG)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public EtudeProjetServiceImpl(EtudeProjetRepository repository, EtudeProjetMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
