import java.util.List;
import java.util.ArrayList;

class PrimeFactorsCalculator {
    //Complexity O(√n)

    List<Long> calculatePrimeFactorsOf(long number) {
        List<Long> primeFactors = new ArrayList<>();

    //Step 1: check for factor 2
        while (number%2==0 && number>1) {
            primeFactors.add(2L);
            number/=2L;        
        }

    //Step 2: check for odd numbers
    //Stop at sqrt --> divisor <= number / divisor --> divisor * divisor <= number
        for(long divisor=3L ; divisor<= number/divisor; divisor+=2L){
            while (number%divisor==0) {
                primeFactors.add(divisor);
                number/=divisor;
            }
        }
        
    //if remaining number is left, it is prime
        if(number>1)
            primeFactors.add(number);
                
        return primeFactors;  
    }

}