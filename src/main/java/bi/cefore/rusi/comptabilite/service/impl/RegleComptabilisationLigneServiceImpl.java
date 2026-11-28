// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.RegleComptabilisationLigneRequest;
import bi.cefore.rusi.comptabilite.dto.response.RegleComptabilisationLigneResponse;
import bi.cefore.rusi.comptabilite.entity.RegleComptabilisationLigne;
import bi.cefore.rusi.comptabilite.mapper.RegleComptabilisationLigneMapper;
import bi.cefore.rusi.comptabilite.repository.RegleComptabilisationLigneRepository;
import bi.cefore.rusi.comptabilite.service.RegleComptabilisationLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de règles comptabilisation lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RegleComptabilisationLigneServiceImpl extends AbstractCrudService<RegleComptabilisationLigne, RegleComptabilisationLigneRequest, RegleComptabilisationLigneResponse> implements RegleComptabilisationLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("regles_comptabilisation_lignes", "comptabilite", "REGLES_COMPTABILISATION_LIGNES")
            .search("sens", "sourceMontant", "libelle")
            .field("regleComptabilisationId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("sens", FieldType.STRING)
            .field("sourceMontant", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("utiliseCompteTiers", FieldType.BOOLEAN)
            .field("ordreLigne", FieldType.INTEGER)
            .build();

    public RegleComptabilisationLigneServiceImpl(RegleComptabilisationLigneRepository repository, RegleComptabilisationLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
