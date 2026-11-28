// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.service.impl;

import bi.cefore.rusi.tresorerie.dto.request.InventaireCaisseRequest;
import bi.cefore.rusi.tresorerie.dto.response.InventaireCaisseResponse;
import bi.cefore.rusi.tresorerie.entity.InventaireCaisse;
import bi.cefore.rusi.tresorerie.mapper.InventaireCaisseMapper;
import bi.cefore.rusi.tresorerie.repository.InventaireCaisseRepository;
import bi.cefore.rusi.tresorerie.service.InventaireCaisseService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de inventaires caisses (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class InventaireCaisseServiceImpl extends AbstractCrudService<InventaireCaisse, InventaireCaisseRequest, InventaireCaisseResponse> implements InventaireCaisseService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("inventaires_caisses", "tresorerie", "INVENTAIRES_CAISSES")
            .entite("entiteId")
            .search("statut")
            .field("entiteId", FieldType.LONG)
            .field("caisseId", FieldType.LONG)
            .field("fermetureCaisseId", FieldType.LONG)
            .field("dateInventaire", FieldType.DATETIME)
            .field("soldeTheorique", FieldType.DECIMAL)
            .field("soldePhysique", FieldType.DECIMAL)
            .field("ecart", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("inventoriePar", FieldType.LONG)
            .field("controlePar", FieldType.LONG)
            .field("observations", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public InventaireCaisseServiceImpl(InventaireCaisseRepository repository, InventaireCaisseMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
