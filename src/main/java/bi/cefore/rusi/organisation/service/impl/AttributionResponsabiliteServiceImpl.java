package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.AttributionResponsabiliteRequest;
import bi.cefore.rusi.organisation.dto.response.AttributionResponsabiliteResponse;
import bi.cefore.rusi.organisation.entity.AttributionResponsabilite;
import bi.cefore.rusi.organisation.mapper.AttributionResponsabiliteMapper;
import bi.cefore.rusi.organisation.repository.AttributionResponsabiliteRepository;
import bi.cefore.rusi.organisation.service.AttributionResponsabiliteService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * Service des attributions de responsabilités (CRUD sécurisé, audit, corbeille, périmètre).
 * « Attribué par » est renseigné automatiquement avec l'utilisateur connecté et ne peut pas être modifié.
 */
@Service
public class AttributionResponsabiliteServiceImpl extends AbstractCrudService<AttributionResponsabilite, AttributionResponsabiliteRequest, AttributionResponsabiliteResponse> implements AttributionResponsabiliteService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("attributions_responsabilites", "organisation", "ATTRIBUTIONS_RESPONSABILITES")
            .entite("entiteId")
            .search("statut")
            .field("responsabiliteId", FieldType.LONG)
            .field("utilisateurId", FieldType.LONG)
            .field("entiteId", FieldType.LONG)
            .field("serviceId", FieldType.LONG)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("attribuePar", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("TERMINEE")
            .build();

    private final JdbcTemplate jdbc;

    public AttributionResponsabiliteServiceImpl(AttributionResponsabiliteRepository repository, AttributionResponsabiliteMapper mapper,
                                                CrudSupport support, JdbcTemplate jdbc) {
        super(repository, mapper, support, DESCRIPTOR);
        this.jdbc = jdbc;
    }

    @Override
    protected void beforeCreate(AttributionResponsabilite entity, AttributionResponsabiliteRequest request) {
        entity.setAttribuePar(SecurityUtils.utilisateurIdCourant());
        if (entity.getStatut() == null || entity.getStatut().isBlank()) {
            entity.setStatut("ACTIVE");
        }
        valider(entity);
    }

    @Override
    protected void beforeUpdate(AttributionResponsabilite entity, AttributionResponsabiliteRequest request) {
        List<Long> l = jdbc.queryForList("SELECT attribue_par FROM attributions_responsabilites WHERE id = ?", Long.class, entity.getId());
        entity.setAttribuePar(l.isEmpty() ? null : l.get(0));
        valider(entity);
    }

    private void valider(AttributionResponsabilite e) {
        if (e.getDateFin() != null && e.getDateDebut() != null && e.getDateFin().isBefore(e.getDateDebut())) {
            throw new BusinessException("ATTRIBUTION", "La date de fin ne peut pas être antérieure à la date de début.");
        }
    }
}
