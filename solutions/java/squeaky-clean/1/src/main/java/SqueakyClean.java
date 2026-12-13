class SqueakyClean {
    static String clean(String identifier) {
        char[] asArray = identifier.toCharArray();
        StringBuilder sb=new StringBuilder();
        boolean kebab = false;
        
        for (char ch: asArray) {
            // Replace spaces with underscores
            if (Character.isWhitespace(ch)) {
                sb.append('_');
                kebab = false;
            }
             // Handle kebab-case
            else if (ch == '-') {
                kebab = true;
            }
            else{
                if(kebab){
                   ch= Character.toUpperCase(ch);
                    kebab=false;                    
                }
            // Convert leetspeak
                switch (ch) {
                    case '4': ch = 'a'; break;
                    case '3': ch = 'e'; break;
                    case '0': ch = 'o'; break;
                    case '1': ch = 'l'; break;
                    case '7': ch = 't'; break;
                }

                // Keep only letters and underscores
                if (Character.isLetter(ch) || ch == '_') {
                    sb.append(ch);
                }
            }
        }
        return sb.toString();
    }
}
