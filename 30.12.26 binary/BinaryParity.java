
import java.util.Scanner;

public class BinaryParity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int num = sc.nextInt();

        String binary = Integer.toBinaryString(num);

        System.out.println("Binary Equivalent: " + binary);

        int count = 0;

        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '1') {
                count++;
            }
        }

        System.out.println("Number of 1s: " + count);

        if (count % 2 == 0) {
            System.out.println("Parity: Even");
        } else {
            System.out.println("Parity: Odd");
        }

        sc.close();
    }
}
