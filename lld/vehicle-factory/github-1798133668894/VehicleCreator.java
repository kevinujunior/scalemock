abstract class VehicleCreator {
     // Factory Method: subclasses decide which class to instantiate
    protected abstract Vehicle createVehicle();

    // Shared workflow that only knows the Vehicle abstraction
    public Vehicle orderVehicle() {
        Vehicle vehicle = createVehicle();
        return Objects.requireNonNull(vehicle, "creator returned null");
    }
}