public class MobileAlertObserver implements Observer {
    

    public void update(String message) {
        System.out.println("Notification on Mobile Alert : " + message);
    }
}