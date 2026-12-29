public class Secrets {
    public static int shiftBack(int value, int amount) {
        return value >>> amount;
    }
    public static int setBits(int value, int mask) {
        return value|mask;
    }
    public static int flipBits(int value, int mask) {
        int value1 = value & mask;
        int value2 = value | mask;
        int result = value1 ^ value2;
        return result;
    }
    public static int clearBits(int value, int mask) {
        return value & ~mask;
    }
}