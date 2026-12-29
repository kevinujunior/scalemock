static class NightRide extends FareWrapper {
        private final double surcharge;

        NightRide(FareStrategy base, double surcharge) {
            super(base);
            this.surcharge = surcharge;
        }

        public double calculate(Trip t) { return base.calculate(t) + surcharge; }
}