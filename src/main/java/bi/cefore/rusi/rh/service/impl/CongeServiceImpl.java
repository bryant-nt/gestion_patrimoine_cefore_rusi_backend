// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.CongeRequest;
import bi.cefore.rusi.rh.dto.response.CongeResponse;
import bi.cefore.rusi.rh.entity.Conge;
import bi.cefore.rusi.rh.mapper.CongeMapper;
import bi.cefore.rusi.rh.repository.CongeRepository;
import bi.cefore.rusi.rh.service.CongeService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de congés (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CongeServiceImpl extends AbstractCrudService<Conge, CongeRequest, CongeResponse> implements CongeService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("conges", "rh", "CONGES")
            .entite("entiteId")
            .search("typeConge")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("annee", FieldType.INTEGER)
            .field("typeConge", FieldType.STRING)
            .field("soldeInitial", FieldType.DECIMAL)
            .field("joursAcquis", FieldType.DECIMAL)
            .field("joursPris", FieldType.DECIMAL)
            .field("joursReportes", FieldType.DECIMAL)
            .field("joursRestants", FieldType.DECIMAL)
            .field("dateDerniereMaj", FieldType.DATETIME)
            .sensible()
            .build();

    public CongeServiceImpl(CongeRepository repository, CongeMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
