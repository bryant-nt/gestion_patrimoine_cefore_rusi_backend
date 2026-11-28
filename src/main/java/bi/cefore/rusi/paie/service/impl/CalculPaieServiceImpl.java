// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.CalculPaieRequest;
import bi.cefore.rusi.paie.dto.response.CalculPaieResponse;
import bi.cefore.rusi.paie.entity.CalculPaie;
import bi.cefore.rusi.paie.mapper.CalculPaieMapper;
import bi.cefore.rusi.paie.repository.CalculPaieRepository;
import bi.cefore.rusi.paie.service.CalculPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de calculs paie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CalculPaieServiceImpl extends AbstractCrudService<CalculPaie, CalculPaieRequest, CalculPaieResponse> implements CalculPaieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("calculs_paie", "paie", "CALCULS_PAIE")
            .entite("entiteId")
            .search("resultat")
            .field("entiteId", FieldType.LONG)
            .field("lotPaieId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("bulletinPaieId", FieldType.LONG)
            .field("versionCalcul", FieldType.INTEGER)
            .field("dateCalcul", FieldType.DATETIME)
            .field("donneesEntree", FieldType.STRING)
            .field("detailsCalcul", FieldType.STRING)
            .field("totalGains", FieldType.DECIMAL)
            .field("totalRetenues", FieldType.DECIMAL)
            .field("netCalcule", FieldType.DECIMAL)
            .field("resultat", FieldType.STRING)
            .field("messageErreur", FieldType.STRING)
            .field("calculePar", FieldType.LONG)
            .lectureSeule()
            .sensible()
            .build();

    public CalculPaieServiceImpl(CalculPaieRepository repository, CalculPaieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
