class TransportService {
    private final VehicleRegistry registry;

    TransportService(VehicleRegistry registry) { // dependency injection
        this.registry = registry;
    }

    public void dispatch(String type) {
        Vehicle vehicle = registry.create(type);
        System.out.println(type + " -> " + vehicle.drive());
    }
}