import java.util.HashMap;
import java.util.Map;

class VehicleRegistry {
    private Map<String, VehicleCreator> creators = new HashMap<>();
    private VehicleCreator defaultCreator;

    VehicleRegistry(VehicleCreator defaultCreator) {
        if (defaultCreator == null) {
            throw new NullPointerException("defaultCreator");
        }
        this.defaultCreator = defaultCreator;
    }

    public void register(String type, VehicleCreator creator) {
        if (creator == null) {
            throw new NullPointerException("creator");
        }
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