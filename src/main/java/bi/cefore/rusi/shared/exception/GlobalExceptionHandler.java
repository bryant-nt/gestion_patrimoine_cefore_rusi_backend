package bi.cefore.rusi.shared.exception;

import bi.cefore.rusi.shared.response.ApiErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

/**
 * Traduction centralisée des exceptions en réponses JSON lisibles (en français).
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger LOG = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    private static final Pattern SIGNAL = Pattern.compile("(?s).*?(?:45000|1644)[^:]*:?\\s*(.*)");

    private ResponseEntity<ApiErrorResponse> build(HttpStatus status, String code, String message, HttpServletRequest req) {
        ApiErrorResponse body = new ApiErrorResponse(status.value(), code, message, req.getRequestURI(), MDC.get("correlationId"));
        return ResponseEntity.status(status).body(body);
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiErrorResponse> metier(BusinessException ex, HttpServletRequest req) {
        return build(HttpStatus.UNPROCESSABLE_ENTITY, ex.getCode(), ex.getMessage(), req);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> introuvable(ResourceNotFoundException ex, HttpServletRequest req) {
        return build(HttpStatus.NOT_FOUND, "INTROUVABLE", ex.getMessage(), req);
    }

    @ExceptionHandler({AccessDeniedBusinessException.class, AccessDeniedException.class})
    public ResponseEntity<ApiErrorResponse> refuse(RuntimeException ex, HttpServletRequest req) {
        return build(HttpStatus.FORBIDDEN, "ACCES_REFUSE", ex.getMessage() == null ? "Accès refusé" : ex.getMessage(), req);
    }

    @ExceptionHandler({DuplicateResourceException.class, InvalidOperationException.class})
    public ResponseEntity<ApiErrorResponse> conflit(RuntimeException ex, HttpServletRequest req) {
        return build(HttpStatus.CONFLICT, "CONFLIT", ex.getMessage(), req);
    }

    @ExceptionHandler({BadCredentialsException.class})
    public ResponseEntity<ApiErrorResponse> identifiants(RuntimeException ex, HttpServletRequest req) {
        return build(HttpStatus.UNAUTHORIZED, "AUTHENTIFICATION", ex.getMessage(), req);
    }

    @ExceptionHandler({LockedException.class, DisabledException.class})
    public ResponseEntity<ApiErrorResponse> compteBloque(RuntimeException ex, HttpServletRequest req) {
        return build(HttpStatus.LOCKED, "COMPTE_BLOQUE", ex.getMessage(), req);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> validation(MethodArgumentNotValidException ex, HttpServletRequest req) {
        ApiErrorResponse body = new ApiErrorResponse(400, "VALIDATION", "Certains champs sont invalides", req.getRequestURI(), MDC.get("correlationId"));
        for (FieldError fe : ex.getBindingResult().getFieldErrors()) {
            body.getErreurs().put(fe.getField(), fe.getDefaultMessage());
        }
        return ResponseEntity.badRequest().body(body);
    }

    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class, IllegalArgumentException.class})
    public ResponseEntity<ApiErrorResponse> requeteInvalide(Exception ex, HttpServletRequest req) {
        return build(HttpStatus.BAD_REQUEST, "REQUETE_INVALIDE", "Requête invalide : " + premiereLigne(ex.getMessage()), req);
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<ApiErrorResponse> tropGros(MaxUploadSizeExceededException ex, HttpServletRequest req) {
        return build(HttpStatus.PAYLOAD_TOO_LARGE, "FICHIER_TROP_VOLUMINEUX", "Le fichier dépasse la taille autorisée", req);
    }

    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public ResponseEntity<ApiErrorResponse> concurrence(ObjectOptimisticLockingFailureException ex, HttpServletRequest req) {
        return build(HttpStatus.CONFLICT, "MODIFICATION_CONCURRENTE",
                "L'enregistrement a été modifié par un autre utilisateur. Rechargez puis recommencez.", req);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiErrorResponse> integrite(DataIntegrityViolationException ex, HttpServletRequest req) {
        String detail = ex.getMostSpecificCause() == null ? "" : ex.getMostSpecificCause().getMessage();
        String msg;
        if (detail == null) {
            detail = "";
        }
        if (detail.contains("Duplicate entry")) {
            msg = "Cette valeur existe déjà (doublon interdit).";
        } else if (detail.contains("foreign key constraint fails") && detail.contains("delete")) {
            msg = "Suppression impossible : l'enregistrement est utilisé par d'autres données.";
        } else if (detail.contains("foreign key constraint fails")) {
            msg = "Référence invalide : un élément lié n'existe pas.";
        } else if (detail.contains("cannot be null")) {
            msg = "Un champ obligatoire est manquant : " + premiereLigne(detail);
        } else if (detail.contains("Check constraint")) {
            msg = "Contrôle de cohérence non respecté : " + premiereLigne(detail);
        } else {
            Matcher m = SIGNAL.matcher(detail);
            msg = detail.contains("45000") && m.matches() ? m.group(1) : "Opération refusée par la base de données : " + premiereLigne(detail);
        }
        return build(HttpStatus.CONFLICT, "INTEGRITE", msg, req);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> autre(Exception ex, HttpServletRequest req) {
        String detail = ex.getMessage() == null ? "" : ex.getMessage();
        Throwable root = ex;
        while (root.getCause() != null && root.getCause() != root) {
            root = root.getCause();
        }
        String rootMsg = root.getMessage() == null ? "" : root.getMessage();
        if (rootMsg.contains("immuable") || rootMsg.contains("interdit") || rootMsg.contains("Chevauchement")) {
            return build(HttpStatus.CONFLICT, "INTEGRITE", rootMsg, req);
        }
        LOG.error("Erreur non gérée sur {} : {}", req.getRequestURI(), detail, ex);
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "ERREUR_INTERNE",
                "Une erreur inattendue est survenue. Référence : " + MDC.get("correlationId"), req);
    }

    private static String premiereLigne(String s) {
        if (s == null) {
            return "";
        }
        int i = s.indexOf('\n');
        String r = i > 0 ? s.substring(0, i) : s;
        return r.length() > 300 ? r.substring(0, 300) : r;
    }
}
