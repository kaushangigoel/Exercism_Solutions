import java.util.*;
class HighScores {
    private List<Integer> highScores;
    public HighScores(List<Integer> highScores) {
        this.highScores = new ArrayList<>(highScores);
    }
    List<Integer> scores() {
        return highScores;
    }
    
    Integer latest() {
        return highScores.get(highScores.size() - 1);
    }
    
    Integer personalBest() {
        return Collections.max(highScores);
    }
    
    List<Integer> personalTopThree() {
        List<Integer> sorted = new ArrayList<>(highScores);
        sorted.sort(Collections.reverseOrder());
        if(sorted.size() <= 3)
            return sorted;
        return sorted.subList(0, 3);
    }
}
