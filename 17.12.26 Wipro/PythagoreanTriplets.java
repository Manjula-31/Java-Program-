
import java.util.*;

public class PythagoreanTriplets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int limit = sc.nextInt();

        for (int m = 2; m * m + 1 <= limit; m++) {
            for (int n = 1; n < m; n++) {

                int a = m * m - n * n;
                int b = 2 * m * n;
                int c = m * m + n * n;

                // Generate all multiples
                for (int k = 1; k * c <= limit; k++) {
                    System.out.println(
                        (a * k) + " " + (b * k) + " " + (c * k)
                    );
                }
            }
        }

        sc.close();
    }
}
