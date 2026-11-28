// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.LettrageLigneRequest;
import bi.cefore.rusi.comptabilite.dto.response.LettrageLigneResponse;
import bi.cefore.rusi.comptabilite.entity.LettrageLigne;
import bi.cefore.rusi.comptabilite.mapper.LettrageLigneMapper;
import bi.cefore.rusi.comptabilite.repository.LettrageLigneRepository;
import bi.cefore.rusi.comptabilite.service.LettrageLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de lettrages lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class LettrageLigneServiceImpl extends AbstractCrudService<LettrageLigne, LettrageLigneRequest, LettrageLigneResponse> implements LettrageLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("lettrages_lignes", "comptabilite", "LETTRAGES_LIGNES")
            .field("lettrageId", FieldType.LONG)
            .field("pieceComptableLigneId", FieldType.LONG)
            .field("montantLettrage", FieldType.DECIMAL)
            .lectureSeule()
            .build();

    public LettrageLigneServiceImpl(LettrageLigneRepository repository, LettrageLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
