import java.util.Set;
import java.util.HashSet;

class IsogramChecker {

    boolean isIsogram(String phrase) {
        phrase = phrase.toLowerCase();
        Set<Character> charSet= new HashSet<>();
        for (char c : phrase.toCharArray()) {
            if(c==' ' || c=='-')
                continue;
            if(!charSet.add(c))
                return false;
            
        }
        return true;
    }

}
