package bi.cefore.rusi.shared.crud;

import bi.cefore.rusi.shared.entity.BaseEntity;
import bi.cefore.rusi.shared.exception.AccessDeniedBusinessException;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.exception.ResourceNotFoundException;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.response.PageResponse;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service CRUD générique et sécurisé : périmètre entité, exercice, statuts verrouillés,
 * suppression logique avec corbeille, audit avant/après, numérotation automatique.
 *
 * @param <E> entité JPA
 * @param <Q> DTO de requête
 * @param <R> DTO de réponse
 */
public abstract class AbstractCrudService<E extends BaseEntity, Q, R> implements CrudService<Q, R> {

    private static final int TAILLE_MAX_PAGE = 500;
    private static final int TAILLE_MAX_EXPORT = 20000;

    protected final BaseRepository<E> repository;
    protected final EntityMapper<E, Q, R> mapper;
    protected final CrudSupport support;
    protected final ResourceDescriptor descriptor;

    protected AbstractCrudService(BaseRepository<E> repository, EntityMapper<E, Q, R> mapper, CrudSupport support,
                                  ResourceDescriptor descriptor) {
        this.repository = repository;
        this.mapper = mapper;
        this.support = support;
        this.descriptor = descriptor;
    }

    @Override
    public ResourceDescriptor descriptor() {
        return descriptor;
    }

    // ------------------------------------------------------------------ lecture

    @Override
    @Transactional(readOnly = true)
    public PageResponse<R> search(Map<String, String> params) {
        int page = parseInt(params.get("page"), 0);
        int size = Math.min(Math.max(parseInt(params.get("size"), 20), 1), TAILLE_MAX_PAGE);
        Page<E> result = repository.findAll(specification(params), PageRequest.of(page, size, tri(params.get("sort"))));
        return PageResponse.of(result.map(mapper::toResponse));
    }

