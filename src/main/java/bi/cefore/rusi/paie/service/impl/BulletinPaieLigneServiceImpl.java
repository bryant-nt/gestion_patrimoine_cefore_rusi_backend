// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.BulletinPaieLigneRequest;
import bi.cefore.rusi.paie.dto.response.BulletinPaieLigneResponse;
import bi.cefore.rusi.paie.entity.BulletinPaieLigne;
import bi.cefore.rusi.paie.mapper.BulletinPaieLigneMapper;
import bi.cefore.rusi.paie.repository.BulletinPaieLigneRepository;
import bi.cefore.rusi.paie.service.BulletinPaieLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de bulletins paie lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class BulletinPaieLigneServiceImpl extends AbstractCrudService<BulletinPaieLigne, BulletinPaieLigneRequest, BulletinPaieLigneResponse> implements BulletinPaieLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("bulletins_paie_lignes", "paie", "BULLETINS_PAIE_LIGNES")
            .search("codeRubrique", "libelle", "nature")
            .field("bulletinPaieId", FieldType.LONG)
            .field("rubriqueId", FieldType.LONG)
            .field("codeRubrique", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("nature", FieldType.STRING)
            .field("baseCalcul", FieldType.DECIMAL)
            .field("taux", FieldType.DECIMAL)
            .field("quantite", FieldType.DECIMAL)
            .field("montant", FieldType.DECIMAL)
            .field("ordreAffichage", FieldType.INTEGER)
            .sensible()
            .build();

    public BulletinPaieLigneServiceImpl(BulletinPaieLigneRepository repository, BulletinPaieLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
