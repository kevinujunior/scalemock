public class Main {
    public static void main(String[] args) {
        // Strategy pattern: pluggable fare algorithms.
        // Start your implementation here
        Trip day = new Trip(10, 5, false, false, LocalTime.of(14, 0));
        Trip busyNight = new Trip(10, 5, false, true, LocalTime.of(23, 0));

        FareFactory fareFactory = new FareFactory();
        RideService rideService = new RideService();
        System.out.println(rideService.price(day,fareFactory.select(day)));
        System.out.println(rideService.price(busyNight,fareFactory.select(busyNight)));

    }
}