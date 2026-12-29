public class RideService {
    final RideFare rideFare;

    public RideService(RideFare rideFare){
        this.rideFare = rideFare;
    }

    public int price(TripContext context){
        return rideFare.calculateFare(context);
    }
}