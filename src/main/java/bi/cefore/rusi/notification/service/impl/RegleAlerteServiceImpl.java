// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.service.impl;

import bi.cefore.rusi.notification.dto.request.RegleAlerteRequest;
import bi.cefore.rusi.notification.dto.response.RegleAlerteResponse;
import bi.cefore.rusi.notification.entity.RegleAlerte;
import bi.cefore.rusi.notification.mapper.RegleAlerteMapper;
import bi.cefore.rusi.notification.repository.RegleAlerteRepository;
import bi.cefore.rusi.notification.service.RegleAlerteService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de règles alertes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RegleAlerteServiceImpl extends AbstractCrudService<RegleAlerte, RegleAlerteRequest, RegleAlerteResponse> implements RegleAlerteService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("regles_alertes", "notification", "REGLES_ALERTES")
            .entite("entiteId")
            .search("code", "nom", "module", "typeDeclencheur", "evenementDeclencheur", "uniteSeuil", "frequenceVerification", "niveauGravite")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("nom", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("module", FieldType.STRING)
            .field("typeDeclencheur", FieldType.STRING)
            .field("evenementDeclencheur", FieldType.STRING)
            .field("conditionDeclenchement", FieldType.STRING)
            .field("seuilValeur", FieldType.DECIMAL)
            .field("uniteSeuil", FieldType.STRING)
            .field("frequenceVerification", FieldType.STRING)
            .field("niveauGravite", FieldType.STRING)
            .field("messageModele", FieldType.STRING)
            .field("canalNotification", FieldType.STRING)
            .field("dateDebut", FieldType.DATETIME)
            .field("dateFin", FieldType.DATETIME)
            .field("estActive", FieldType.BOOLEAN)
            .field("creePar", FieldType.LONG)
            .build();

    public RegleAlerteServiceImpl(RegleAlerteRepository repository, RegleAlerteMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
