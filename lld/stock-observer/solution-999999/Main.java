public class Main {
    public static void main(String[] args) {
        // Observer pattern: subject maintains + notifies observers.
        // Start your implementation here
        
        StockService stockService = new StockService();
        Stock stockA = new StockA();
        Stock stockC = new StockC();
        stockService.register(stockA, new MobileAlertObserver());
        stockService.register(stockA, new LoggerObserver());
        stockService.register(stockC, new DisplayBoardObserver());
        stockService.notify("Stock increased");

    
    }
}