package bi.cefore.rusi.journalisation.filter;

import bi.cefore.rusi.journalisation.service.JournalisationService;
import bi.cefore.rusi.security.jwt.JwtAuthenticationFilter;
import bi.cefore.rusi.shared.context.RequestContext;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.UUID;
import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Propage l'identifiant de corrélation (en-tête X-Correlation-Id) et journalise les appels API
 * en erreur (statut ≥ 400) ou lents (> 3 s).
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class CorrelationIdFilter extends OncePerRequestFilter {

    private final JournalisationService journal;

    public CorrelationIdFilter(JournalisationService journal) {
        this.journal = journal;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        String cid = request.getHeader(RequestContext.H_CORRELATION);
        if (cid == null || cid.isBlank() || cid.length() > 100) {
            cid = UUID.randomUUID().toString();
        }
        MDC.put("correlationId", cid);
        response.setHeader(RequestContext.H_CORRELATION, cid);
        long debut = System.currentTimeMillis();
        try {
            chain.doFilter(request, response);
        } finally {
            long duree = System.currentTimeMillis() - debut;
            int statut = response.getStatus();
            String uri = request.getRequestURI();
            if (uri.startsWith("/api/") && !uri.startsWith("/api/v1/journaux/client") && (statut >= 400 || duree > 3000)) {
                JournalisationService.Entree e = new JournalisationService.Entree();
                e.niveau = statut >= 500 ? "ERROR" : (statut >= 400 ? "WARN" : "INFO");
                e.composant = "api";
                e.module = module(uri);
                e.evenement = statut == 401 ? "API_NON_AUTHENTIFIE" : statut == 403 ? "API_ACCES_REFUSE" : statut >= 400 ? "API_ERREUR" : "API_LENTE";
                e.message = request.getMethod() + " " + uri + " -> " + statut + " (" + duree + " ms)";
                e.methodeHttp = request.getMethod();
                e.url = uri;
                e.statutHttp = statut;
                e.dureeMs = duree;
                e.correlationId = cid;
                Object uid = request.getAttribute(JwtAuthenticationFilter.ATTR_UTILISATEUR);
                e.utilisateurId = uid instanceof Long ? (Long) uid : null;
                String fwd = request.getHeader("X-Forwarded-For");
                e.adresseIp = fwd != null ? fwd.split(",")[0].trim() : request.getRemoteAddr();
                e.userAgent = request.getHeader("User-Agent");
                journal.ecrireAsync(e);
            }
            MDC.remove("correlationId");
        }
    }

    private static String module(String uri) {
        String[] p = uri.split("/");
        return p.length > 3 ? p[3] : "api";
    }
}
