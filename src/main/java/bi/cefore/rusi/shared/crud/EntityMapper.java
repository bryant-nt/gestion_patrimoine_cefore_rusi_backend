package bi.cefore.rusi.shared.crud;

import bi.cefore.rusi.shared.response.OptionResponse;

/**
 * Contrat de conversion entre entités JPA et DTO (les entités ne sont jamais exposées directement).
 */
public interface EntityMapper<E, Q, R> {

    E toEntity(Q request);

    void updateEntity(E entity, Q request);

    R toResponse(E entity);

    OptionResponse toOption(E entity);

    default void applyDefaults(E entity, AutoFillContext ctx) {
    }

    default String statutOf(E entity) {
        return null;
    }

    default void statutTo(E entity, String statut) {
    }

    default String statutParDefaut() {
        return null;
    }

    default Long entiteOf(E entity) {
        return null;
    }
}
