package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.TauxChangeRequest;
import bi.cefore.rusi.referentiel.dto.response.TauxChangeResponse;
import bi.cefore.rusi.referentiel.entity.TauxChange;
import bi.cefore.rusi.referentiel.mapper.TauxChangeMapper;
import bi.cefore.rusi.referentiel.repository.TauxChangeRepository;
import bi.cefore.rusi.referentiel.service.TauxChangeService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import bi.cefore.rusi.shared.exception.BusinessException;
import java.math.BigDecimal;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * Service des taux de change (CRUD sécurisé, audit, corbeille).
 * Règles : devises source et cible obligatoires et différentes, taux strictement positif,
 * un seul taux par couple de devises et par date.
 */
@Service
public class TauxChangeServiceImpl extends AbstractCrudService<TauxChange, TauxChangeRequest, TauxChangeResponse> implements TauxChangeService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("taux_change", "referentiel", "TAUX_CHANGE")
            .search("sourceTaux")
            .field("deviseSourceId", FieldType.LONG)
            .field("deviseCibleId", FieldType.LONG)
            .field("taux", FieldType.DECIMAL)
            .field("dateApplication", FieldType.DATE)
            .field("sourceTaux", FieldType.STRING)
            .build();

    private final JdbcTemplate jdbc;

    public TauxChangeServiceImpl(TauxChangeRepository repository, TauxChangeMapper mapper, CrudSupport support, JdbcTemplate jdbc) {
        super(repository, mapper, support, DESCRIPTOR);
        this.jdbc = jdbc;
    }

    @Override
    protected void beforeCreate(TauxChange entity, TauxChangeRequest request) {
        valider(entity, 0L);
    }

    @Override
    protected void beforeUpdate(TauxChange entity, TauxChangeRequest request) {
        valider(entity, entity.getId());
    }

    private void valider(TauxChange e, Long id) {
        if (e.getDeviseSourceId() == null || e.getDeviseCibleId() == null || e.getDateApplication() == null) {
            throw new BusinessException("TAUX_CHANGE", "La devise source, la devise cible et la date d'application sont obligatoires.");
        }
        if (Objects.equals(e.getDeviseSourceId(), e.getDeviseCibleId())) {
            throw new BusinessException("TAUX_CHANGE", "La devise source et la devise cible doivent être différentes.");
        }
        if (e.getTaux() == null || e.getTaux().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("TAUX_CHANGE", "Le taux doit être strictement positif.");
        }
        Integer n = jdbc.queryForObject("SELECT COUNT(*) FROM taux_change WHERE devise_source_id = ? AND devise_cible_id = ? "
                + "AND date_application = ? AND deleted_at IS NULL AND id <> ?", Integer.class,
                e.getDeviseSourceId(), e.getDeviseCibleId(), e.getDateApplication(), id);
        if (n != null && n > 0) {
            throw new BusinessException("TAUX_CHANGE", "Un taux existe déjà pour ces devises à cette date. Modifiez-le plutôt que d'en créer un second.");
        }
    }
}