    @Override
    @Transactional(readOnly = true)
    public R get(Long id) {
        return mapper.toResponse(getEntity(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<OptionResponse> options(String q, List<Long> ids, Map<String, String> params) {
        List<OptionResponse> out = new ArrayList<>();
        if (ids != null && !ids.isEmpty()) {
            for (E e : repository.findAllById(ids)) {
                out.add(mapper.toOption(e));
            }
            return out;
        }
        Map<String, String> p = new java.util.HashMap<>(params);
        if (q != null) {
            p.put("q", q);
        }
        int size = Math.min(parseInt(params.get("size"), 50), 200);
        for (E e : repository.findAll(specification(p), PageRequest.of(0, size, Sort.by(Sort.Direction.ASC, "id")))) {
            out.add(mapper.toOption(e));
        }
        return out;
    }

    @Override
    @Transactional(readOnly = true)
    public List<R> exportList(Map<String, String> params) {
        List<R> out = new ArrayList<>();
        for (E e : repository.findAll(specification(params), PageRequest.of(0, TAILLE_MAX_EXPORT, tri(params.get("sort"))))) {
            out.add(mapper.toResponse(e));
        }
        return out;
    }

    /**
     * Charge une entité en vérifiant le périmètre de l'utilisateur.
     */
    @Transactional(readOnly = true)
    public E getEntity(Long id) {
        E e = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException(descriptor.getTable(), id));
        verifierPerimetre(e);
        return e;
    }

    // ------------------------------------------------------------------ écriture

    @Override
    @Transactional
    public R create(Q request) {
        verifierEcriture();
        E e = mapper.toEntity(request);
        mapper.applyDefaults(e, support.autoFill());
        if (descriptor.isStatutGereParLeMetier() && mapper.statutParDefaut() != null) {
            mapper.statutTo(e, mapper.statutParDefaut());
        }
        verifierPerimetre(e);
        beforeCreate(e, request);
        E saved = repository.save(e);
        afterCreate(saved, request);
        R response = mapper.toResponse(saved);
        support.audit().journaliser(descriptor, saved.getId(), mapper.entiteOf(saved), "CREATION", null, response);
        return response;
    }

    @Override
    @Transactional
    public R update(Long id, Q request) {
        verifierEcriture();
        E e = getEntity(id);
        if (e.estSupprime()) {
            throw new BusinessException("Cet enregistrement est dans la corbeille : restaurez-le avant de le modifier.");
        }
        verifierStatutModifiable(e);
        R avant = mapper.toResponse(e);
        String ancienStatut = mapper.statutOf(e);
        mapper.updateEntity(e, request);
        if (descriptor.isStatutGereParLeMetier()) {
            mapper.statutTo(e, ancienStatut);
        }
        mapper.applyDefaults(e, support.autoFill());
        verifierPerimetre(e);
        beforeUpdate(e, request);
        E saved = repository.save(e);
        afterUpdate(saved, request);
        R apres = mapper.toResponse(saved);
        support.audit().journaliser(descriptor, saved.getId(), mapper.entiteOf(saved), "MODIFICATION", avant, apres);
        return apres;
    }

    @Override
    @Transactional
    public void delete(Long id, String motif) {
        verifierEcriture();
        E e = getEntity(id);
        if (e.estSupprime()) {
            return;
        }
        verifierStatutModifiable(e);
        beforeDelete(e);
        R avant = mapper.toResponse(e);
        e.setDeletedAt(LocalDateTime.now());
        repository.save(e);
        support.corbeille().enregistrer(descriptor, e.getId(), mapper.entiteOf(e), descriptor.isSensible() ? null : avant, motif);
        support.audit().journaliser(descriptor, e.getId(), mapper.entiteOf(e), "SUPPRESSION", avant, null);
    }

    @Override
    @Transactional
    public R restore(Long id) {
        verifierEcriture();
        E e = getEntity(id);
        if (!e.estSupprime()) {
            return mapper.toResponse(e);
        }
        e.setDeletedAt(null);
        E saved = repository.save(e);
        support.corbeille().marquerRestaure(descriptor.getTable(), id);
        R r = mapper.toResponse(saved);
        support.audit().journaliser(descriptor, id, mapper.entiteOf(saved), "RESTAURATION", null, r);
        return r;
    }

    /**
     * Enregistre une entité modifiée par un service métier (sans contrôle de statut).
     */
    @Transactional
    public E sauvegarder(E entity) {
        return repository.save(entity);
    }

    public R versReponse(E entity) {
        return mapper.toResponse(entity);
    }

    // ------------------------------------------------------------------ points d'extension

    protected void beforeCreate(E entity, Q request) {
    }

    protected void afterCreate(E entity, Q request) {
    }

    protected void beforeUpdate(E entity, Q request) {
    }

    protected void afterUpdate(E entity, Q request) {
    }

    protected void beforeDelete(E entity) {
    }

    // ------------------------------------------------------------------ outils

    protected Specification<E> specification(Map<String, String> params) {
        Long entite = null;
        java.util.Collection<Long> autorisees = null;
        if (descriptor.getEntiteField() != null) {
            entite = support.context().entiteIdOptionnel();
            if (entite != null) {
                support.scope().verifierEntite(entite);
            } else if (!support.scope().toutesEntites()) {
                autorisees = support.scope().entitesAutorisees();
            }
        }
        Long exercice = null;
        if (descriptor.getExerciceField() != null) {
            exercice = descriptor.isExerciceComptable() ? support.context().exerciceComptableId()
                    : support.context().exerciceBudgetaireId();
        }
        return GenericSpecification.build(descriptor, params, entite, autorisees, exercice);
    }

    protected Sort tri(String sort) {
        if (sort != null && !sort.isBlank()) {
            String[] parts = sort.split(",");
            String field = parts[0].trim();
            if (descriptor.typeOf(field) != null) {
                Sort.Direction dir = parts.length > 1 && "asc".equalsIgnoreCase(parts[1].trim()) ? Sort.Direction.ASC : Sort.Direction.DESC;
                return Sort.by(dir, field);
            }
        }
        return Sort.by(Sort.Direction.DESC, "id");
    }

    protected void verifierPerimetre(E e) {
        Long entite = mapper.entiteOf(e);
        if (entite != null && !support.scope().estAutorisee(entite)) {
            throw new AccessDeniedBusinessException("Cet enregistrement appartient à une entité hors de votre périmètre.");
        }
    }

    protected void verifierStatutModifiable(E e) {
        String statut = mapper.statutOf(e);
        if (statut != null && descriptor.getStatutsVerrouilles().contains(statut)) {
            throw new BusinessException("Enregistrement au statut « " + statut
                    + " » : modification ou suppression interdite. Utilisez l'opération métier prévue (extourne, annulation, avenant…).");
        }
    }

    private void verifierEcriture() {
        if (descriptor.isLectureSeule()) {
            throw new BusinessException("Cette table est alimentée par le système et ne peut pas être modifiée manuellement.");
        }
    }

    private static int parseInt(String v, int def) {
        try {
            return v == null ? def : Integer.parseInt(v);
        } catch (NumberFormatException e) {
            return def;
        }
    }
}
