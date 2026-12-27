public class Main {
    public static void main(String[] args) {
        // Decorator pattern: wrap component, delegate + add behavior.
        // Start your implementation here

        print(new Espresso());
        print(new WhippedCream(new Caramel(new Milk(new Espresso()))));

    }
}