package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.CompteBancaireRequest;
import bi.cefore.rusi.referentiel.dto.response.CompteBancaireResponse;
import bi.cefore.rusi.referentiel.entity.CompteBancaire;
import bi.cefore.rusi.referentiel.mapper.CompteBancaireMapper;
import bi.cefore.rusi.referentiel.repository.CompteBancaireRepository;
import bi.cefore.rusi.referentiel.service.CompteBancaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.MasqueUtils;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de comptes bancaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CompteBancaireServiceImpl extends AbstractCrudService<CompteBancaire, CompteBancaireRequest, CompteBancaireResponse> implements CompteBancaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("comptes_bancaires", "referentiel", "COMPTES_BANCAIRES")
            .entite("entiteId")
            .search("code", "libelle", "titulaire", "statut", "numeroMasque")
            .field("entiteId", FieldType.LONG)
            .field("banqueId", FieldType.LONG)
            .field("deviseId", FieldType.LONG)
            .field("journalComptableId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("numeroCompte", FieldType.STRING)
            .field("titulaire", FieldType.STRING)
            .field("soldeInitial", FieldType.DECIMAL)
            .field("dateSoldeInitial", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .field("numeroMasque", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .sensible()
            .build();

    public CompteBancaireServiceImpl(CompteBancaireRepository repository, CompteBancaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }

    @Override
    protected void beforeCreate(CompteBancaire entity, CompteBancaireRequest request) {
        preparer(entity);
    }

    @Override
    protected void beforeUpdate(CompteBancaire entity, CompteBancaireRequest request) {
        preparer(entity);
    }

    /** Numéro obligatoire ; le numéro masqué (••••1234) est calculé, jamais saisi. */
    private void preparer(CompteBancaire e) {
        String numero = e.getNumeroCompte() == null ? "" : e.getNumeroCompte().replaceAll("\\s", "");
        if (numero.isEmpty()) {
            throw new BusinessException("COMPTE_BANCAIRE", "Le numéro de compte est obligatoire.");
        }
        e.setNumeroCompte(numero);
        e.setNumeroMasque(MasqueUtils.masquer(numero));
    }
}
