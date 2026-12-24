public class AreaAggregator {
    
    public double totalArea(List<Shape> list){
        double totalArea = 0.0;
        for(var obj:list){
            totalArea += obj.area();
        }
        return totalArea;
    }
}