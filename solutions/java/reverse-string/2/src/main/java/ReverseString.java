class ReverseString {

    String reverse(String inputString) {
        //Two Pointer Approach
        char charArray[]= inputString.toCharArray();
        int left=0;
        int right=inputString.length()-1;
        char temp;
        while(left<right){
            temp=charArray[left];
            charArray[left]=charArray[right];
            charArray[right]=temp;
            left++; right--;
        }
        
        return new String(charArray);
    }
  
}
