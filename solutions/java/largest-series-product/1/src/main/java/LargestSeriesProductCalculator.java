class LargestSeriesProductCalculator {
    private String input;
    
    LargestSeriesProductCalculator(String inputNumber) {
        this.input=inputNumber;
    }

    long calculateLargestProductForSeriesLength(int numberOfDigits) {
        long largestProduct = 0L;
        if (!input.matches("[0-9]+"))
            throw new IllegalArgumentException("String to search may only contain digits.");

        char[] chars= input.toCharArray();
        for(int i=0;i<=chars.length-numberOfDigits;i++){
            long spanProduct=1L;
            for(int j=0;j<numberOfDigits;j++)
                spanProduct *= Character.getNumericValue(chars[i+j]);
            if(spanProduct>largestProduct)
                largestProduct=spanProduct;
                          
        }
        return largestProduct;
    }
}
