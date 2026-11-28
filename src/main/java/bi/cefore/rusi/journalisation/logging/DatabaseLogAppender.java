package bi.cefore.rusi.journalisation.logging;

import bi.cefore.rusi.journalisation.service.JournalisationService;
import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.classic.spi.IThrowableProxy;
import ch.qos.logback.classic.spi.StackTraceElementProxy;
import ch.qos.logback.core.AppenderBase;
import java.util.Map;

/**
 * Appender Logback : copie les événements WARN/ERROR du backend dans la table journaux_applicatifs (asynchrone).
 */
public class DatabaseLogAppender extends AppenderBase<ILoggingEvent> {

    @Override
    protected void append(ILoggingEvent ev) {
        JournalisationService svc = JournalisationService.instance();
        if (svc == null || !ev.getLevel().isGreaterOrEqual(Level.WARN)) {
            return;
        }
        String logger = ev.getLoggerName();
        if (logger.startsWith("bi.cefore.rusi.journalisation") || logger.startsWith("com.zaxxer") || logger.startsWith("org.hibernate.engine.jdbc")) {
            return;
        }
        JournalisationService.Entree e = new JournalisationService.Entree();
        e.niveau = ev.getLevel().toString();
        e.composant = logger;
        e.module = module(logger);
        e.evenement = ev.getLevel() == Level.ERROR ? "ERREUR_BACKEND" : "AVERTISSEMENT_BACKEND";
        e.message = ev.getFormattedMessage();
        Map<String, String> mdc = ev.getMDCPropertyMap();
        if (mdc != null) {
            e.correlationId = mdc.get("correlationId");
            String uid = mdc.get("utilisateurId");
            if (uid != null) {
                try {
                    e.utilisateurId = Long.valueOf(uid);
                } catch (NumberFormatException ignore) {
                    e.utilisateurId = null;
                }
            }
        }
        IThrowableProxy tp = ev.getThrowableProxy();
        if (tp != null) {
            e.exceptionClasse = tp.getClassName();
            e.exceptionMessage = tp.getMessage();
            StringBuilder sb = new StringBuilder();
            StackTraceElementProxy[] st = tp.getStackTraceElementProxyArray();
            for (int i = 0; st != null && i < Math.min(st.length, 40); i++) {
                sb.append(st[i].getSTEAsString()).append('\n');
            }
            e.stackTrace = sb.toString();
        }
        svc.ecrireAsync(e);
    }

    private static String module(String logger) {
        String p = "bi.cefore.rusi.";
        if (logger.startsWith(p)) {
            String r = logger.substring(p.length());
            int i = r.indexOf('.');
            return i > 0 ? r.substring(0, i) : r;
        }
        return "technique";
    }
}
