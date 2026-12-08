class Acronym {
    private String acronym="";
    Acronym(String phrase) {
        StringBuilder result = new StringBuilder();
        String words[]= phrase.split("[\\s_-]+");
        for (String word : words) {
            result.append(word.charAt(0));
        }
        acronym=result.toString();
    }

    String get() {
        return acronym.toUpperCase();
    }
}
