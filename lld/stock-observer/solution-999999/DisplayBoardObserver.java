public class DisplayBoardObserver implements Observer{

    public void update(String message) {
        System.out.println("Notification on Display Board : " + message);
    }
}