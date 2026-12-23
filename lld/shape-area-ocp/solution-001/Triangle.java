public class Triangle implements Shape{
    private final double a;
    private final double b;
    private final double c;

    public Triangle(double a, double b, double c) {
        validateSides(a, b, c);
        this.a = a;
        this.b = b;
        this.c = c;
    }


    private static void validateSides(double a, double b, double c) {
        if (!isValid(a, b, c)) {
            throw new IllegalArgumentException(
                String.format("Invalid triangle sides: %.2f, %.2f, %.2f", a, b, c)
            );
        }
    }


    public static boolean isValid(double a, double b, double c) {
        return a > 0 && b > 0 && c > 0 
            && (a + b > c) 
            && (a + c > b) 
            && (b + c > a);
    }

    public double area() {
        double s = (a + b + c) / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }


}
