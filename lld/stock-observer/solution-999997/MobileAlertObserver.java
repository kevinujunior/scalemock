public class MobileAlertObserver implements Observer {
    

    public void update(PriceChange e, Stock stock) {
        System.out.println("ALERT: " + e.name() + " " + e.oldPrice() + " -> " + e.newPrice());
    }
}