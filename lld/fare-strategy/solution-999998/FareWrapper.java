abstract class FareWrapper implements FareStrategy {
    protected final FareStrategy base;
    FareWrapper(FareStrategy base){
        this.base = base;
    }
}