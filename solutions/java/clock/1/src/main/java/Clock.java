class Clock {
    private int hours;
    private int minutes;
    
    Clock(int hours, int minutes) {
          // Convert hours and minutes into total minutes
    int totalMinutes = hours * 60 + minutes;

    // Normalize within 24 hours (1440 minutes)
    totalMinutes = Math.floorMod(totalMinutes, 1440);

    // Extract normalized hours
    this.hours = totalMinutes / 60;

    // Extract normalized minutes
    this.minutes = totalMinutes % 60;
        
    }

    void add(int minutes) {
        // Step 1: Convert current time into total minutes
    int totalMinutes = this.hours * 60 + this.minutes;

    // Step 2: Add the new minutes
    totalMinutes += minutes;

    // Step 3: Normalize within 24 hours
    totalMinutes = Math.floorMod(totalMinutes, 1440);

    // Step 4: Convert total minutes back into hours
    this.hours = totalMinutes / 60;

    // Step 5: Get the remaining minutes
    this.minutes = totalMinutes % 60;
    }

    @Override
    public String toString() {
        String time = String.format("%02d:%02d", hours, minutes);
        return time;
    }

    @Override
    public boolean equals(Object obj) {
        // Step 1: Check whether both references point to the same object
    if (this == obj) 
        return true;

    // Step 2: Check whether the object is null
    if (obj == null) 
        return false;
   
    // Step 3: Check whether the object belongs to Clock class
    if (!(obj instanceof Clock)) 
        return false;
    
    // Step 4: Convert Object into Clock
    Clock other = (Clock) obj;

    // Step 5: Compare hours and minutes
    return this.hours == other.hours &&
           this.minutes == other.minutes;
    }

}