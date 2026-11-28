// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.service.impl;

import bi.cefore.rusi.tresorerie.dto.request.ReleveBancaireRequest;
import bi.cefore.rusi.tresorerie.dto.response.ReleveBancaireResponse;
import bi.cefore.rusi.tresorerie.entity.ReleveBancaire;
import bi.cefore.rusi.tresorerie.mapper.ReleveBancaireMapper;
import bi.cefore.rusi.tresorerie.repository.ReleveBancaireRepository;
import bi.cefore.rusi.tresorerie.service.ReleveBancaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de relevés bancaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ReleveBancaireServiceImpl extends AbstractCrudService<ReleveBancaire, ReleveBancaireRequest, ReleveBancaireResponse> implements ReleveBancaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("releves_bancaires", "tresorerie", "RELEVES_BANCAIRES")
            .entite("entiteId")
            .search("numeroReleve", "nomFichier", "empreinteFichier", "formatImport", "statut")
            .field("entiteId", FieldType.LONG)
            .field("compteBancaireId", FieldType.LONG)
            .field("numeroReleve", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("dateReception", FieldType.DATETIME)
            .field("soldeInitial", FieldType.DECIMAL)
            .field("totalDebits", FieldType.DECIMAL)
            .field("totalCredits", FieldType.DECIMAL)
            .field("soldeFinal", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("nomFichier", FieldType.STRING)
            .field("empreinteFichier", FieldType.STRING)
            .field("formatImport", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("importePar", FieldType.LONG)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ReleveBancaireServiceImpl(ReleveBancaireRepository repository, ReleveBancaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
