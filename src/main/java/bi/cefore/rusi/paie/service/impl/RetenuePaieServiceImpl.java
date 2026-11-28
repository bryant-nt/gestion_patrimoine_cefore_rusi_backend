// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.RetenuePaieRequest;
import bi.cefore.rusi.paie.dto.response.RetenuePaieResponse;
import bi.cefore.rusi.paie.entity.RetenuePaie;
import bi.cefore.rusi.paie.mapper.RetenuePaieMapper;
import bi.cefore.rusi.paie.repository.RetenuePaieRepository;
import bi.cefore.rusi.paie.service.RetenuePaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de retenues paie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RetenuePaieServiceImpl extends AbstractCrudService<RetenuePaie, RetenuePaieRequest, RetenuePaieResponse> implements RetenuePaieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("retenues_paie", "paie", "RETENUES_PAIE")
            .entite("entiteId")
            .search("typeRetenue", "libelle", "statut")
            .field("entiteId", FieldType.LONG)
            .field("bulletinPaieId", FieldType.LONG)
            .field("rubriqueId", FieldType.LONG)
            .field("avanceSalaireId", FieldType.LONG)
            .field("remboursementPretId", FieldType.LONG)
            .field("typeRetenue", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("montant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("VALIDEE")
            .sensible()
            .build();

    public RetenuePaieServiceImpl(RetenuePaieRepository repository, RetenuePaieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
