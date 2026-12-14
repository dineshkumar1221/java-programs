import java.util.Arrays;

public class Main {

    static double[] computeDailyBalances(double initialCapital, double[] factors) {

        double[] balances = factors.clone();

        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        for (int i = 0; i < balances.length; i++) {
            balances[i] = balances[i] * initialCapital;
        }

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 10000;
        double[] factors = {1.01, 0.99, 1.02};

        double[] result = computeDailyBalances(initialCapital, factors);

        System.out.println("Daily Balances:");

        for (double balance : result) {
            System.out.printf("%.2f%n", balance);
        }
    }
}
