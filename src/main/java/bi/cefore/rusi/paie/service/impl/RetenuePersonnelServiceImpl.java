// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.RetenuePersonnelRequest;
import bi.cefore.rusi.paie.dto.response.RetenuePersonnelResponse;
import bi.cefore.rusi.paie.entity.RetenuePersonnel;
import bi.cefore.rusi.paie.mapper.RetenuePersonnelMapper;
import bi.cefore.rusi.paie.repository.RetenuePersonnelRepository;
import bi.cefore.rusi.paie.service.RetenuePersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de retenues personnel (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RetenuePersonnelServiceImpl extends AbstractCrudService<RetenuePersonnel, RetenuePersonnelRequest, RetenuePersonnelResponse> implements RetenuePersonnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("retenues_personnel", "paie", "RETENUES_PERSONNEL")
            .entite("entiteId")
            .search("libelle", "referenceDocument", "statut")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("rubriqueId", FieldType.LONG)
            .field("periodePaieId", FieldType.LONG)
            .field("libelle", FieldType.STRING)
            .field("montant", FieldType.DECIMAL)
            .field("tauxBase", FieldType.DECIMAL)
            .field("estRecurrente", FieldType.BOOLEAN)
            .field("deviseId", FieldType.LONG)
            .field("dateApplication", FieldType.DATE)
            .field("motif", FieldType.STRING)
            .field("referenceDocument", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("validePar", FieldType.LONG)
            .statutsVerrouilles("APPROUVEE")
            .sensible()
            .build();

    public RetenuePersonnelServiceImpl(RetenuePersonnelRepository repository, RetenuePersonnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
