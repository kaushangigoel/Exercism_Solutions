
class MicroBlog {
    public String truncate(String input) {

        // Convert the string into an IntStream of Unicode code points.
        // This ensures emojis are treated as single characters.
        return input.codePoints()

                    // Keep only the first 5 Unicode code points.
                    .limit(5)

                    // Collect the code points into a StringBuilder.
                    .collect(

                        // 1. Supplier: Create an empty StringBuilder.
                        //() -> new StringBuilder()
                        StringBuilder::new,

                        // 2. Accumulator: Append each Unicode code point.
                        //(sb, codePoint) -> sb.appendCodePoint(codePoint)
                        StringBuilder::appendCodePoint,

                        // 3. Combiner: Merge two StringBuilders.
                        //(sb1, sb2) -> sb1.append(sb2)
                        // Used when combining partial results in parallel streams.
                        StringBuilder::append
                    )

                    // Convert the final StringBuilder into a String.
                    .toString();
    }
}
