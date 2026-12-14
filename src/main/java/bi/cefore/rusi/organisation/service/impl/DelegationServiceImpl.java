package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.DelegationRequest;
import bi.cefore.rusi.organisation.dto.response.DelegationResponse;
import bi.cefore.rusi.organisation.entity.Delegation;
import bi.cefore.rusi.organisation.mapper.DelegationMapper;
import bi.cefore.rusi.organisation.repository.DelegationRepository;
import bi.cefore.rusi.organisation.service.DelegationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import bi.cefore.rusi.shared.exception.BusinessException;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * Service de délégations (CRUD sécurisé, audit, corbeille, périmètre).
 * Le statut et l'approbateur ne se modifient que par les actions Approuver / Annuler
 * ({@link DelegationActionService}) ; une délégation n'est modifiable que tant qu'elle est en attente.
 */
@Service
public class DelegationServiceImpl extends AbstractCrudService<Delegation, DelegationRequest, DelegationResponse> implements DelegationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("delegations", "organisation", "DELEGATIONS")
            .entite("entiteId")
            .search("objet", "statut")
            .field("entiteId", FieldType.LONG)
            .field("delegantId", FieldType.LONG)
            .field("delegataireId", FieldType.LONG)
            .field("objet", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("dateDebut", FieldType.DATETIME)
            .field("dateFin", FieldType.DATETIME)
            .field("statut", FieldType.STRING)
            .field("approuvePar", FieldType.LONG)
            .statutsVerrouilles()
            .build();

    private final JdbcTemplate jdbc;

    public DelegationServiceImpl(DelegationRepository repository, DelegationMapper mapper, CrudSupport support, JdbcTemplate jdbc) {
        super(repository, mapper, support, DESCRIPTOR);
        this.jdbc = jdbc;
    }

    @Override
    protected void beforeCreate(Delegation entity, DelegationRequest request) {
        valider(entity);
        entity.setStatut("EN_ATTENTE");
        entity.setApprouvePar(null);
    }

    @Override
    protected void beforeUpdate(Delegation entity, DelegationRequest request) {
        List<Map<String, Object>> l = jdbc.queryForList("SELECT statut, approuve_par FROM delegations WHERE id = ?", entity.getId());
        if (!l.isEmpty()) {
            String statut = (String) l.get(0).get("statut");
            if (!"EN_ATTENTE".equals(statut)) {
                throw new BusinessException("DELEGATION", "Seule une délégation en attente peut être modifiée. Annulez-la et créez-en une nouvelle.");
            }
            entity.setStatut(statut);
            Object ap = l.get(0).get("approuve_par");
            entity.setApprouvePar(ap == null ? null : ((Number) ap).longValue());
        }
        valider(entity);
    }

    private void valider(Delegation e) {
        if (Objects.equals(e.getDelegantId(), e.getDelegataireId())) {
            throw new BusinessException("DELEGATION", "Le délégant et le délégataire doivent être deux personnes différentes.");
        }
        if (e.getDateDebut() == null || e.getDateFin() == null) {
            throw new BusinessException("DELEGATION", "Les dates de début et de fin sont obligatoires.");
        }
        if (!e.getDateFin().isAfter(e.getDateDebut())) {
            throw new BusinessException("DELEGATION", "La date de fin doit être postérieure à la date de début.");
        }
    }
}
