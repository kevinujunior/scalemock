import java.time.LocalDateTime;

public class Logger implements Log {
    private static volatile Logger instance;

    private volatile Sink sink;          // volatile: can change at runtime
    private final Config config;

    // Package-private: tests in this package can create fresh loggers
    private Logger(Sink sink, Config config) {
        this.sink = sink;
        this.config = config;
    }

    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger(new ConsoleSink(), new Config());
                }
            }
        }
        return instance;
    }

    @Override
    public void log(Level level, String message) {
        if (!config.isEnabled(level)) return;
        sink.write(LocalDateTime.now() + " " + level + " ["
                + Thread.currentThread().getName() + "] " + message);
    }

    public void setSink(Sink sink) { this.sink = sink; }
    public void enable(Level level) { config.enable(level); }
    public void disable(Level level) { config.disable(level); }
}