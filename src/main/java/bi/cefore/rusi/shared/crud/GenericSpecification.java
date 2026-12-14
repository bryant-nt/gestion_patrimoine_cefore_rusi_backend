package bi.cefore.rusi.shared.crud;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.springframework.data.jpa.domain.Specification;

/**
 * Construit dynamiquement les filtres d'une liste à partir des paramètres HTTP :
 * q (recherche texte), champ=valeur (égalité), champFrom / champTo (intervalles),
 * périmètre entité et exercice, exclusion des éléments supprimés.
 */
public final class GenericSpecification {

    public static final Set<String> PARAMETRES_RESERVES = Set.of("page", "size", "sort", "q", "corbeille", "tousExercices",
            "format", "ids", "colonnes", "titre");

    private GenericSpecification() {
    }

    public static <E> Specification<E> build(ResourceDescriptor d, Map<String, String> params, Long entiteId,
                                             Collection<Long> entitesAutorisees, Long exerciceId) {
        return (root, query, cb) -> {
            List<Predicate> ps = new ArrayList<>();
            boolean corbeille = "true".equalsIgnoreCase(params.get("corbeille"));
            if (corbeille) {
                ps.add(cb.isNotNull(root.get("deletedAt")));
            } else {
                ps.add(cb.isNull(root.get("deletedAt")));
            }
            if (d.getEntiteField() != null) {
                if (entiteId != null) {
                    ps.add(cb.equal(root.get(d.getEntiteField()), entiteId));
                } else if (entitesAutorisees != null) {
                    if (entitesAutorisees.isEmpty()) {
                        ps.add(cb.disjunction());
                    } else {
                        ps.add(root.get(d.getEntiteField()).in(entitesAutorisees));
                    }
                }
            }
            if (d.getExerciceField() != null && exerciceId != null && !"true".equalsIgnoreCase(params.get("tousExercices"))
                    && !params.containsKey(d.getExerciceField())) {
                ps.add(cb.equal(root.get(d.getExerciceField()), exerciceId));
            }
            String q = params.get("q");
            if (q != null && !q.isBlank() && !d.getSearchFields().isEmpty()) {
                String like = "%" + q.trim().toLowerCase(Locale.ROOT) + "%";
                List<Predicate> or = new ArrayList<>();
                for (String f : d.getSearchFields()) {
                    or.add(cb.like(cb.lower(root.<String>get(f)), like));
                }
                ps.add(cb.or(or.toArray(new Predicate[0])));
            }
            for (Map.Entry<String, String> en : params.entrySet()) {
                String key = en.getKey();
                String value = en.getValue();
                if (value == null || value.isBlank() || PARAMETRES_RESERVES.contains(key)) {
                    continue;
                }
                if (key.endsWith("From") || key.endsWith("To")) {
                    boolean from = key.endsWith("From");
                    String field = key.substring(0, key.length() - (from ? 4 : 2));
                    FieldType type = d.typeOf(field);
                    if (type != null) {
                        Predicate p = range(cb, root, field, type, value, from);
                        if (p != null) {
                            ps.add(p);
                        }
                    }
                    continue;
                }
                FieldType type = d.typeOf(key);
                if (type == null) {
                    continue;
                }
                if ("null".equalsIgnoreCase(value)) {
                    ps.add(cb.isNull(root.get(key)));
                    continue;
                }
                if (value.contains(",") && type != FieldType.STRING) {
                    List<Object> vals = new ArrayList<>();
                    for (String v : value.split(",")) {
                        Object o = convert(type, v.trim());
                        if (o != null) {
                            vals.add(o);
                        }
                    }
                    ps.add(root.get(key).in(vals));
                    continue;
                }
                if (type == FieldType.STRING && value.contains(",")) {
                    List<String> vals = new ArrayList<>();
                    for (String v : value.split(",")) {
                        vals.add(v.trim());
                    }
                    ps.add(root.get(key).in(vals));
                    continue;
                }
                Object v = convert(type, value);
                if (v != null) {
                    ps.add(cb.equal(root.get(key), v));
                }
            }
            return cb.and(ps.toArray(new Predicate[0]));
        };
    }

    private static <E> Predicate range(CriteriaBuilder cb, Root<E> root, String field, FieldType type, String value, boolean from) {
        try {
            switch (type) {
                case DATE: {
                    LocalDate v = LocalDate.parse(value.substring(0, Math.min(10, value.length())));
                    return from ? cb.greaterThanOrEqualTo(root.<LocalDate>get(field), v) : cb.lessThanOrEqualTo(root.<LocalDate>get(field), v);
                }
                case DATETIME: {
                    LocalDateTime v = value.length() <= 10 ? LocalDate.parse(value).atStartOfDay() : LocalDateTime.parse(value);
                    if (!from && value.length() <= 10) {
                        v = v.plusDays(1).minusNanos(1);
                    }
                    return from ? cb.greaterThanOrEqualTo(root.<LocalDateTime>get(field), v) : cb.lessThanOrEqualTo(root.<LocalDateTime>get(field), v);
                }
                case DECIMAL: {
                    BigDecimal v = new BigDecimal(value);
                    return from ? cb.greaterThanOrEqualTo(root.<BigDecimal>get(field), v) : cb.lessThanOrEqualTo(root.<BigDecimal>get(field), v);
                }
                case LONG: {
                    Long v = Long.valueOf(value);
                    return from ? cb.greaterThanOrEqualTo(root.<Long>get(field), v) : cb.lessThanOrEqualTo(root.<Long>get(field), v);
                }
                case INTEGER: {
                    Integer v = Integer.valueOf(value);
                    return from ? cb.greaterThanOrEqualTo(root.<Integer>get(field), v) : cb.lessThanOrEqualTo(root.<Integer>get(field), v);
                }
                default:
                    return null;
            }
        } catch (RuntimeException e) {
            return null;
        }
    }

    public static Object convert(FieldType type, String value) {
        try {
            switch (type) {
                case STRING:
                    return value;
                case LONG:
                    return Long.valueOf(value);
                case INTEGER:
                    return Integer.valueOf(value);
                case DECIMAL:
                    return new BigDecimal(value);
                case DATE:
                    return LocalDate.parse(value.substring(0, Math.min(10, value.length())));
                case DATETIME:
                    return LocalDateTime.parse(value);
                case BOOLEAN:
                    return Boolean.valueOf("true".equalsIgnoreCase(value) || "1".equals(value) || "oui".equalsIgnoreCase(value));
                default:
                    return null;
            }
        } catch (RuntimeException e) {
            return null;
        }
    }
}
