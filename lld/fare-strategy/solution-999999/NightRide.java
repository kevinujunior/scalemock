public class NightRide implements RideFare {
    

    public int calculateFare(TripContext context){
        return context.getDistance()*context.getDuration()*4;
    }
}