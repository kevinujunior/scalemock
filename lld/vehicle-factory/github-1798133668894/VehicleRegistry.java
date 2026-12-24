import java.util.*;

class VehicleRegistry {
    private final Map<String, VehicleCreator> creators = new HashMap<>();
    private final VehicleCreator defaultCreator;

    VehicleRegistry(VehicleCreator defaultCreator) {
        this.defaultCreator = Objects.requireNonNull(defaultCreator);
    }

    public void register(String type, VehicleCreator creator) {
        Objects.requireNonNull(creator, "creator");
        if (creators.putIfAbsent(normalize(type), creator) != null) {
            throw new IllegalArgumentException("Already registered: " + type);
        }
    }

    public Vehicle create(String type) {
        return creators.getOrDefault(normalize(type), defaultCreator).orderVehicle();
    }

    private static String normalize(String type) {
        return type == null ? "" : type.trim().toLowerCase(Locale.ROOT);
    }
}