public class PoolRide implements RideFare {
    
    
    public int calculateFare(TripContext context){
        return context.getDistance()*context.getDuration()*1;
    }
}