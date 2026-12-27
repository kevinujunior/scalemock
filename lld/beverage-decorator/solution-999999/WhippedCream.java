public class WhippedCream extends AddOn {
    WhippedCream(Beverage d)     { super(d); }
    public String description() { return drink.description() + ", WhippedCream"; }
    public int cost()    { return drink.cost() + 70; }
}
