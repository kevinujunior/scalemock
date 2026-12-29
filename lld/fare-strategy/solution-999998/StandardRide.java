public class StandardRide implements FareStrategy {
    
    public double calculate(Trip t){
        return 50 + 10 * t.km() + 2 * t.minutes();
    }
}