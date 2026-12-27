public class LoggerObserver implements Observer {
    

    public void update(String message) {
        System.out.println("Notification on Logger : " + message);
    }
}