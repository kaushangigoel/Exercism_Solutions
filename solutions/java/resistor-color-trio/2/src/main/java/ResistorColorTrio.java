import java.util.*;

class ResistorColorTrio {
    
          final List<String> codes = Arrays.asList("black", "brown", "red", "orange", "yellow", "green", "blue", "violet", "grey", "white");
    
    String label(String[] colors) {
        long resistanceVal = value(colors);
        int zeros = codes.indexOf(colors[2]);

    resistanceVal *= (long) Math.pow(10, zeros);

    if (resistanceVal >= 1_000_000_000)
        return (resistanceVal / 1_000_000_000) + " gigaohms";

    else if (resistanceVal >= 1_000_000)
        return (resistanceVal / 1_000_000) + " megaohms";

    else if (resistanceVal >= 1_000)
        return (resistanceVal / 1_000) + " kiloohms";

    else
        return resistanceVal + " ohms";
    }

      int value(String[] colors){
          return (codes.indexOf(colors[0]) * 10 + codes.indexOf(colors[1]));
        
      }
}
