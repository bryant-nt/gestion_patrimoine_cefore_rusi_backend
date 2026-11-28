// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.service.impl;

import bi.cefore.rusi.tresorerie.dto.request.OuvertureCaisseRequest;
import bi.cefore.rusi.tresorerie.dto.response.OuvertureCaisseResponse;
import bi.cefore.rusi.tresorerie.entity.OuvertureCaisse;
import bi.cefore.rusi.tresorerie.mapper.OuvertureCaisseMapper;
import bi.cefore.rusi.tresorerie.repository.OuvertureCaisseRepository;
import bi.cefore.rusi.tresorerie.service.OuvertureCaisseService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de ouvertures caisses (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class OuvertureCaisseServiceImpl extends AbstractCrudService<OuvertureCaisse, OuvertureCaisseRequest, OuvertureCaisseResponse> implements OuvertureCaisseService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("ouvertures_caisses", "tresorerie", "OUVERTURES_CAISSES")
            .entite("entiteId")
            .search("statut")
            .field("entiteId", FieldType.LONG)
            .field("caisseId", FieldType.LONG)
            .field("dateOuverture", FieldType.DATETIME)
            .field("soldeInitial", FieldType.DECIMAL)
            .field("montantFondCaisse", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("responsableId", FieldType.LONG)
            .field("ouvertPar", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("observations", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public OuvertureCaisseServiceImpl(OuvertureCaisseRepository repository, OuvertureCaisseMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
