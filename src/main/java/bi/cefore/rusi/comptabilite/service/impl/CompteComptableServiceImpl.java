package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.CompteComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.CompteComptableResponse;
import bi.cefore.rusi.comptabilite.entity.CompteComptable;
import bi.cefore.rusi.comptabilite.mapper.CompteComptableMapper;
import bi.cefore.rusi.comptabilite.repository.CompteComptableRepository;
import bi.cefore.rusi.comptabilite.service.CompteComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import bi.cefore.rusi.shared.exception.BusinessException;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de comptes comptables (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CompteComptableServiceImpl extends AbstractCrudService<CompteComptable, CompteComptableRequest, CompteComptableResponse> implements CompteComptableService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("comptes_comptables", "comptabilite", "COMPTES_COMPTABLES")
            .search("numeroCompte", "libelle", "classe", "typeCompte", "natureSolde")
            .field("planComptableId", FieldType.LONG)
            .field("compteParentId", FieldType.LONG)
            .field("numeroCompte", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("classe", FieldType.STRING)
            .field("typeCompte", FieldType.STRING)
            .field("natureSolde", FieldType.STRING)
            .field("accepteEcriture", FieldType.BOOLEAN)
            .field("exigeTiers", FieldType.BOOLEAN)
            .field("exigeAnalytique", FieldType.BOOLEAN)
            .field("estCollectif", FieldType.BOOLEAN)
            .field("estActif", FieldType.BOOLEAN)
            .build();

    public CompteComptableServiceImpl(CompteComptableRepository repository, CompteComptableMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }

    @Override
    protected void beforeCreate(CompteComptable entity, CompteComptableRequest request) {
        valider(entity);
    }

    @Override
    protected void beforeUpdate(CompteComptable entity, CompteComptableRequest request) {
        valider(entity);
    }

    /** Numéro composé de chiffres ; la classe est déduite du premier chiffre. */
    private void valider(CompteComptable e) {
        if (e.getPlanComptableId() == null) {
            throw new BusinessException("COMPTE", "Le plan comptable est obligatoire.");
        }
        String numero = e.getNumeroCompte() == null ? "" : e.getNumeroCompte().replaceAll("\\s", "");
        if (!numero.matches("[1-9][0-9]*")) {
            throw new BusinessException("COMPTE", "Le numéro de compte doit être composé uniquement de chiffres (ex. 401100).");
        }
        e.setNumeroCompte(numero);
        e.setClasse(numero.substring(0, 1));
    }
}
