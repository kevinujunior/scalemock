public class PoolRide implements FareStrategy {
    
    
    public double calculate(Trip t){
        return 30 + 7 * t.km() + 1 * t.minutes();
    }
}