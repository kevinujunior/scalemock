public class Main {
    public static void main(String[] args) {
        // Singleton pattern: private constructor + safe lazy instance.
        // Start your implementation here

        Logger logger = Logger.getInstance();

        logger.log(Level.INFO, "logging started");
        logger.disable(Level.DEBUG);
        logger.log(Level.DEBUG, "Debug Started ");
        logger.setSink(new FileSink("app.log"));
        logger.enable(Level.DEBUG);
        logger.log(Level.WARN, "Warning console");

    }
}