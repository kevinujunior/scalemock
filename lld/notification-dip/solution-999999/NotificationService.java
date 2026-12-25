import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NotificationService {
    private final List<MessageSender> senders;
    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    public NotificationService(List<MessageSender> senders) {
        this.senders = senders;
    }


    public void sendMessage(String message) {
        for (var sender : senders) {
            try {
                sender.send(message);
            } catch (Exception e) {
                log.error("Failed to send notification via {}: {}", 
                          sender.getClass().getSimpleName(), e.getMessage(), e);
                // Optional: push to a retry queue or increment a failure metric
            }
        }
    }

}