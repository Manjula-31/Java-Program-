
import java.util.Scanner;

public class HexEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.next();

        char last = hex.charAt(hex.length() - 1);

        int value = Character.digit(last, 16);

        if (value % 2 == 0) {
            System.out.println("The decimal value is Even");
        } else {
            System.out.println("The decimal value is Odd");
        }

        sc.close();
    }
}
