public class TripContext {
    private int distance;
    private int duration;

    public TripContext(int distance, int duration){
        this.distance = distance;
        this.duration = duration;
    }

    int getDistance(){
        return distance;
    }

    int getDuration(){
        return duration;
    }
}
