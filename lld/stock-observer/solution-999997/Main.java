public class Main {
    public static void main(String[] args) {
        // Observer pattern: subject maintains + notifies observers.
        // Start your implementation here
        
        StockService service = new StockService();
        Stock apple = new Stock("AAPL", 100);
        service.register(apple, new LoggerObserver());
        service.register(apple, new MobileAlertObserver());
        service.updatePrice(apple,110);
        service.updatePrice(apple,90);
    
    }
}