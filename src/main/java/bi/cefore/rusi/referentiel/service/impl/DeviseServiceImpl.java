package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.DeviseRequest;
import bi.cefore.rusi.referentiel.dto.response.DeviseResponse;
import bi.cefore.rusi.referentiel.entity.Devise;
import bi.cefore.rusi.referentiel.mapper.DeviseMapper;
import bi.cefore.rusi.referentiel.repository.DeviseRepository;
import bi.cefore.rusi.referentiel.service.DeviseService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import bi.cefore.rusi.shared.exception.BusinessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * Service des devises (CRUD sécurisé, audit, corbeille).
 * Règles : code ISO de 3 lettres, une seule devise de base, la devise de base ne peut être ni retirée ni supprimée.
 */
@Service
public class DeviseServiceImpl extends AbstractCrudService<Devise, DeviseRequest, DeviseResponse> implements DeviseService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("devises", "referentiel", "DEVISES")
            .search("code", "libelle", "symbole", "modeArrondi", "statut")
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("symbole", FieldType.STRING)
            .field("nombreDecimales", FieldType.INTEGER)
            .field("modeArrondi", FieldType.STRING)
            .field("estDeviseBase", FieldType.BOOLEAN)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    private final JdbcTemplate jdbc;

    public DeviseServiceImpl(DeviseRepository repository, DeviseMapper mapper, CrudSupport support, JdbcTemplate jdbc) {
        super(repository, mapper, support, DESCRIPTOR);
        this.jdbc = jdbc;
    }

    @Override
    protected void beforeCreate(Devise entity, DeviseRequest request) {
        normaliser(entity);
        if (Boolean.TRUE.equals(entity.getEstDeviseBase()) && autresDevisesBase(0L) > 0) {
            throw new BusinessException("DEVISE", "Une devise de base existe déjà. Il ne peut y en avoir qu'une seule.");
        }
    }

    @Override
    protected void beforeUpdate(Devise entity, DeviseRequest request) {
        normaliser(entity);
        Boolean avant = jdbc.queryForObject("SELECT est_devise_base FROM devises WHERE id = ?", Boolean.class, entity.getId());
        boolean etaitBase = Boolean.TRUE.equals(avant);
        boolean estBase = Boolean.TRUE.equals(entity.getEstDeviseBase());
        if (etaitBase && !estBase) {
            throw new BusinessException("DEVISE", "La devise de base de la comptabilité ne peut pas être retirée.");
        }
        if (!etaitBase && estBase && autresDevisesBase(entity.getId()) > 0) {
            throw new BusinessException("DEVISE", "Une devise de base existe déjà. Il ne peut y en avoir qu'une seule.");
        }
    }

    @Override
    protected void beforeDelete(Devise entity) {
        if (Boolean.TRUE.equals(entity.getEstDeviseBase())) {
            throw new BusinessException("DEVISE", "La devise de base ne peut pas être supprimée.");
        }
    }

    private void normaliser(Devise e) {
        String code = e.getCode() == null ? "" : e.getCode().trim().toUpperCase();
        if (!code.matches("[A-Z]{3}")) {
            throw new BusinessException("DEVISE", "Le code devise doit comporter 3 lettres (norme ISO 4217 : BIF, USD, EUR…).");
        }
        e.setCode(code);
        if (e.getNombreDecimales() != null && (e.getNombreDecimales() < 0 || e.getNombreDecimales() > 4)) {
            throw new BusinessException("DEVISE", "Le nombre de décimales doit être compris entre 0 et 4.");
        }
    }

    private int autresDevisesBase(Long id) {
        Integer n = jdbc.queryForObject("SELECT COUNT(*) FROM devises WHERE est_devise_base = TRUE AND deleted_at IS NULL AND id <> ?", Integer.class, id);
        return n == null ? 0 : n;
    }
}
