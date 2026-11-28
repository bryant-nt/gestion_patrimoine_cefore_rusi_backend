// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.CalendrierTravailRequest;
import bi.cefore.rusi.rh.dto.response.CalendrierTravailResponse;
import bi.cefore.rusi.rh.entity.CalendrierTravail;
import bi.cefore.rusi.rh.mapper.CalendrierTravailMapper;
import bi.cefore.rusi.rh.repository.CalendrierTravailRepository;
import bi.cefore.rusi.rh.service.CalendrierTravailService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de calendriers travail (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CalendrierTravailServiceImpl extends AbstractCrudService<CalendrierTravail, CalendrierTravailRequest, CalendrierTravailResponse> implements CalendrierTravailService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("calendriers_travail", "rh", "CALENDRIERS_TRAVAIL")
            .entite("entiteId")
            .search("libelle", "typeJour")
            .field("entiteId", FieldType.LONG)
            .field("annee", FieldType.INTEGER)
            .field("dateJour", FieldType.DATE)
            .field("libelle", FieldType.STRING)
            .field("typeJour", FieldType.STRING)
            .field("estTravaille", FieldType.BOOLEAN)
            .field("nombreHeures", FieldType.DECIMAL)
            .field("commentaire", FieldType.STRING)
            .sensible()
            .build();

    public CalendrierTravailServiceImpl(CalendrierTravailRepository repository, CalendrierTravailMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
