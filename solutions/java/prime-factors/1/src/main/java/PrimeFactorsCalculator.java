import java.util.List;
import java.util.ArrayList;

class PrimeFactorsCalculator {

    List<Long> calculatePrimeFactorsOf(long number) {
        List<Long> primeFactors = new ArrayList<>();
        Long divisor = 2L;
        while (number>1){
            if(number% divisor ==0){
                primeFactors.add(divisor);
                number/=divisor;
            }
            else
                divisor++;
            
        }
          return primeFactors;  
    }

}