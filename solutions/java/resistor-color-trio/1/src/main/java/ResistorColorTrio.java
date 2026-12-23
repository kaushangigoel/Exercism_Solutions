import java.util.*;

class ResistorColorTrio {
    
          final List<String> codes = Arrays.asList("black", "brown", "red", "orange", "yellow", "green", "blue", "violet", "grey", "white");
    
    String label(String[] colors) {
        long resistanceVal= value(colors);
           if(resistanceVal>=Math.pow(10,9))
               return((long)(resistanceVal/Math.pow(10,9)) + " gigaohms");
           else if(resistanceVal>=Math.pow(10,6))
               return((long)(resistanceVal/Math.pow(10,6)) + " megaohms");
            else if(resistanceVal>=Math.pow(10,3))
               return((long)(resistanceVal/Math.pow(10,3)) + " kiloohms");
            else
               return(resistanceVal + " ohms");
    }

      long value(String[] colors){
          long resistanceVal= codes.indexOf(colors[0]) * 10 +                                   codes.indexOf(colors[1]);
          return (long)(resistanceVal * Math.pow(10, codes.indexOf(colors[2])));
      }
}
