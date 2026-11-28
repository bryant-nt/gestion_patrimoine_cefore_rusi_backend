// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.HistoriqueAccesRequest;
import bi.cefore.rusi.organisation.dto.response.HistoriqueAccesResponse;
import bi.cefore.rusi.organisation.entity.HistoriqueAcces;
import bi.cefore.rusi.organisation.mapper.HistoriqueAccesMapper;
import bi.cefore.rusi.organisation.repository.HistoriqueAccesRepository;
import bi.cefore.rusi.organisation.service.HistoriqueAccesService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de historique accès (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class HistoriqueAccesServiceImpl extends AbstractCrudService<HistoriqueAcces, HistoriqueAccesRequest, HistoriqueAccesResponse> implements HistoriqueAccesService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("historique_acces", "organisation", "HISTORIQUE_ACCES")
            .entite("entiteId")
            .search("typeEvenement", "adresseIp", "resultat")
            .field("utilisateurId", FieldType.LONG)
            .field("sessionUtilisateurId", FieldType.LONG)
            .field("entiteId", FieldType.LONG)
            .field("typeEvenement", FieldType.STRING)
            .field("adresseIp", FieldType.STRING)
            .field("userAgent", FieldType.STRING)
            .field("dateEvenement", FieldType.DATETIME)
            .field("resultat", FieldType.STRING)
            .field("details", FieldType.STRING)
            .lectureSeule()
            .build();

    public HistoriqueAccesServiceImpl(HistoriqueAccesRepository repository, HistoriqueAccesMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
