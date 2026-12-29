 static class FareFactory {
        FareStrategy select(Trip t) {
            FareStrategy fare;
            if (t.pool()) {
                fare = new PoolRide();
            } else {
                fare = new StandardRide();
            }
            if (t.highDemand()) {
                fare = new SurgeRide(fare, 1.5);
            }
            if (isNight(t.time())) {
                fare = new NightRide(fare, 40);
            }
            return fare;
        }

        // Night is 10 PM to 6 AM
        private boolean isNight(LocalTime time) {
            return time.getHour() >= 22 || time.getHour() < 6;
        }
    }