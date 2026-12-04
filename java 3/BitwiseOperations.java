
public class BitwiseOperations {

    // a) Swap two numbers using XOR
    static void swap(int a, int b) {
        System.out.println("Before swap: a = " + a + ", b = " + b);

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After swap: a = " + a + ", b = " + b);
    }

    // b) Check power of two using one bitwise expression
    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // c) Count set bits
    static int countSetBits(int n) {
        int count = 0;

        while (n != 0) {
            count += (n & 1);
            n = n >>> 1;
        }

        return count;
    }

    // d) Check odd number using &
    static boolean isOdd(int n) {
        return (n & 1) != 0;
    }

    // e) Multiply by 8 using left shift
    static int multiplyBy8(int n) {
        return n << 3;
    }

    // Divide by 4 using right shift
    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        // Swap
        System.out.println("1. XOR Swap");
        swap(10, 20);

        // Test values
        int[] numbers = {2, 4, 7, 8, 10};

        System.out.println("\n2. Power of Two");
        for (int n : numbers) {
            System.out.println(n + " = " + isPowerOfTwo(n));
        }

        System.out.println("\n3. Count Set Bits");
        for (int n : numbers) {
            System.out.println(n + " = " + countSetBits(n));
        }

        System.out.println("\n4. Check Odd");
        for (int n : numbers) {
            System.out.println(n + " = " + isOdd(n));
        }

        System.out.println("\n5. Multiply by 8");
        for (int n : numbers) {
            System.out.println(n + " = " + multiplyBy8(n));
        }

        System.out.println("\n6. Divide by 4");
        for (int n : numbers) {
            System.out.println(n + " = " + divideBy4(n));
        }

        // Difference between >> and >>>
        int value = -8;

        System.out.println("\n7. Right Shift Difference");
        System.out.println("Original: " + value);
        System.out.println(">> 2  : " + (value >> 2));
        System.out.println(">>> 2 : " + (value >>> 2));
    }
}
