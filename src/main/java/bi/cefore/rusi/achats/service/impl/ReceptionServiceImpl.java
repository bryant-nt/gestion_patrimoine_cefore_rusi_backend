// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.service.impl;

import bi.cefore.rusi.achats.dto.request.ReceptionRequest;
import bi.cefore.rusi.achats.dto.response.ReceptionResponse;
import bi.cefore.rusi.achats.entity.Reception;
import bi.cefore.rusi.achats.mapper.ReceptionMapper;
import bi.cefore.rusi.achats.repository.ReceptionRepository;
import bi.cefore.rusi.achats.service.ReceptionService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de réceptions (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ReceptionServiceImpl extends AbstractCrudService<Reception, ReceptionRequest, ReceptionResponse> implements ReceptionService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("receptions", "achats", "RECEPTIONS")
            .entite("entiteId")
            .search("numeroReception", "typeReception", "lieuReception", "livreur", "referenceBonLivraison", "conformiteGlobale", "statut")
            .field("entiteId", FieldType.LONG)
            .field("commandeAchatId", FieldType.LONG)
            .field("numeroReception", FieldType.STRING)
            .field("dateReception", FieldType.DATETIME)
            .field("typeReception", FieldType.STRING)
            .field("lieuReception", FieldType.STRING)
            .field("livreur", FieldType.STRING)
            .field("referenceBonLivraison", FieldType.STRING)
            .field("conformiteGlobale", FieldType.STRING)
            .field("observations", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("receptionnePar", FieldType.LONG)
            .field("controlePar", FieldType.LONG)
            .field("dateControle", FieldType.DATETIME)
            .field("documentId", FieldType.LONG)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ReceptionServiceImpl(ReceptionRepository repository, ReceptionMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
