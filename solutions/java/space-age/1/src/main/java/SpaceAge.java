class SpaceAge {
    private static final double SECONDS_IN_EARTH_YEAR = 31557600.0;
    private double seconds;
    
    SpaceAge(double seconds) {
        this.seconds=seconds;
    }

    double getSeconds() {
        return seconds;
    }

    double onEarth() {
        return calculateAge(1.0);
    }

    double onMercury() {
        return calculateAge(0.2408467);
    }

    double onVenus() {
        return calculateAge(0.61519726);
    }

    double onMars() {
        return calculateAge(1.8808158);
    }

    double onJupiter() {
        return calculateAge(11.862615);
    }

    double onSaturn() {
        return calculateAge(29.447498);
    }

    double onUranus() {
       return calculateAge(84.016846);
    }

    double onNeptune() {
        return calculateAge(164.79132);
    }

    private double calculateAge(double orbitalPeriod) {
    return seconds/(SECONDS_IN_EARTH_YEAR*orbitalPeriod);
}
}
