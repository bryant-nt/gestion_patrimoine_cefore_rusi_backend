// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.FonctionPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.FonctionPersonnelResponse;
import bi.cefore.rusi.rh.entity.FonctionPersonnel;
import bi.cefore.rusi.rh.mapper.FonctionPersonnelMapper;
import bi.cefore.rusi.rh.repository.FonctionPersonnelRepository;
import bi.cefore.rusi.rh.service.FonctionPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de fonctions personnel (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class FonctionPersonnelServiceImpl extends AbstractCrudService<FonctionPersonnel, FonctionPersonnelRequest, FonctionPersonnelResponse> implements FonctionPersonnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("fonctions_personnel", "rh", "FONCTIONS_PERSONNEL")
            .entite("entiteId")
            .search("code", "libelle", "niveauResponsabilite")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("niveauResponsabilite", FieldType.STRING)
            .field("estActif", FieldType.BOOLEAN)
            .sensible()
            .build();

    public FonctionPersonnelServiceImpl(FonctionPersonnelRepository repository, FonctionPersonnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
