// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.BulletinPaieRequest;
import bi.cefore.rusi.paie.dto.response.BulletinPaieResponse;
import bi.cefore.rusi.paie.entity.BulletinPaie;
import bi.cefore.rusi.paie.mapper.BulletinPaieMapper;
import bi.cefore.rusi.paie.repository.BulletinPaieRepository;
import bi.cefore.rusi.paie.service.BulletinPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de bulletins paie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class BulletinPaieServiceImpl extends AbstractCrudService<BulletinPaie, BulletinPaieRequest, BulletinPaieResponse> implements BulletinPaieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("bulletins_paie", "paie", "BULLETINS_PAIE")
            .entite("entiteId")
            .search("numeroBulletin", "statut", "documentPdf")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("periodePaieId", FieldType.LONG)
            .field("lotPaieId", FieldType.LONG)
            .field("contratId", FieldType.LONG)
            .field("numeroBulletin", FieldType.STRING)
            .field("dateCalcul", FieldType.DATETIME)
            .field("salaireBase", FieldType.DECIMAL)
            .field("totalPrimes", FieldType.DECIMAL)
            .field("totalIndemnites", FieldType.DECIMAL)
            .field("totalAvantages", FieldType.DECIMAL)
            .field("salaireBrut", FieldType.DECIMAL)
            .field("totalCotisationsSalariales", FieldType.DECIMAL)
            .field("totalImpots", FieldType.DECIMAL)
            .field("totalAutresRetenues", FieldType.DECIMAL)
            .field("totalRetenues", FieldType.DECIMAL)
            .field("salaireNet", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("joursTravailles", FieldType.DECIMAL)
            .field("joursAbsence", FieldType.DECIMAL)
            .field("statut", FieldType.STRING)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .field("documentPdf", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("VALIDE", "PAYE")
            .sensible()
            .build();

    public BulletinPaieServiceImpl(BulletinPaieRepository repository, BulletinPaieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
