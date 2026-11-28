package bi.cefore.rusi.shared.crud;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Description d'une ressource (table) : champs filtrables, périmètre entité/exercice,
 * statuts verrouillés, caractère sensible ou en lecture seule.
 */
public final class ResourceDescriptor {

    private final String table;
    private final String module;
    private final String resource;
    private final String entiteField;
    private final String exerciceField;
    private final boolean exerciceComptable;
    private final List<String> searchFields;
    private final Map<String, FieldType> fields;
    private final Set<String> statutsVerrouilles;
    private final boolean statutGereParLeMetier;
    private final boolean lectureSeule;
    private final boolean sensible;

    private ResourceDescriptor(Builder b) {
        this.table = b.table;
        this.module = b.module;
        this.resource = b.resource;
        this.entiteField = b.entiteField;
        this.exerciceField = b.exerciceField;
        this.exerciceComptable = b.exerciceComptable;
        this.searchFields = Collections.unmodifiableList(new ArrayList<>(b.searchFields));
        this.fields = Collections.unmodifiableMap(new LinkedHashMap<>(b.fields));
        this.statutsVerrouilles = Collections.unmodifiableSet(new LinkedHashSet<>(b.statutsVerrouilles));
        this.statutGereParLeMetier = b.statutGereParLeMetier;
        this.lectureSeule = b.lectureSeule;
        this.sensible = b.sensible;
    }

    public static Builder builder(String table, String module, String resource) {
        return new Builder(table, module, resource);
    }

    public String getTable() {
        return table;
    }

    public String getModule() {
        return module;
    }

    public String getResource() {
        return resource;
    }

    public String getEntiteField() {
        return entiteField;
    }

    public String getExerciceField() {
        return exerciceField;
    }

    public boolean isExerciceComptable() {
        return exerciceComptable;
    }

    public List<String> getSearchFields() {
        return searchFields;
    }

    public Map<String, FieldType> getFields() {
        return fields;
    }

    public FieldType typeOf(String field) {
        if ("id".equals(field) || "createdBy".equals(field) || "updatedBy".equals(field)) {
            return FieldType.LONG;
        }
        if ("createdAt".equals(field) || "updatedAt".equals(field)) {
            return FieldType.DATETIME;
        }
        return fields.get(field);
    }

    public Set<String> getStatutsVerrouilles() {
        return statutsVerrouilles;
    }

    public boolean isStatutGereParLeMetier() {
        return statutGereParLeMetier;
    }

    public boolean isLectureSeule() {
        return lectureSeule;
    }

    public boolean isSensible() {
        return sensible;
    }

    /**
     * Constructeur fluide utilisé par les services générés.
     */
    public static final class Builder {
        private final String table;
        private final String module;
        private final String resource;
        private String entiteField;
        private String exerciceField;
        private boolean exerciceComptable;
        private final List<String> searchFields = new ArrayList<>();
        private final Map<String, FieldType> fields = new LinkedHashMap<>();
        private final Set<String> statutsVerrouilles = new LinkedHashSet<>();
        private boolean statutGereParLeMetier;
        private boolean lectureSeule;
        private boolean sensible;

        private Builder(String table, String module, String resource) {
            this.table = table;
            this.module = module;
            this.resource = resource;
        }

        public Builder entite(String field) {
            this.entiteField = field;
            return this;
        }

        public Builder exercice(String field, boolean comptable) {
            this.exerciceField = field;
            this.exerciceComptable = comptable;
            return this;
        }

        public Builder search(String... f) {
            searchFields.addAll(Arrays.asList(f));
            return this;
        }

        public Builder field(String name, FieldType type) {
            fields.put(name, type);
            return this;
        }

        public Builder statutsVerrouilles(String... s) {
            statutsVerrouilles.addAll(Arrays.asList(s));
            return this;
        }

        public Builder statutGereParLeMetier() {
            this.statutGereParLeMetier = true;
            return this;
        }

        public Builder lectureSeule() {
            this.lectureSeule = true;
            return this;
        }

        public Builder sensible() {
            this.sensible = true;
            return this;
        }

        public ResourceDescriptor build() {
            return new ResourceDescriptor(this);
        }
    }
}
