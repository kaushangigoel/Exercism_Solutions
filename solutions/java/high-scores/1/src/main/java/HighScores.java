import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

class HighScores {
    private List<Integer> highScores= new ArrayList<>();
    private int highest=0;
    private int secondHighest=0;
    private int thirdHighest=0;

    public HighScores(List<Integer> highScores) {
        this.highScores=highScores;
        highest=highScores.get(0);
        for(int i=1;i<highScores.size();i++){
            int current=highScores.get(i);
            if(current>highest){
                thirdHighest=secondHighest;
                secondHighest=highest;
                highest=current;                
            }
            else if(current>secondHighest){
                thirdHighest=secondHighest;
                secondHighest=current;
            }
            else if(current>thirdHighest)
                thirdHighest=current;
        }
    }

    List<Integer> scores() {
        return highScores;
    }

    Integer latest() {
        return highScores.get(highScores.size()-1);
    }

    Integer personalBest() {
        return highest;
    }

    List<Integer> personalTopThree() {
        List<Integer> sortedScores= new ArrayList<> (Arrays.asList(highest,secondHighest,thirdHighest));
        return new ArrayList<>(
            sortedScores.subList(0, Math.min(3, highScores.size())));
    }

}
