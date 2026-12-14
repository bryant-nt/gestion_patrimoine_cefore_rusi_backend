package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.TaxeRequest;
import bi.cefore.rusi.referentiel.dto.response.TaxeResponse;
import bi.cefore.rusi.referentiel.entity.Taxe;
import bi.cefore.rusi.referentiel.mapper.TaxeMapper;
import bi.cefore.rusi.referentiel.repository.TaxeRepository;
import bi.cefore.rusi.referentiel.service.TaxeService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import bi.cefore.rusi.shared.exception.BusinessException;
import java.math.BigDecimal;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de taxes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TaxeServiceImpl extends AbstractCrudService<Taxe, TaxeRequest, TaxeResponse> implements TaxeService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("taxes", "referentiel", "TAXES")
            .search("code", "libelle", "baseCalcul", "statut")
            .field("categorieTaxeId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("taux", FieldType.DECIMAL)
            .field("baseCalcul", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("estInclusif", FieldType.BOOLEAN)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public TaxeServiceImpl(TaxeRepository repository, TaxeMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }

    @Override
    protected void beforeCreate(Taxe entity, TaxeRequest request) {
        valider(entity);
    }

    @Override
    protected void beforeUpdate(Taxe entity, TaxeRequest request) {
        valider(entity);
    }

    /** Catégorie obligatoire, taux entre 0 et 100 %, base HT ou TTC, période cohérente. */
    private void valider(Taxe e) {
        if (e.getCategorieTaxeId() == null) {
            throw new BusinessException("TAXE", "La catégorie de taxe est obligatoire.");
        }
        if (e.getTaux() == null || e.getTaux().compareTo(BigDecimal.ZERO) < 0 || e.getTaux().compareTo(new BigDecimal("100")) > 0) {
            throw new BusinessException("TAXE", "Le taux doit être compris entre 0 et 100 %.");
        }
        if (!"HT".equals(e.getBaseCalcul()) && !"TTC".equals(e.getBaseCalcul())) {
            throw new BusinessException("TAXE", "La base de calcul doit être HT ou TTC.");
        }
        if (e.getDateFin() != null && e.getDateDebut() != null && e.getDateFin().isBefore(e.getDateDebut())) {
            throw new BusinessException("TAXE", "La date de fin ne peut pas être antérieure à la date de début.");
        }
    }
}
