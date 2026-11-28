// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.EmployeRequest;
import bi.cefore.rusi.rh.dto.response.EmployeResponse;
import bi.cefore.rusi.rh.entity.Employe;
import bi.cefore.rusi.rh.mapper.EmployeMapper;
import bi.cefore.rusi.rh.repository.EmployeRepository;
import bi.cefore.rusi.rh.service.EmployeService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de employés (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class EmployeServiceImpl extends AbstractCrudService<Employe, EmployeRequest, EmployeResponse> implements EmployeService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("employes", "rh", "EMPLOYES")
            .entite("entiteId")
            .search("matricule", "nom", "prenom", "nomComplet", "sexe", "lieuNaissance", "nationalite", "adresse")
            .field("entiteId", FieldType.LONG)
            .field("utilisateurId", FieldType.LONG)
            .field("matricule", FieldType.STRING)
            .field("nom", FieldType.STRING)
            .field("prenom", FieldType.STRING)
            .field("nomComplet", FieldType.STRING)
            .field("sexe", FieldType.STRING)
            .field("dateNaissance", FieldType.DATE)
            .field("lieuNaissance", FieldType.STRING)
            .field("nationalite", FieldType.STRING)
            .field("adresse", FieldType.STRING)
            .field("telephone", FieldType.STRING)
            .field("emailPersonnel", FieldType.STRING)
            .field("emailProfessionnel", FieldType.STRING)
            .field("categoriePersonnelId", FieldType.LONG)
            .field("fonctionPersonnelId", FieldType.LONG)
            .field("dateRecrutement", FieldType.DATE)
            .field("datePriseService", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .field("dateSortie", FieldType.DATE)
            .field("motifSortie", FieldType.STRING)
            .field("photo", FieldType.STRING)
            .field("tiersId", FieldType.LONG)
            .statutsVerrouilles()
            .sensible()
            .build();

    public EmployeServiceImpl(EmployeRepository repository, EmployeMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
