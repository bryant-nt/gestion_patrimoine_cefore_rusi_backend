package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.TiersBancaireRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersBancaireResponse;
import bi.cefore.rusi.referentiel.entity.TiersBancaire;
import bi.cefore.rusi.referentiel.mapper.TiersBancaireMapper;
import bi.cefore.rusi.referentiel.repository.TiersBancaireRepository;
import bi.cefore.rusi.referentiel.service.TiersBancaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.MasqueUtils;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de tiers bancaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TiersBancaireServiceImpl extends AbstractCrudService<TiersBancaire, TiersBancaireRequest, TiersBancaireResponse> implements TiersBancaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("tiers_bancaires", "referentiel", "TIERS_BANCAIRES")
            .search("nomTitulaire", "swiftBic", "statut", "numeroMasque")
            .field("tiersId", FieldType.LONG)
            .field("banqueId", FieldType.LONG)
            .field("nomTitulaire", FieldType.STRING)
            .field("numeroCompte", FieldType.STRING)
            .field("iban", FieldType.STRING)
            .field("swiftBic", FieldType.STRING)
            .field("deviseId", FieldType.LONG)
            .field("estPrincipal", FieldType.BOOLEAN)
            .field("statut", FieldType.STRING)
            .field("numeroMasque", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .sensible()
            .build();

    public TiersBancaireServiceImpl(TiersBancaireRepository repository, TiersBancaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }

    @Override
    protected void beforeCreate(TiersBancaire entity, TiersBancaireRequest request) {
        preparer(entity);
    }

    @Override
    protected void beforeUpdate(TiersBancaire entity, TiersBancaireRequest request) {
        preparer(entity);
    }

    /** Tiers et numéro obligatoires ; le numéro masqué (••••1234) est calculé, jamais saisi. */
    private void preparer(TiersBancaire e) {
        if (e.getTiersId() == null) {
            throw new BusinessException("TIERS_BANCAIRE", "Le tiers titulaire du compte est obligatoire.");
        }
        String numero = e.getNumeroCompte() == null ? "" : e.getNumeroCompte().replaceAll("\\s", "");
        if (numero.isEmpty()) {
            throw new BusinessException("TIERS_BANCAIRE", "Le numéro de compte est obligatoire.");
        }
        e.setNumeroCompte(numero);
        e.setNumeroMasque(MasqueUtils.masquer(numero));
    }
}
