public class MobileAlertObserver implements Observer {
    

    public void update(PriceChange e) {
        System.out.println("ALERT: " + e.name() + " " + e.oldPrice() + " -> " + e.newPrice());
    }
}