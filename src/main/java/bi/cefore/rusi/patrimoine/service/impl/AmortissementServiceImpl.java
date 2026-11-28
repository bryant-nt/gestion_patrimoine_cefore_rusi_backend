// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.service.impl;

import bi.cefore.rusi.patrimoine.dto.request.AmortissementRequest;
import bi.cefore.rusi.patrimoine.dto.response.AmortissementResponse;
import bi.cefore.rusi.patrimoine.entity.Amortissement;
import bi.cefore.rusi.patrimoine.mapper.AmortissementMapper;
import bi.cefore.rusi.patrimoine.repository.AmortissementRepository;
import bi.cefore.rusi.patrimoine.service.AmortissementService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de amortissements (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class AmortissementServiceImpl extends AbstractCrudService<Amortissement, AmortissementRequest, AmortissementResponse> implements AmortissementService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("amortissements", "patrimoine", "AMORTISSEMENTS")
            .entite("entiteId")
            .search("statut")
            .field("entiteId", FieldType.LONG)
            .field("immobilisationId", FieldType.LONG)
            .field("planAmortissementId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("periodeComptableId", FieldType.LONG)
            .field("dateAmortissement", FieldType.DATE)
            .field("dateDebutPeriode", FieldType.DATE)
            .field("dateFinPeriode", FieldType.DATE)
            .field("baseAmortissable", FieldType.DECIMAL)
            .field("montantPeriode", FieldType.DECIMAL)
            .field("cumulAmortissements", FieldType.DECIMAL)
            .field("valeurComptableNette", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("pieceComptableId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("calculePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .field("observation", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public AmortissementServiceImpl(AmortissementRepository repository, AmortissementMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
