// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.service.impl;

import bi.cefore.rusi.achats.dto.request.ReceptionLigneRequest;
import bi.cefore.rusi.achats.dto.response.ReceptionLigneResponse;
import bi.cefore.rusi.achats.entity.ReceptionLigne;
import bi.cefore.rusi.achats.mapper.ReceptionLigneMapper;
import bi.cefore.rusi.achats.repository.ReceptionLigneRepository;
import bi.cefore.rusi.achats.service.ReceptionLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de réceptions lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ReceptionLigneServiceImpl extends AbstractCrudService<ReceptionLigne, ReceptionLigneRequest, ReceptionLigneResponse> implements ReceptionLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("receptions_lignes", "achats", "RECEPTIONS_LIGNES")
            .search("etatConformite")
            .field("receptionId", FieldType.LONG)
            .field("commandeAchatLigneId", FieldType.LONG)
            .field("quantiteAttendue", FieldType.DECIMAL)
            .field("quantiteRecue", FieldType.DECIMAL)
            .field("quantiteAcceptee", FieldType.DECIMAL)
            .field("quantiteRejetee", FieldType.DECIMAL)
            .field("motifRejet", FieldType.STRING)
            .field("etatConformite", FieldType.STRING)
            .field("observation", FieldType.STRING)
            .build();

    public ReceptionLigneServiceImpl(ReceptionLigneRepository repository, ReceptionLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
