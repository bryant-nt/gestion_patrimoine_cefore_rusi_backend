package bi.cefore.rusi.shared.crud;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Component;

/**
 * Annuaire des services CRUD indexés par nom de table (utilisé par la corbeille et le reporting).
 */
@Component
public class CrudServiceRegistry {

    private final Map<String, CrudService<?, ?>> parTable = new HashMap<>();

    public CrudServiceRegistry(List<CrudService<?, ?>> services) {
        for (CrudService<?, ?> s : services) {
            parTable.put(s.descriptor().getTable(), s);
        }
    }

    public Optional<CrudService<?, ?>> parTable(String table) {
        return Optional.ofNullable(parTable.get(table));
    }

    public Map<String, CrudService<?, ?>> tous() {
        return parTable;
    }
}
