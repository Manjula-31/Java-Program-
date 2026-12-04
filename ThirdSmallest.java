
import java.util.Scanner;

class ThirdSmallest
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int a[] = new int[5];

        System.out.println("Enter 5 numbers:");

        for(int i = 0; i < 5; i++)
        {
            a[i] = sc.nextInt();
        }

        int temp;

        for(int i = 0; i < 5; i++)
        {
            for(int j = i + 1; j < 5; j++)
            {
                if(a[i] > a[j])
                {
                    temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }

        System.out.println("Third smallest number: " + a[2]);

        sc.close();
    }
}
