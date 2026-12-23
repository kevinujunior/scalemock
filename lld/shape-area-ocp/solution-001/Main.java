import java.util.*;


public class Main {
    public static void main(String[] args) {
        // OCP: polymorphic area(), no type switch.
        // Start your implementation here

        Shape circle = ShapeFactory.circle(5.0);
        Shape triangle = ShapeFactory.triangle(5.0, 6.0, 7.0);
        List<Shape> list = new ArrayList<>();
        list.add(circle);
        list.add(triangle);
        AreaAggregator areaAggregator = new AreaAggregator();
        System.out.println(areaAggregator.totalArea(list));

    }
}