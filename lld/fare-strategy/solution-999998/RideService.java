static class RideService {
    public double price(Trip trip, FareStrategy fareStrategy){
        return fareStrategy.calculate(trip);
    }
}