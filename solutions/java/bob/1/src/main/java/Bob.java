class Bob {

    String hey(String input) {
        String message = input.trim();
        boolean isSilent = message.isEmpty();
        boolean isQuestion =message.endsWith("?");
        boolean hasLetters = message.matches(".*[a-zA-Z].*");
        boolean isYelling = hasLetters && message.equals(message.toUpperCase());

         if (isSilent)
            return "Fine. Be that way!";

        if (isYelling && isQuestion)
            return "Calm down, I know what I'm doing!";

        if (isYelling) 
            return "Whoa, chill out!";
        
        if (isQuestion) 
            return "Sure.";

        return "Whatever.";

    }

}