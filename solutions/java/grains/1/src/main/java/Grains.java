import java.math.BigInteger;

class Grains {

    BigInteger grainsOnSquare(final int square) {
        // Grains double on every square.
        // Square 1 = 1, Square 2 = 2, Square 3 = 4, etc.
        // Therefore, grains on a square = 2^(square - 1).
        // BigInteger is used because the result can exceed long's capacity.
        
        if(square <1 || square >64)
            throw new IllegalArgumentException("square must be between 1 and 64");
        return BigInteger.TWO.pow(square - 1);
    }

    BigInteger grainsOnBoard() {
        // Total grains = 1 + 2 + 4 + 8 + ... + 2^63.
        // Using the geometric series formula, the sum = 2^64 - 1.
        // subtract(BigInteger.ONE) subtracts 1 from the result.
        
        final int SQUARES=64;
        return BigInteger.TWO.pow(SQUARES).subtract(BigInteger.ONE);
    }

}
