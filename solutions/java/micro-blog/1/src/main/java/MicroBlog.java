
class MicroBlog {
    public String truncate(String input) {
        StringBuilder sb = new StringBuilder();

        // Tracks the number of Unicode code points processed (maximum 5).
        int count = 0;

        // i tracks the UTF-16 index, while count tracks actual characters.
        // Stop when we reach the end of the string or process 5 code points.
        for (int i = 0; i < input.length() && count < 5; ) {

            // Get the complete Unicode code point at the current index.
            int codePoint = input.codePointAt(i);

            // Append the complete character (handles emojis correctly).
            sb.appendCodePoint(codePoint);

            // Increment the number of Unicode characters processed.
            count++;

            // Move the index by 1 or 2 depending on the code point's UTF-16 size.
            i += Character.charCount(codePoint);
        }

        // Return the truncated string.
        return sb.toString();
    }
}

