// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.PrimePersonnelRequest;
import bi.cefore.rusi.paie.dto.response.PrimePersonnelResponse;
import bi.cefore.rusi.paie.entity.PrimePersonnel;
import bi.cefore.rusi.paie.mapper.PrimePersonnelMapper;
import bi.cefore.rusi.paie.repository.PrimePersonnelRepository;
import bi.cefore.rusi.paie.service.PrimePersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de primes personnel (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PrimePersonnelServiceImpl extends AbstractCrudService<PrimePersonnel, PrimePersonnelRequest, PrimePersonnelResponse> implements PrimePersonnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("primes_personnel", "paie", "PRIMES_PERSONNEL")
            .entite("entiteId")
            .search("typePrime", "libelle", "referenceDecision", "statut")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("rubriqueId", FieldType.LONG)
            .field("periodePaieId", FieldType.LONG)
            .field("typePrime", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("montant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("dateAttribution", FieldType.DATE)
            .field("motif", FieldType.STRING)
            .field("referenceDecision", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("approuvePar", FieldType.LONG)
            .statutsVerrouilles("APPROUVEE")
            .sensible()
            .build();

    public PrimePersonnelServiceImpl(PrimePersonnelRepository repository, PrimePersonnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
