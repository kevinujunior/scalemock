abstract class AddOn implements Beverage {
    protected final Beverage drink;                  // the wrapped beverage
    AddOn(Beverage drink) { this.drink = drink; }
}
