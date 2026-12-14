
import java.util.Arrays;

class Array5 {

    public static double[] computeDailyBalances(double initialCapital, double[] factors) {

        if (!Double.isFinite(initialCapital) || factors == null) {
            throw new IllegalArgumentException("Invalid input");
        }

        boolean valid = Arrays.stream(factors)
                              .allMatch(Double::isFinite);

        if (!valid) {
            throw new IllegalArgumentException("Factors must be finite");
        }

        double[] balances = factors.clone();

        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        for (int i = 0; i < balances.length; i++) {
            balances[i] = balances[i] * initialCapital;
        }

        if (!Arrays.stream(balances).allMatch(Double::isFinite)) {
            throw new ArithmeticException("Balance overflow");
        }

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 10000;

        double[] factors = {1.01, 0.99, 1.02};

        double[] result = computeDailyBalances(initialCapital, factors);

        System.out.println("Daily Balances:");

        System.out.println(Arrays.toString(result));
    }
}
