public class DisplayBoardObserver implements Observer{


    //pull model -> observer is notified with subject 
    // we extract whatever info we need 
    public void update(PriceChange e) {
        System.out.println("Price for stock : " + e.name() + " = " + e.price());
    }
}