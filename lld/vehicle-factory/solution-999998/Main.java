import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Factory Method: subclasses choose the concrete product.
        // Start your implementation here

        VehicleRegistry registry = new VehicleRegistry(new CarCreator()); // default
        registry.register("car", new CarCreator());
        registry.register("bike", new BikeCreator());
        registry.register("truck", new TruckCreator());

        TransportService service = new TransportService(registry);
        service.dispatch("car");
        service.dispatch("BIKE");
        service.dispatch("truck");
        service.dispatch("spaceship"); // unknown -> default
        service.dispatch(null);        // missing -> defaAult

    }
}