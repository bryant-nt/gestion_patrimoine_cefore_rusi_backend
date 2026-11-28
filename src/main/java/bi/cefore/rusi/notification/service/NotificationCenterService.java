package bi.cefore.rusi.notification.service;

import bi.cefore.rusi.shared.event.NotificationEvent;
import bi.cefore.rusi.shared.exception.AccessDeniedBusinessException;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

/**
 * Centre de notifications : enregistrement après validation de la transaction métier, envoi e-mail optionnel,
 * consultation, compteur de non lues et marquage.
 */
@Service
public class NotificationCenterService {

    private static final Logger LOG = LoggerFactory.getLogger(NotificationCenterService.class);
    private final JdbcTemplate jdbc;
    private final ObjectProvider<JavaMailSender> mail;

    public NotificationCenterService(JdbcTemplate jdbc, ObjectProvider<JavaMailSender> mail) {
        this.jdbc = jdbc;
        this.mail = mail;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT, fallbackExecution = true)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void surNotification(NotificationEvent e) {
        if (e.getUtilisateurId() == null) {
            return;
        }
        boolean email = e.getType() != null && e.getType().startsWith("EMAIL_");
        String type = email ? "INFO" : (e.getType() == null ? "INFO" : e.getType());
        if (!List.of("INFO", "SUCCES", "AVERTISSEMENT", "ERREUR", "ACTION_REQUISE").contains(type)) {
            type = "INFO";
        }
        jdbc.update("INSERT INTO notifications (entite_id, utilisateur_id, type_notification, canal, titre, message, lien_interne, statut_envoi, nombre_tentatives, "
                + "date_envoi, created_at) VALUES (?,?,?,'APPLICATION',?,?,?,'ENVOYEE',1,NOW(),NOW())", e.getEntiteId(), e.getUtilisateurId(), type,
                e.getTitre().length() > 200 ? e.getTitre().substring(0, 200) : e.getTitre(),
                email ? "Un e-mail vous a été envoyé à l'adresse enregistrée sur votre compte." : e.getMessage(), email ? null : e.getLien());
        if (email) {
            envoyerEmail(e);
        }
    }

    private void envoyerEmail(NotificationEvent e) {
        JavaMailSender sender = mail.getIfAvailable();
        List<String> emails = jdbc.queryForList("SELECT email FROM utilisateurs WHERE id = ?", String.class, e.getUtilisateurId());
        if (sender == null || emails.isEmpty()) {
            LOG.info("E-mail non envoyé (messagerie non configurée) : {}", e.getTitre());
            return;
        }
        try {
            SimpleMailMessage m = new SimpleMailMessage();
            m.setTo(emails.get(0));
            m.setSubject("[CEFORE-RUSI] " + e.getTitre());
            m.setText(e.getMessage());
            sender.send(m);
        } catch (RuntimeException ex) {
            LOG.warn("Échec d'envoi d'e-mail : {}", ex.getMessage());
        }
    }

    public Map<String, Object> mesNotifications(int page, int taille, boolean nonLuesSeulement) {
        Long u = utilisateur();
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("elements", jdbc.queryForList("SELECT id, type_notification, titre, message, lien_interne, date_envoi, date_lecture, created_at FROM notifications "
                + "WHERE utilisateur_id = ? AND deleted_at IS NULL" + (nonLuesSeulement ? " AND date_lecture IS NULL" : "")
                + " ORDER BY id DESC LIMIT ? OFFSET ?", u, taille, page * taille));
        r.put("nonLues", nonLues());
        return r;
    }

    public long nonLues() {
        Long n = jdbc.queryForObject("SELECT COUNT(*) FROM notifications WHERE utilisateur_id = ? AND date_lecture IS NULL AND deleted_at IS NULL", Long.class, utilisateur());
        return n == null ? 0 : n;
    }

    @Transactional
    public void marquerLue(Long id) {
        jdbc.update("UPDATE notifications SET date_lecture = NOW() WHERE id = ? AND utilisateur_id = ?", id, utilisateur());
    }

    @Transactional
    public void toutLire() {
        jdbc.update("UPDATE notifications SET date_lecture = NOW() WHERE utilisateur_id = ? AND date_lecture IS NULL", utilisateur());
    }

    private static Long utilisateur() {
        Long u = SecurityUtils.utilisateurIdCourant();
        if (u == null) {
            throw new AccessDeniedBusinessException("Authentification requise");
        }
        return u;
    }
}
