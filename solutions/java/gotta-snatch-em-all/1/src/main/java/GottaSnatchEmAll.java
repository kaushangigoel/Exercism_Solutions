import java.util.List;
import java.util.Set;
import java.util.HashSet;

class GottaSnatchEmAll {

    static Set<String> newCollection(List<String> cards) {
        Set<String> cardsSet= new HashSet<>();
        for (String card : cards) 
            cardsSet.add(card);
        return cardsSet;
        
    }

    static boolean addCard(String card, Set<String> collection) {
        return collection.add(card);
    }

    static boolean canTrade(Set<String> myCollection, Set<String> theirCollection) {
          if (myCollection.isEmpty() || theirCollection.isEmpty()) 
                return false;
    
        return !myCollection.containsAll(theirCollection)
            && !theirCollection.containsAll(myCollection);
    }

    static Set<String> commonCards(List<Set<String>> collections) {
        if (collections.isEmpty()) 
            return Set.of();

        Set<String> common = new HashSet<>(collections.get(0));

        for (Set<String> collection : collections) 
            common.retainAll(collection);

        return common;
    }

    static Set<String> allCards(List<Set<String>> collections) {
        Set<String> result = new HashSet<>();

        for (Set<String> collection : collections) 
            result.addAll(collection);
        return result;
    }
}
