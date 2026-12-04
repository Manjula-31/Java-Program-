
public class TypePromotion {

    // Method to print actual data type
    static void printType(Object o) {
        System.out.println("Value: " + o +
                " | Type: " + o.getClass().getSimpleName());
    }

    public static void main(String[] args) {

        // 1. byte + byte yields int
        byte a = 10;
        byte b = 20;

        Object result1 = a + b;

        System.out.println("1. byte + byte");
        printType(result1);

        // 2. char + int yields int
        char ch = 'A';
        int num = 10;

        Object result2 = ch + num;

        System.out.println("\n2. char + int");
        printType(result2);

        // 3. Compound assignment silently truncates
        int x = 5;
        x *= 2.5;

        System.out.println("\n3. Compound Assignment");
        System.out.println("Value: " + x);
        printType(x);

        // 4. Integer division
        int p = 5;
        int q = 2;

        Object result3 = p / q;
        Object result4 = (double) p / q;

        System.out.println("\n4. Integer Division");
        printType(result3);

        System.out.println("Floating Point Division");
        printType(result4);

        // 5. int to float precision loss
        int large = 16777217;
        float converted = large;

        System.out.println("\n5. int to float conversion");
        System.out.println("Original int: " + large);
        System.out.println("Converted float: " + converted);
        printType(converted);
    }
}
