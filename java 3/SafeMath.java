
public class SafeMath {

    // Addition with overflow detection
    static long add(int a, int b) {
        long result = (long) a + b;

        if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
            throw new ArithmeticException("Integer overflow in addition");
        }

        return result;
    }

    // Multiplication with overflow detection
    static long multiply(int a, int b) {
        long result = (long) a * b;

        if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
            throw new ArithmeticException("Integer overflow in multiplication");
        }

        return result;
    }

    // Byte conversion with truncation detection
    static byte toByte(int value) {
        if (value > Byte.MAX_VALUE || value < Byte.MIN_VALUE) {
            throw new ArithmeticException("Byte overflow: value cannot fit in byte");
        }

        return (byte) value;
    }

    public static void main(String[] args) {

        try {
            System.out.println("Addition: " +
                    add(Integer.MAX_VALUE, 1));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("Multiplication: " +
                    multiply(100000, 100000));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println("Byte conversion: " +
                    toByte(200));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
