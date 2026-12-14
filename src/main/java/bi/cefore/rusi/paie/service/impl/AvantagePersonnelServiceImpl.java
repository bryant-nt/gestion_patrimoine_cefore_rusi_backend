// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.AvantagePersonnelRequest;
import bi.cefore.rusi.paie.dto.response.AvantagePersonnelResponse;
import bi.cefore.rusi.paie.entity.AvantagePersonnel;
import bi.cefore.rusi.paie.mapper.AvantagePersonnelMapper;
import bi.cefore.rusi.paie.repository.AvantagePersonnelRepository;
import bi.cefore.rusi.paie.service.AvantagePersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de avantages personnel (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class AvantagePersonnelServiceImpl extends AbstractCrudService<AvantagePersonnel, AvantagePersonnelRequest, AvantagePersonnelResponse> implements AvantagePersonnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("avantages_personnel", "paie", "AVANTAGES_PERSONNEL")
            .entite("entiteId")
            .search("code", "libelle", "typeAvantage", "natureAvantage", "statut")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("rubriqueId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("typeAvantage", FieldType.STRING)
            .field("valeur", FieldType.DECIMAL)
            .field("tauxBase", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("natureAvantage", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("TERMINE")
            .sensible()
            .build();

    public AvantagePersonnelServiceImpl(AvantagePersonnelRepository repository, AvantagePersonnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
