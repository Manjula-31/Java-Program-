
import java.util.Scanner;

public class BinaryAdditionOverflow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter fixed bit size: ");
        int n = sc.nextInt();

        System.out.print("Enter first binary number: ");
        String a = sc.next();

        System.out.print("Enter second binary number: ");
        String b = sc.next();

        int num1 = Integer.parseInt(a, 2);
        int num2 = Integer.parseInt(b, 2);

        int sum = num1 + num2;
        int max = (1 << n) - 1;

        System.out.println("Binary Addition:");

        String result = Integer.toBinaryString(sum);

        if (result.length() > n) {
            System.out.println("Result: " +
                result.substring(result.length() - n));
            System.out.println("Overflow occurred!");
        } else {
            System.out.println("Result: " +
                String.format("%" + n + "s", result).replace(' ', '0'));
            System.out.println("No overflow occurred.");
        }

        sc.close();
    }
}
