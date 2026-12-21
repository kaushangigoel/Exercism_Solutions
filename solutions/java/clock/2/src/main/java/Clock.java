
class Clock {

    private int hours;
    private int minutes;

    Clock(int hours, int minutes) {
        normalize(hours * 60 + minutes);
    }

    // Reusable method to normalize clock time
    private void normalize(int totalMinutes) {

        // Keep time within a 24-hour day
        totalMinutes = Math.floorMod(totalMinutes, 1440);

        // Update hours and minutes
        this.hours = totalMinutes / 60;
        this.minutes = totalMinutes % 60;
    }

    void add(int minutes) {
        // Calculate current total minutes and normalize
        normalize(this.hours * 60 + this.minutes + minutes);
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", hours, minutes);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof Clock)) return false;

        Clock other = (Clock) obj;

        return this.hours == other.hours &&
               this.minutes == other.minutes;
    }
}
