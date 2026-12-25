public class SenderFactory {
    // we can convert it to proper factory just here for the sake of it
    // main focus should be DIP
    public static MessageSender email() {
        return new EmailSender();
    }

    public static MessageSender sms() {
        return new SMSSender();
    }

    public static MessageSender push() {
        return new PushSender();
    }
    
}