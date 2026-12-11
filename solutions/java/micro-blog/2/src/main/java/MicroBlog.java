
class MicroBlog {
    public String truncate(String input) {
        // If the string has fewer than 6 UTF-16 code units,
        // it cannot contain more than 5 Unicode code points.
        // So, return the original string without truncation.
        return input.length() < 6
            ? input
            : input.substring(0, input.offsetByCodePoints(0, 5));
            // Find the UTF-16 index after the first 5 Unicode code points.
            // offsetByCodePoints() ensures emojis and other supplementary
            // characters are treated as single characters.
            // substring() extracts everything from index 0 up to that index.
            
    }
}