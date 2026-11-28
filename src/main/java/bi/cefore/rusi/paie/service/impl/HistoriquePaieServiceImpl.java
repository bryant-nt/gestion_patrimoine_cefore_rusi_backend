// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.HistoriquePaieRequest;
import bi.cefore.rusi.paie.dto.response.HistoriquePaieResponse;
import bi.cefore.rusi.paie.entity.HistoriquePaie;
import bi.cefore.rusi.paie.mapper.HistoriquePaieMapper;
import bi.cefore.rusi.paie.repository.HistoriquePaieRepository;
import bi.cefore.rusi.paie.service.HistoriquePaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de historique paie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class HistoriquePaieServiceImpl extends AbstractCrudService<HistoriquePaie, HistoriquePaieRequest, HistoriquePaieResponse> implements HistoriquePaieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("historique_paie", "paie", "HISTORIQUE_PAIE")
            .entite("entiteId")
            .search("typeOperation", "adresseIp")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("periodePaieId", FieldType.LONG)
            .field("bulletinPaieId", FieldType.LONG)
            .field("lotPaieId", FieldType.LONG)
            .field("typeOperation", FieldType.STRING)
            .field("ancienneValeur", FieldType.STRING)
            .field("nouvelleValeur", FieldType.STRING)
            .field("motif", FieldType.STRING)
            .field("utilisateurId", FieldType.LONG)
            .field("adresseIp", FieldType.STRING)
            .field("dateOperation", FieldType.DATETIME)
            .lectureSeule()
            .sensible()
            .build();

    public HistoriquePaieServiceImpl(HistoriquePaieRepository repository, HistoriquePaieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
