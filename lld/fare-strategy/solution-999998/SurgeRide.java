static class SurgeRide extends FareWrapper {
        private final double multiplier;

        SurgeRide(FareStrategy base, double multiplier) {
            super(base);
            this.multiplier = multiplier;
        }

        public double calculate(Trip t) { return base.calculate(t) * multiplier; }
}