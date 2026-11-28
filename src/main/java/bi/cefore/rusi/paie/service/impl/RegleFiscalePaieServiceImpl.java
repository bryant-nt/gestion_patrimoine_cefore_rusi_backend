// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.RegleFiscalePaieRequest;
import bi.cefore.rusi.paie.dto.response.RegleFiscalePaieResponse;
import bi.cefore.rusi.paie.entity.RegleFiscalePaie;
import bi.cefore.rusi.paie.mapper.RegleFiscalePaieMapper;
import bi.cefore.rusi.paie.repository.RegleFiscalePaieRepository;
import bi.cefore.rusi.paie.service.RegleFiscalePaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de règles fiscales paie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RegleFiscalePaieServiceImpl extends AbstractCrudService<RegleFiscalePaie, RegleFiscalePaieRequest, RegleFiscalePaieResponse> implements RegleFiscalePaieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("regles_fiscales_paie", "paie", "REGLES_FISCALES_PAIE")
            .entite("entiteId")
            .search("code", "libelle", "typeImpot", "baseImposable", "statut")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("typeImpot", FieldType.STRING)
            .field("baremeId", FieldType.LONG)
            .field("baseImposable", FieldType.STRING)
            .field("tauxFixe", FieldType.DECIMAL)
            .field("montantAbattement", FieldType.DECIMAL)
            .field("montantPlafond", FieldType.DECIMAL)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles()
            .sensible()
            .build();

    public RegleFiscalePaieServiceImpl(RegleFiscalePaieRepository repository, RegleFiscalePaieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
