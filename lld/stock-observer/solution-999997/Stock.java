
class Stock implements StockView {
    private final String name;
    private int price;

    Stock(String name, int price) {
        this.name = name;
        this.price = price;
    }

    String name() { return name; }
    int price() { return price; }

    // Only StockService should call this
    void setPrice(int price) { this.price = price; }

}