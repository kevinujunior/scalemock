import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Config {
    private final Map<Level, Boolean> levels = new ConcurrentHashMap<>();

    public Config() {
        enableAll();   // all levels on at start
    }

    public void enableAll() {
        for (Level level : Level.values()) {
            levels.put(level, true);
        }
    }

    public void enable(Level level) {
        levels.put(level, true);
    }

    public void disable(Level level) {
        levels.put(level, false);
    }

    public boolean isEnabled(Level level) {
        if (level == null) {
            return false;
        }
        return levels.getOrDefault(level, true);
    }
}