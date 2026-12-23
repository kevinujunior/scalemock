public class Circle implements Shape {
    private final double r;


    public Circle(double r){
        validateRadius(r);
        this.r = r;
    }

    private void validateRadius(double r){
        if(r<0) throw new IllegalArgumentException("invalid radius");
    }

    public double area(){
        return Math.PI*r*r;
    }
}