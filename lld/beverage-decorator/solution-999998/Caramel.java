public class Caramel extends AddOn  {
    Caramel(Beverage d)     { super(d); }
    public String description() { return drink.description() + ", Caramel"; }
    public int cost()    { return drink.cost() + 50; }
}
