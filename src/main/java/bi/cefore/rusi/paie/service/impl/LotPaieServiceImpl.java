// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.LotPaieRequest;
import bi.cefore.rusi.paie.dto.response.LotPaieResponse;
import bi.cefore.rusi.paie.entity.LotPaie;
import bi.cefore.rusi.paie.mapper.LotPaieMapper;
import bi.cefore.rusi.paie.repository.LotPaieRepository;
import bi.cefore.rusi.paie.service.LotPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de lots paie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class LotPaieServiceImpl extends AbstractCrudService<LotPaie, LotPaieRequest, LotPaieResponse> implements LotPaieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("lots_paie", "paie", "LOTS_PAIE")
            .entite("entiteId")
            .search("numeroLot", "libelle", "typeLot", "statut")
            .field("entiteId", FieldType.LONG)
            .field("periodePaieId", FieldType.LONG)
            .field("numeroLot", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("typeLot", FieldType.STRING)
            .field("nombreEmployes", FieldType.INTEGER)
            .field("totalBrut", FieldType.DECIMAL)
            .field("totalRetenues", FieldType.DECIMAL)
            .field("totalNet", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("creePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .statutGereParLeMetier()
            .statutsVerrouilles("VALIDE")
            .sensible()
            .build();

    public LotPaieServiceImpl(LotPaieRepository repository, LotPaieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
