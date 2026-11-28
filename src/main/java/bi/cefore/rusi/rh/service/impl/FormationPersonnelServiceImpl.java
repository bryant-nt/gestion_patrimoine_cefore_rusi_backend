// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.FormationPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.FormationPersonnelResponse;
import bi.cefore.rusi.rh.entity.FormationPersonnel;
import bi.cefore.rusi.rh.mapper.FormationPersonnelMapper;
import bi.cefore.rusi.rh.repository.FormationPersonnelRepository;
import bi.cefore.rusi.rh.service.FormationPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de formations personnel (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class FormationPersonnelServiceImpl extends AbstractCrudService<FormationPersonnel, FormationPersonnelRequest, FormationPersonnelResponse> implements FormationPersonnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("formations_personnel", "rh", "FORMATIONS_PERSONNEL")
            .entite("entiteId")
            .search("intituleFormation", "domaine", "organismeFormateur", "formateur", "lieu", "resultat", "referenceCertificat", "documentCertificat")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("intituleFormation", FieldType.STRING)
            .field("domaine", FieldType.STRING)
            .field("organismeFormateur", FieldType.STRING)
            .field("formateur", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("dureeHeures", FieldType.DECIMAL)
            .field("lieu", FieldType.STRING)
            .field("coutFormation", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("resultat", FieldType.STRING)
            .field("certificatObtenu", FieldType.BOOLEAN)
            .field("referenceCertificat", FieldType.STRING)
            .field("documentCertificat", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("TERMINEE")
            .sensible()
            .build();

    public FormationPersonnelServiceImpl(FormationPersonnelRepository repository, FormationPersonnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
