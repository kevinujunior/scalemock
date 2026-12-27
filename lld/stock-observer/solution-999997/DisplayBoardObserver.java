public class DisplayBoardObserver implements Observer{


    //pull model -> observer is notified with subject 
    // we extract whatever info we need 
    public void update(PriceChange e, Stock stock) {
        System.out.println("Price for stock : " + stock.name() + " = " + stock.price());
    }
}