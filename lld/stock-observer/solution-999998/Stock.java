
class Stock {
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

    @Override
    public boolean equals(Object o) {
        return o instanceof Stock s && name.equals(s.name);
    }

    @Override
    public int hashCode() { return name.hashCode(); }
}