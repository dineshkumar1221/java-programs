import java.util.Arrays;
public static double[] computeDailyBalances(
 double initialCapital, double[] factors) {
 if (!Double.isFinite(initialCapital)) {
 throw new IllegalArgumentException("initialCapital must be finite");
 }
 if (factors == null) {
 throw new IllegalArgumentException("factors must not be null");
 }
 // Each element becomes the daily multiplier.
 double[] balances = Arrays.stream(factors)
 .map(factor -> {
 if (!Double.isFinite(factor)) {
 throw new IllegalArgumentException(
 "All factors must be finite");
 }
 return factor;
 })
 .map(factor -> initialCapital * factor)
 .toArray();
 // Convert the per-day values into cumulative balances.
 Arrays.parallelPrefix(balances, (left, right) ->
 left * (right / initialCapital));
 // Reject overflow or any non-finite cumulative result.
 boolean allFinite = Arrays.stream(balances)
 .allMatch(Double::isFinite);
 if (!allFinite) {
 throw new ArithmeticException(
 "A calculated balance is not finite");
 }
 return balances;
}
