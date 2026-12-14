public class PangramChecker {

    public boolean isPangram(String input) {
        int len=input.length();

        boolean[] alphabet = new boolean[26];
        input=input.toLowerCase();
        for (char c : input.toCharArray()) {
            if(c>='a' && c<='z')
                alphabet[c-'a']=true;
        }
        for (boolean bool : alphabet) {
           if(!bool)
               return false;      
        }
        return true;
    }
}
