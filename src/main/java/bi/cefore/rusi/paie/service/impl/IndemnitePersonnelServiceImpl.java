// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.IndemnitePersonnelRequest;
import bi.cefore.rusi.paie.dto.response.IndemnitePersonnelResponse;
import bi.cefore.rusi.paie.entity.IndemnitePersonnel;
import bi.cefore.rusi.paie.mapper.IndemnitePersonnelMapper;
import bi.cefore.rusi.paie.repository.IndemnitePersonnelRepository;
import bi.cefore.rusi.paie.service.IndemnitePersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de indemnites personnel (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class IndemnitePersonnelServiceImpl extends AbstractCrudService<IndemnitePersonnel, IndemnitePersonnelRequest, IndemnitePersonnelResponse> implements IndemnitePersonnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("indemnites_personnel", "paie", "INDEMNITES_PERSONNEL")
            .entite("entiteId")
            .search("libelle", "referenceDecision", "statut")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("rubriqueId", FieldType.LONG)
            .field("periodePaieId", FieldType.LONG)
            .field("libelle", FieldType.STRING)
            .field("montant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("dateAttribution", FieldType.DATE)
            .field("motif", FieldType.STRING)
            .field("referenceDecision", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("validePar", FieldType.LONG)
            .statutsVerrouilles("APPROUVEE")
            .sensible()
            .build();

    public IndemnitePersonnelServiceImpl(IndemnitePersonnelRepository repository, IndemnitePersonnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
