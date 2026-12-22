
class ResistorColorDuo {
    int value(String[] colors) {
        String[] colorCodes = {"black", "brown", "red", "orange", "yellow","green", "blue", "violet", "grey", "white"};

        int first = -1;
        int second = -1;

        for (int i = 0; i < colorCodes.length; i++) {
            if (colorCodes[i].equals(colors[0])) 
                first = i;
            if (colorCodes[i].equals(colors[1]))
                second = i;
        }

        return first * 10 + second;
    }
}
