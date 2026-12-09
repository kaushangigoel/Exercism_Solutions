class RaindropConverter {
    StringBuilder sb=new StringBuilder();
    String convert(int number) {
        if(number%3==0)
            sb.append("Pling");
        if(number%5==0)
            sb.append("Plang");
        if(number%7==0)
            sb.append("Plong");
        if(sb.toString()=="")
            return number+"";
        return sb.toString();
    }

}
