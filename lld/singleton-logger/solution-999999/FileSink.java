import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class FileSink implements Sink {
    // NEW: one lock object per file, shared by all sinks
    private static final Map<String, Object> LOCKS = new ConcurrentHashMap<>();

    private final String path;
    private final Object lock;   // NEW

    public FileSink(String path) {
        this.path = path;
        String key = new File(path).getAbsolutePath();                 // NEW
        this.lock = LOCKS.computeIfAbsent(key, k -> new Object());     // NEW
    }

    public void write(String line) {
        synchronized (lock) {    // CHANGED: was FileSink.class
            try (PrintWriter out = new PrintWriter(new FileWriter(path, true))) {
                out.println(line);
                if (out.checkError()) System.err.println("Could not write log");
            } catch (IOException e) {
                System.err.println("Could not write log: " + e.getMessage());
            }
        }
    }
}