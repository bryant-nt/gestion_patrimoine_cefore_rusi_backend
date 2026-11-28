package bi.cefore.rusi.journalisation.service;

import bi.cefore.rusi.config.ApplicationProperties;
import jakarta.annotation.PostConstruct;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Set;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

/**
 * Écriture asynchrone des journaux techniques (backend et frontend) dans journaux_applicatifs.
 * L'échec d'écriture d'un log ne fait jamais échouer une opération métier.
 */
@Service
public class JournalisationService {

    private static final Set<String> NIVEAUX = Set.of("TRACE", "DEBUG", "INFO", "WARN", "ERROR", "FATAL");
    private static volatile JournalisationService instance;

    private final JdbcTemplate jdbc;
    private final ApplicationProperties props;

    public JournalisationService(JdbcTemplate jdbc, ApplicationProperties props) {
        this.jdbc = jdbc;
        this.props = props;
    }

    @PostConstruct
    void enregistrerInstance() {
        instance = this;
    }

    public static JournalisationService instance() {
        return instance;
    }

    /**
     * Entrée de journal.
     */
    public static final class Entree {
        public String niveau = "INFO";
        public String source = "BACKEND";
        public String composant;
        public String module;
        public String evenement;
        public String message;
        public String exceptionClasse;
        public String exceptionMessage;
        public String stackTrace;
        public Long utilisateurId;
        public Long entiteId;
        public String adresseIp;
        public String userAgent;
        public String correlationId;
        public String methodeHttp;
        public String url;
        public Integer statutHttp;
        public Long dureeMs;
        public String contexteJson;
        public String version;
    }

    @Async("journalExecutor")
    public void ecrireAsync(Entree e) {
        ecrire(e);
    }

    public void ecrire(Entree e) {
        try {
            String niveau = e.niveau == null || !NIVEAUX.contains(e.niveau) ? "INFO" : e.niveau;
            jdbc.update("INSERT INTO journaux_applicatifs (entite_id, utilisateur_id, niveau, composant, module, evenement, message, "
                            + "exception_classe, exception_message, stack_trace, adresse_ip, identifiant_correlation, donnees_contexte, date_evenement, "
                            + "source, methode_http, url_chemin, statut_http, duree_ms, user_agent, version_application, environnement, created_at) "
                            + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)",
                    e.entiteId, e.utilisateurId, niveau, coupe(e.composant == null ? "backend" : e.composant, 150), coupe(e.module, 100),
                    coupe(e.evenement == null ? "EVENEMENT" : e.evenement, 200),
                    LogSanitizationService.nettoyer(e.message == null ? "" : e.message, 4000), coupe(e.exceptionClasse, 255),
                    LogSanitizationService.nettoyer(e.exceptionMessage, 2000), LogSanitizationService.nettoyer(e.stackTrace, 8000),
                    coupe(e.adresseIp, 45), coupe(e.correlationId, 100), e.contexteJson, Timestamp.valueOf(LocalDateTime.now()),
                    "FRONTEND".equals(e.source) ? "FRONTEND" : "BACKEND", coupe(e.methodeHttp, 10), coupe(e.url, 500), e.statutHttp, e.dureeMs,
                    coupe(e.userAgent, 500), coupe(e.version == null ? props.getApplication().getVersion() : e.version, 30),
                    coupe(props.getApplication().getEnvironnement(), 30), Timestamp.valueOf(LocalDateTime.now()));
        } catch (RuntimeException ignore) {
            // la journalisation ne doit jamais bloquer l'application
        }
    }

    private static String coupe(String s, int n) {
        return s == null ? null : (s.length() > n ? s.substring(0, n) : s);
    }
}
