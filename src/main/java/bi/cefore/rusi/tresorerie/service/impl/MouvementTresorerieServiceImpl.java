// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.service.impl;

import bi.cefore.rusi.tresorerie.dto.request.MouvementTresorerieRequest;
import bi.cefore.rusi.tresorerie.dto.response.MouvementTresorerieResponse;
import bi.cefore.rusi.tresorerie.entity.MouvementTresorerie;
import bi.cefore.rusi.tresorerie.mapper.MouvementTresorerieMapper;
import bi.cefore.rusi.tresorerie.repository.MouvementTresorerieRepository;
import bi.cefore.rusi.tresorerie.service.MouvementTresorerieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de mouvements trésorerie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class MouvementTresorerieServiceImpl extends AbstractCrudService<MouvementTresorerie, MouvementTresorerieRequest, MouvementTresorerieResponse> implements MouvementTresorerieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("mouvements_tresorerie", "tresorerie", "MOUVEMENTS_TRESORERIE")
            .entite("entiteId")
            .search("typeMouvement", "sens", "libelle", "reference", "statut")
            .field("entiteId", FieldType.LONG)
            .field("compteBancaireId", FieldType.LONG)
            .field("caisseId", FieldType.LONG)
            .field("paiementId", FieldType.LONG)
            .field("typeMouvement", FieldType.STRING)
            .field("sens", FieldType.STRING)
            .field("dateMouvement", FieldType.DATETIME)
            .field("montant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("libelle", FieldType.STRING)
            .field("reference", FieldType.STRING)
            .field("soldeApres", FieldType.DECIMAL)
            .field("statut", FieldType.STRING)
            .field("pieceComptableId", FieldType.LONG)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public MouvementTresorerieServiceImpl(MouvementTresorerieRepository repository, MouvementTresorerieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
