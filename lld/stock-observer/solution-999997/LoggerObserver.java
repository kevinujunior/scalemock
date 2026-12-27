public class LoggerObserver implements Observer {
    

    public void update(PriceChange e, Stock stock) {
        System.out.println("LOG: " + e.name() + " " + e.oldPrice() + " -> " + e.newPrice());
    }
}