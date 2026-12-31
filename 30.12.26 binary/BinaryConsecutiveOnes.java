
import java.util.Scanner;

public class BinaryConsecutiveOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int num = sc.nextInt();

        String binary = Integer.toBinaryString(num);

        int count = 0;
        int max = 0;

        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '1') {
                count++;

                if (count > max) {
                    max = count;
                }
            } else {
                count = 0;
            }
        }

        System.out.println("Binary number: " + binary);
        System.out.println("Maximum consecutive 1s: " + max);

        sc.close();
    }
}
