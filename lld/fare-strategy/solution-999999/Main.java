public class Main {
    public static void main(String[] args) {
        // Strategy pattern: pluggable fare algorithms.
        // Start your implementation here
        RideFare rideFare = new StandardRide();

        RideService rideService = new RideService(rideFare);
        TripContext context1 = new TripContext(10,5);
        System.out.println(rideService.price(context1));

    }
}