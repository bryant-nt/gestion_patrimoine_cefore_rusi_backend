package bi.cefore.rusi.shared.crud;

import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.response.PageResponse;
import java.util.List;
import java.util.Map;

/**
 * Opérations communes exposées par tous les services de ressources.
 */
public interface CrudService<Q, R> {

    PageResponse<R> search(Map<String, String> params);

    R get(Long id);

    R create(Q request);

    R update(Long id, Q request);

    void delete(Long id, String motif);

    R restore(Long id);

    List<OptionResponse> options(String q, List<Long> ids, Map<String, String> params);

    List<R> exportList(Map<String, String> params);

    ResourceDescriptor descriptor();
}
