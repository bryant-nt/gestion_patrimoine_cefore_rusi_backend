package bi.cefore.rusi.security.jwt;

import bi.cefore.rusi.security.authentication.CustomUserDetails;
import bi.cefore.rusi.security.authentication.CustomUserDetailsService;
import bi.cefore.rusi.security.session.SessionService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Lit le jeton « Authorization: Bearer … », vérifie la session et place l'utilisateur dans le contexte de sécurité.
 */
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    public static final String ATTR_UTILISATEUR = "cefore.utilisateurId";

    private final JwtService jwtService;
    private final SessionService sessionService;
    private final CustomUserDetailsService userDetailsService;

    public JwtAuthenticationFilter(JwtService jwtService, SessionService sessionService, CustomUserDetailsService userDetailsService) {
        this.jwtService = jwtService;
        this.sessionService = sessionService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ") && SecurityContextHolder.getContext().getAuthentication() == null) {
            JwtService.JetonInfo info = jwtService.lire(header.substring(7).trim());
            if (info != null && info.getSessionId() != null && sessionService.estActive(info.getSessionId())) {
                CustomUserDetails user = userDetailsService.charger(info.getUtilisateurId(), info.getSessionId());
                if (user != null && user.isEnabled()) {
                    UsernamePasswordAuthenticationToken auth =
                            new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                    auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(auth);
                    request.setAttribute(ATTR_UTILISATEUR, user.getId());
                }
            }
        }
        chain.doFilter(request, response);
    }
}
