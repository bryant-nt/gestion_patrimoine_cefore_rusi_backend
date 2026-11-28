// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.InvestissementRequest;
import bi.cefore.rusi.previsions.dto.response.InvestissementResponse;
import bi.cefore.rusi.previsions.entity.Investissement;
import bi.cefore.rusi.previsions.mapper.InvestissementMapper;
import bi.cefore.rusi.previsions.repository.InvestissementRepository;
import bi.cefore.rusi.previsions.service.InvestissementService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de investissements (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class InvestissementServiceImpl extends AbstractCrudService<Investissement, InvestissementRequest, InvestissementResponse> implements InvestissementService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("investissements", "previsions", "INVESTISSEMENTS")
            .entite("entiteId")
            .search("code", "libelle", "statut")
            .field("entiteId", FieldType.LONG)
            .field("projetPrevisionId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("categorieCoutId", FieldType.LONG)
            .field("quantite", FieldType.DECIMAL)
            .field("coutUnitaire", FieldType.DECIMAL)
            .field("coutTotal", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("dateAcquisitionPrevue", FieldType.DATE)
            .field("dureeUtilisation", FieldType.INTEGER)
            .field("valeurResiduelle", FieldType.DECIMAL)
            .field("responsableId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public InvestissementServiceImpl(InvestissementRepository repository, InvestissementMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
