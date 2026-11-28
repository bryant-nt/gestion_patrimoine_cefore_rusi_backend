// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.service.impl;

import bi.cefore.rusi.tresorerie.dto.request.FermetureCaisseRequest;
import bi.cefore.rusi.tresorerie.dto.response.FermetureCaisseResponse;
import bi.cefore.rusi.tresorerie.entity.FermetureCaisse;
import bi.cefore.rusi.tresorerie.mapper.FermetureCaisseMapper;
import bi.cefore.rusi.tresorerie.repository.FermetureCaisseRepository;
import bi.cefore.rusi.tresorerie.service.FermetureCaisseService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de fermetures caisses (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class FermetureCaisseServiceImpl extends AbstractCrudService<FermetureCaisse, FermetureCaisseRequest, FermetureCaisseResponse> implements FermetureCaisseService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("fermetures_caisses", "tresorerie", "FERMETURES_CAISSES")
            .search("statut")
            .field("ouvertureCaisseId", FieldType.LONG)
            .field("caisseId", FieldType.LONG)
            .field("dateFermeture", FieldType.DATETIME)
            .field("soldeTheorique", FieldType.DECIMAL)
            .field("soldePhysique", FieldType.DECIMAL)
            .field("ecart", FieldType.DECIMAL)
            .field("totalEntrees", FieldType.DECIMAL)
            .field("totalSorties", FieldType.DECIMAL)
            .field("fermePar", FieldType.LONG)
            .field("controlePar", FieldType.LONG)
            .field("motifEcart", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public FermetureCaisseServiceImpl(FermetureCaisseRepository repository, FermetureCaisseMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
