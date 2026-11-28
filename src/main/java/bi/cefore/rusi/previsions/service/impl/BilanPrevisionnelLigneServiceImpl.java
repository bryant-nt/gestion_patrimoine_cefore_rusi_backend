// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.BilanPrevisionnelLigneRequest;
import bi.cefore.rusi.previsions.dto.response.BilanPrevisionnelLigneResponse;
import bi.cefore.rusi.previsions.entity.BilanPrevisionnelLigne;
import bi.cefore.rusi.previsions.mapper.BilanPrevisionnelLigneMapper;
import bi.cefore.rusi.previsions.repository.BilanPrevisionnelLigneRepository;
import bi.cefore.rusi.previsions.service.BilanPrevisionnelLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de bilans prévisionnels lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class BilanPrevisionnelLigneServiceImpl extends AbstractCrudService<BilanPrevisionnelLigne, BilanPrevisionnelLigneRequest, BilanPrevisionnelLigneResponse> implements BilanPrevisionnelLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("bilans_previsionnels_lignes", "previsions", "BILANS_PREVISIONNELS_LIGNES")
            .search("libelle", "typePoste")
            .field("bilanPrevisionnelId", FieldType.LONG)
            .field("rubriqueBilanId", FieldType.LONG)
            .field("libelle", FieldType.STRING)
            .field("typePoste", FieldType.STRING)
            .field("montantPrevisionnel", FieldType.DECIMAL)
            .field("montantRealise", FieldType.DECIMAL)
            .field("ecart", FieldType.DECIMAL)
            .field("observation", FieldType.STRING)
            .field("ordreAffichage", FieldType.INTEGER)
            .build();

    public BilanPrevisionnelLigneServiceImpl(BilanPrevisionnelLigneRepository repository, BilanPrevisionnelLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
