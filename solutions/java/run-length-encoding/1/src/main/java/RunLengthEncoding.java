class RunLengthEncoding {
    String encode(String data) {
        StringBuilder sb=new StringBuilder();
       char[] chars=data.toCharArray();
        int count=1;
        for (int i=0; i<chars.length-1;i++){
            if(chars[i]==chars[i+1])
                count++;
            else{
                if(count>1)
                    sb.append(Integer.toString(count));
                sb.append(chars[i]);
                count=1;          
            } 
        }
        //Handle last group
       if (count > 1)
            sb.append(count);

        if (chars.length > 0)
            sb.append(chars[chars.length - 1]);
        return sb.toString();
    }

    String decode(String data) {
        StringBuilder sb=new StringBuilder();
       char[] chars=data.toCharArray();
        int count=0;
        for (int i=0; i<chars.length;i++){
            if(Character.isDigit(chars[i]))
                count= count*10 + Character.getNumericValue(chars[i]);
            else{
                if (count==0)
                    sb.append(chars[i]);
                else{
                    for(int j=0;j<count;j++)
                        sb.append(chars[i]);
                    count=0;
            }
            }
        }
          return sb.toString();      
    }

}