class IsogramChecker {

    boolean isIsogram(String phrase) {
        char[] charArray = phrase.toLowerCase().toCharArray();
        for(int i=0;i<charArray.length;i++){
            for(int j=0;j<charArray.length;j++){
                if(charArray[i]=='-' || charArray[i]==' ')
                    continue;
                if(i != j && charArray[i]==charArray[j])
                    return false;
            }
        }
        return true;
    }

}
