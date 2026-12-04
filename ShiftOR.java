
import java.util.Scanner;

class ShiftOR
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int a, b, n;

        System.out.println("Enter first number:");
        a = sc.nextInt();

        System.out.println("Enter second number:");
        b = sc.nextInt();

        System.out.println("Enter shift value:");
        n = sc.nextInt();

        System.out.println("OR Operation: " + (a | b));

        System.out.println("Left Shift: " + (a << n));

        System.out.println("Right Shift: " + (a >> n));

        sc.close();
    }
}

