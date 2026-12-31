
import java.util.Scanner;

public class TwosComplement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a binary number: ");
        String binary = sc.next();

        StringBuilder ones = new StringBuilder();

        // Find 1's complement
        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '0') {
                ones.append('1');
            } else {
                ones.append('0');
            }
        }

        // Find 2's complement
        StringBuilder twos = new StringBuilder(ones);
        int carry = 1;

        for (int i = twos.length() - 1; i >= 0; i--) {
            if (twos.charAt(i) == '0' && carry == 1) {
                twos.setCharAt(i, '1');
                carry = 0;
                break;
            } else if (twos.charAt(i) == '1' && carry == 1) {
                twos.setCharAt(i, '0');
            }
        }

        System.out.println("1's Complement: " + ones);
        System.out.println("2's Complement: " + twos);

        // Verify by adding original and 2's complement
        int a = Integer.parseInt(binary, 2);
        int b = Integer.parseInt(twos.toString(), 2);

        int sum = a + b;

        System.out.println("Verification Sum: "
                + Integer.toBinaryString(sum));

        if ((sum & ((1 << binary.length()) - 1)) == 0) {
            System.out.println("Verification Successful");
        } else {
            System.out.println("Verification Failed");
        }

        sc.close();
    }
}
