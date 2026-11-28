package bi.cefore.rusi.shared.pagination;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

/**
 * Paramètres de pagination simples pour les services métier.
 */
public final class PaginationRequest {

    private PaginationRequest() {
    }

    public static Pageable of(Integer page, Integer size, String sortField, boolean asc) {
        int p = page == null ? 0 : Math.max(0, page);
        int s = size == null ? 20 : Math.min(Math.max(1, size), 500);
        if (sortField == null) {
            return PageRequest.of(p, s);
        }
        return PageRequest.of(p, s, Sort.by(asc ? Sort.Direction.ASC : Sort.Direction.DESC, sortField));
    }
}
