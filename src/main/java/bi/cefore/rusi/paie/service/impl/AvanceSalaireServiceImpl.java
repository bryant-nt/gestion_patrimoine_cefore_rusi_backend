// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.AvanceSalaireRequest;
import bi.cefore.rusi.paie.dto.response.AvanceSalaireResponse;
import bi.cefore.rusi.paie.entity.AvanceSalaire;
import bi.cefore.rusi.paie.mapper.AvanceSalaireMapper;
import bi.cefore.rusi.paie.repository.AvanceSalaireRepository;
import bi.cefore.rusi.paie.service.AvanceSalaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de avances salaire (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class AvanceSalaireServiceImpl extends AbstractCrudService<AvanceSalaire, AvanceSalaireRequest, AvanceSalaireResponse> implements AvanceSalaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("avances_salaire", "paie", "AVANCES_SALAIRE")
            .entite("entiteId")
            .search("numeroAvance", "statut")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("numeroAvance", FieldType.STRING)
            .field("dateDemande", FieldType.DATE)
            .field("montantDemande", FieldType.DECIMAL)
            .field("montantAccorde", FieldType.DECIMAL)
            .field("montantRembourse", FieldType.DECIMAL)
            .field("montantRestant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("motif", FieldType.STRING)
            .field("nombreEcheances", FieldType.INTEGER)
            .field("periodeDebutRemboursementId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("approuvePar", FieldType.LONG)
            .field("dateDecaissement", FieldType.DATE)
            .statutsVerrouilles("APPROUVEE")
            .sensible()
            .build();

    public AvanceSalaireServiceImpl(AvanceSalaireRepository repository, AvanceSalaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
