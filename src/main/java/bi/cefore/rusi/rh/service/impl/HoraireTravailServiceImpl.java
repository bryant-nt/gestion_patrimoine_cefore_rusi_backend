// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.HoraireTravailRequest;
import bi.cefore.rusi.rh.dto.response.HoraireTravailResponse;
import bi.cefore.rusi.rh.entity.HoraireTravail;
import bi.cefore.rusi.rh.mapper.HoraireTravailMapper;
import bi.cefore.rusi.rh.repository.HoraireTravailRepository;
import bi.cefore.rusi.rh.service.HoraireTravailService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de horaires travail (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class HoraireTravailServiceImpl extends AbstractCrudService<HoraireTravail, HoraireTravailRequest, HoraireTravailResponse> implements HoraireTravailService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("horaires_travail", "rh", "HORAIRES_TRAVAIL")
            .entite("entiteId")
            .search("code", "libelle")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("heureDebutMatin", FieldType.TIME)
            .field("heureFinMatin", FieldType.TIME)
            .field("heureDebutApresMidi", FieldType.TIME)
            .field("heureFinApresMidi", FieldType.TIME)
            .field("dureeJournaliere", FieldType.DECIMAL)
            .field("estFlexible", FieldType.BOOLEAN)
            .field("dateDebutValidite", FieldType.DATE)
            .field("dateFinValidite", FieldType.DATE)
            .field("estActif", FieldType.BOOLEAN)
            .sensible()
            .build();

    public HoraireTravailServiceImpl(HoraireTravailRepository repository, HoraireTravailMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
