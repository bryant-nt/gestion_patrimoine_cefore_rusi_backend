// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.UtilisateurPerimetreRequest;
import bi.cefore.rusi.organisation.dto.response.UtilisateurPerimetreResponse;
import bi.cefore.rusi.organisation.entity.UtilisateurPerimetre;
import bi.cefore.rusi.organisation.mapper.UtilisateurPerimetreMapper;
import bi.cefore.rusi.organisation.repository.UtilisateurPerimetreRepository;
import bi.cefore.rusi.organisation.service.UtilisateurPerimetreService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de utilisateur périmètres (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class UtilisateurPerimetreServiceImpl extends AbstractCrudService<UtilisateurPerimetre, UtilisateurPerimetreRequest, UtilisateurPerimetreResponse> implements UtilisateurPerimetreService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("utilisateur_perimetres", "organisation", "UTILISATEUR_PERIMETRES")
            .entite("entiteId")
            .search("typePerimetre")
            .field("utilisateurId", FieldType.LONG)
            .field("entiteId", FieldType.LONG)
            .field("serviceId", FieldType.LONG)
            .field("projetId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("typePerimetre", FieldType.STRING)
            .field("dateDebut", FieldType.DATETIME)
            .field("dateFin", FieldType.DATETIME)
            .build();

    public UtilisateurPerimetreServiceImpl(UtilisateurPerimetreRepository repository, UtilisateurPerimetreMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
