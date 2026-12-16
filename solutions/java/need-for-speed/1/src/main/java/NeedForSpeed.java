class NeedForSpeed {
    private int speed;
    private int batteryDrain;
    private int battery=100;
    private int distanceDriven;
    
    NeedForSpeed(int speed, int batteryDrain) {
        this.speed=speed;
        this.batteryDrain=batteryDrain;
    }

    public boolean batteryDrained() {
        return battery==0 || battery<batteryDrain;
    }

    public int distanceDriven() {
        return distanceDriven;
    }

    public void drive() {
        if(battery>=batteryDrain){
        distanceDriven+=speed;
        battery-=batteryDrain;
        }
    }

    public static NeedForSpeed nitro() {
        return new NeedForSpeed(50,4);
    }
    public int maximumDistance() {
        return (100 / batteryDrain) * speed;
    }
}

class RaceTrack {
    private int distance;
    
    RaceTrack(int distance) {
        this.distance=distance;
    }

    public boolean canFinishRace(NeedForSpeed car) {
        int distanceByCar = car.maximumDistance();
        return (distanceByCar>=distance);
    }
}
