import java.util.*;

public class Main {
    public static void main(String[] args) {
        // DIP: depend on MessageSender interface, inject impls.
        // Start your implementation here

        
        List<MessageSender> messageSenders = new ArrayList<>();
        messageSenders.add(SenderFactory.push());
        messageSenders.add(SenderFactory.email());
        NotificationService notificationService = new NotificationService(messageSenders);


        notificationService.sendMessage("some imp message");

    }

}