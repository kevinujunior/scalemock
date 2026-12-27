import java.util.*;
import java.util.concurrent.CopyOnWriteArraySet;

public class StockService {
    private final Map<Stock, Set<Observer>> observers = new HashMap<>();

    public void register(Stock stock, Observer observer) {
        observers.computeIfAbsent(stock, k -> new CopyOnWriteArraySet<>()).add(observer);
    }

    public void unregister(Stock stock, Observer observer) {
        Set<Observer> set = observers.get(stock);
        if (set != null && set.remove(observer) && set.isEmpty()) {
            observers.remove(stock);
        }
    }

    public void updatePrice(Stock stock, int newPrice) {
        int oldPrice = stock.price();
        if (oldPrice == newPrice) return;

        stock.setPrice(newPrice);
        notifyObservers(stock, new PriceChange(stock.name(), oldPrice, newPrice));
    }

    private void notifyObservers(Stock stock, PriceChange event) {
        for (Observer observer : observers.getOrDefault(stock, Set.of())) {
            observer.update(event,stock);
        }
    }

}