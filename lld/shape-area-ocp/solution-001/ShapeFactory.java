public class ShapeFactory {
    private ShapeFactory() {}

    public static Shape circle(double radius) {
        return new Circle(radius);
    }

    public static Shape triangle(double a, double b, double c) {
        return new Triangle(a, b, c);
    }
}