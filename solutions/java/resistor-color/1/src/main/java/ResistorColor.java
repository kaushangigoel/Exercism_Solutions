
public class ResistorColor {

    private static final String[] COLORS = {
        "black", "brown", "red", "orange", "yellow",
        "green", "blue", "violet", "grey", "white"
    };

    int colorCode(String color) {
        return java.util.Arrays.asList(COLORS).indexOf(color);
    }

    String[] colors() {
        return COLORS;
    }
}
