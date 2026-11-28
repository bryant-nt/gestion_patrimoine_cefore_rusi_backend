package bi.cefore.rusi.shared.event;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

/**
 * Publication d'événements applicatifs (découplage métier / notifications).
 */
@Component
public class EventPublisher {

    private final ApplicationEventPublisher publisher;

    public EventPublisher(ApplicationEventPublisher publisher) {
        this.publisher = publisher;
    }

    public void notifier(Long utilisateurId, Long entiteId, String type, String titre, String message, String lien) {
        publisher.publishEvent(new NotificationEvent(utilisateurId, entiteId, type, titre, message, lien));
    }

    public void publier(Object evenement) {
        publisher.publishEvent(evenement);
    }
}
