public class StockService {
    public final Map<Stock, Set<Observer>> observers = new HashMap<>();

    public void register(Stock stock, Observer observer){
        if(!observers.containsKey(stock)){
            observers.put(stock, new HashSet<>());
        }
        observers.get(stock).add(observer);
    }

    public void unregister(Observer stock, Observer observer){
        if(observers.containsKey(stock)){
            observers.get(stock).remove(observer);
        }
    }



    public void notify(Stock stock, String msg){
        for(Observer observer : observers.get(stock)){
            observer.update(msg);
        }
    }
}