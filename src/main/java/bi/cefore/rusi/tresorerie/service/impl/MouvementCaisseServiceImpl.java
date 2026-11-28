// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.service.impl;

import bi.cefore.rusi.tresorerie.dto.request.MouvementCaisseRequest;
import bi.cefore.rusi.tresorerie.dto.response.MouvementCaisseResponse;
import bi.cefore.rusi.tresorerie.entity.MouvementCaisse;
import bi.cefore.rusi.tresorerie.mapper.MouvementCaisseMapper;
import bi.cefore.rusi.tresorerie.repository.MouvementCaisseRepository;
import bi.cefore.rusi.tresorerie.service.MouvementCaisseService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de mouvements caisse (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class MouvementCaisseServiceImpl extends AbstractCrudService<MouvementCaisse, MouvementCaisseRequest, MouvementCaisseResponse> implements MouvementCaisseService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("mouvements_caisse", "tresorerie", "MOUVEMENTS_CAISSE")
            .entite("entiteId")
            .search("numeroMouvement", "typeMouvement", "sens", "libelle", "reference", "statut")
            .field("entiteId", FieldType.LONG)
            .field("caisseId", FieldType.LONG)
            .field("paiementId", FieldType.LONG)
            .field("ouvertureCaisseId", FieldType.LONG)
            .field("numeroMouvement", FieldType.STRING)
            .field("dateMouvement", FieldType.DATETIME)
            .field("typeMouvement", FieldType.STRING)
            .field("sens", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("montant", FieldType.DECIMAL)
            .field("soldeAvant", FieldType.DECIMAL)
            .field("soldeApres", FieldType.DECIMAL)
            .field("reference", FieldType.STRING)
            .field("pieceComptableId", FieldType.LONG)
            .field("effectuePar", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public MouvementCaisseServiceImpl(MouvementCaisseRepository repository, MouvementCaisseMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
