class Milk extends AddOn {
    Milk(Beverage d)     { super(d); }
    public String description() { return drink.description() + ", Milk"; }
    public int cost()    { return drink.cost() + 30; }
}