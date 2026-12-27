public class LoggerObserver implements Observer {
    

    public void update(PriceChange e) {
        System.out.println("LOG: " + e.name() + " " + e.oldPrice() + " -> " + e.newPrice());
    }
}