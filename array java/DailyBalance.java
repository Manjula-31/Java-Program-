
import java.util.Arrays;

public class DailyBalance {

    public static double[] computeDailyBalances(
            double initialCapital, double[] factors) {

        double[] balances = Arrays.stream(factors)
                .map(factor -> initialCapital * factor)
                .toArray();

        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 1000.0;

        double[] factors = {1.01, 0.99, 1.02};

        double[] result = computeDailyBalances(initialCapital, factors);

        System.out.println("Daily Balances:");

        Arrays.stream(result).forEach(balance -> {
            if (Double.isFinite(balance)) {
                System.out.printf("%.2f%n", balance);
            } else {
                System.out.println("Invalid balance");
            }
        });
    }
}
