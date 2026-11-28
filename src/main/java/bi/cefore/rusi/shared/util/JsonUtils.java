package bi.cefore.rusi.shared.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

/**
 * Sérialisation JSON utilitaire (colonnes JSON MySQL, audit, corbeille).
 */
public final class JsonUtils {

    private static final ObjectMapper MAPPER = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    private JsonUtils() {
    }

    /**
     * Garantit qu'une valeur saisie est un JSON valide (sinon elle est encapsulée en chaîne JSON).
     */
    public static String normaliser(String valeur) {
        if (valeur == null || valeur.isBlank()) {
            return null;
        }
        try {
            MAPPER.readTree(valeur);
            return valeur;
        } catch (Exception e) {
            try {
                return MAPPER.writeValueAsString(valeur);
            } catch (Exception ex) {
                return null;
            }
        }
    }

    public static String versJson(Object o) {
        if (o == null) {
            return null;
        }
        try {
            return MAPPER.writeValueAsString(o);
        } catch (Exception e) {
            return null;
        }
    }

    public static ObjectMapper mapper() {
        return MAPPER;
    }
}
