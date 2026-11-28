package bi.cefore.rusi.shared.context;

import bi.cefore.rusi.shared.util.SecurityUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * Contexte transversal transmis par le frontend dans les en-têtes HTTP :
 * entité (X-Entite-Id), exercice comptable (X-Exercice-Comptable-Id) et budgétaire (X-Exercice-Budgetaire-Id).
 * Le sélecteur du frontend n'est pas une autorisation : le périmètre est revérifié côté serveur.
 */
@Component
public class RequestContext {

    public static final String H_ENTITE = "X-Entite-Id";
    public static final String H_EXERCICE_COMPTABLE = "X-Exercice-Comptable-Id";
    public static final String H_EXERCICE_BUDGETAIRE = "X-Exercice-Budgetaire-Id";
    public static final String H_CORRELATION = "X-Correlation-Id";

    public HttpServletRequest requeteCourante() {
        RequestAttributes ra = RequestContextHolder.getRequestAttributes();
        if (ra instanceof ServletRequestAttributes) {
            return ((ServletRequestAttributes) ra).getRequest();
        }
        return null;
    }

    private Long entete(String nom) {
        HttpServletRequest r = requeteCourante();
        if (r == null) {
            return null;
        }
        String v = r.getHeader(nom);
        if (v == null || v.isBlank() || "null".equals(v) || "undefined".equals(v)) {
            return null;
        }
        try {
            return Long.valueOf(v.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * Entité choisie dans l'en-tête, sinon entité de rattachement de l'utilisateur.
     */
    public Long entiteId() {
        Long e = entete(H_ENTITE);
        if (e == null) {
            e = SecurityUtils.entiteIdCourante();
        }
        return e;
    }

    /**
     * Entité explicitement demandée (null = toutes les entités autorisées).
     */
    public Long entiteIdOptionnel() {
        Long e = entete(H_ENTITE);
        return e != null ? e : SecurityUtils.entiteIdCourante();
    }

    public Long exerciceComptableId() {
        return entete(H_EXERCICE_COMPTABLE);
    }

    public Long exerciceBudgetaireId() {
        return entete(H_EXERCICE_BUDGETAIRE);
    }

    public String adresseIp() {
        HttpServletRequest r = requeteCourante();
        if (r == null) {
            return null;
        }
        String fwd = r.getHeader("X-Forwarded-For");
        if (fwd != null && !fwd.isBlank()) {
            return fwd.split(",")[0].trim();
        }
        return r.getRemoteAddr();
    }

    public String userAgent() {
        HttpServletRequest r = requeteCourante();
        if (r == null) {
            return null;
        }
        String ua = r.getHeader("User-Agent");
        return ua != null && ua.length() > 500 ? ua.substring(0, 500) : ua;
    }
}
