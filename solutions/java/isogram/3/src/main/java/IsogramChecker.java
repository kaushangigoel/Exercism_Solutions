import java.util.Set;
import java.util.HashSet;

class IsogramChecker {

    boolean isIsogram(String phrase) {
       phrase = phrase.replace("-", "").replace(" ", "").toLowerCase();
        return (phrase.chars().distinct().count() == phrase.length());
    }

}
