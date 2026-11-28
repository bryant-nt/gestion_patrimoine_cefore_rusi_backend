// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.CompteResultatPrevisionnelLigneRequest;
import bi.cefore.rusi.previsions.dto.response.CompteResultatPrevisionnelLigneResponse;
import bi.cefore.rusi.previsions.entity.CompteResultatPrevisionnelLigne;
import bi.cefore.rusi.previsions.mapper.CompteResultatPrevisionnelLigneMapper;
import bi.cefore.rusi.previsions.repository.CompteResultatPrevisionnelLigneRepository;
import bi.cefore.rusi.previsions.service.CompteResultatPrevisionnelLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de comptes résultat prévisionnels lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CompteResultatPrevisionnelLigneServiceImpl extends AbstractCrudService<CompteResultatPrevisionnelLigne, CompteResultatPrevisionnelLigneRequest, CompteResultatPrevisionnelLigneResponse> implements CompteResultatPrevisionnelLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("comptes_resultat_previsionnels_lignes", "previsions", "COMPTES_RESULTAT_PREVISIONNELS_LIGNES")
            .search("libelle", "typeLigne", "periode")
            .field("compteResultatPrevisionnelId", FieldType.LONG)
            .field("rubriqueResultatId", FieldType.LONG)
            .field("libelle", FieldType.STRING)
            .field("typeLigne", FieldType.STRING)
            .field("montantPrevisionnel", FieldType.DECIMAL)
            .field("montantRealise", FieldType.DECIMAL)
            .field("ecart", FieldType.DECIMAL)
            .field("periode", FieldType.STRING)
            .field("observation", FieldType.STRING)
            .field("ordreAffichage", FieldType.INTEGER)
            .build();

    public CompteResultatPrevisionnelLigneServiceImpl(CompteResultatPrevisionnelLigneRepository repository, CompteResultatPrevisionnelLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
