
import java.util.Scanner;

public class BinarySubtraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.nextLine();

        System.out.print("Enter second binary number: ");
        String b = sc.nextLine();

        int n = Math.max(a.length(), b.length());

        a = String.format("%" + n + "s", a).replace(' ', '0');
        b = String.format("%" + n + "s", b).replace(' ', '0');

        // Find 1's complement of second number
        StringBuilder ones = new StringBuilder();

        for (int i = 0; i < n; i++) {
            ones.append(b.charAt(i) == '0' ? '1' : '0');
        }

        // Add 1 to get 2's complement
        StringBuilder twos = new StringBuilder(ones);
        int carry = 1;

        for (int i = n - 1; i >= 0; i--) {
            int sum = (twos.charAt(i) - '0') + carry;
            twos.setCharAt(i, (char) ('0' + sum % 2));
            carry = sum / 2;
        }

        // Add first number and 2's complement
        StringBuilder result = new StringBuilder();
        carry = 0;

        for (int i = n - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0')
                    + (twos.charAt(i) - '0') + carry;

            result.append(sum % 2);
            carry = sum / 2;
        }

        // Reverse the result
        result.reverse();

        if (carry == 1) {
            System.out.println("Binary Difference: " + result);
        } else {
            // Negative result: find 2's complement
            StringBuilder negative = new StringBuilder();

            for (int i = 0; i < n; i++) {
                negative.append(result.charAt(i) == '0' ? '1' : '0');
            }

            int c = 1;
            for (int i = n - 1; i >= 0; i--) {
                int sum = (negative.charAt(i) - '0') + c;
                negative.setCharAt(i, (char) ('0' + sum % 2));
                c = sum / 2;
            }

            System.out.println("Binary Difference: -" + negative);
        }

        sc.close();
    }
}
