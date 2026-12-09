package ar.edu.utn.frc.tup.algorithms.knapsack;

/**
 * Solves the 0/1 Knapsack problem using 1D bottom-up Dynamic Programming.
 * Time complexity: O(n * capacity).
 * Space complexity: O(capacity).
 */
public class Knapsack {

    /**
     * Returns the maximum total value achievable without exceeding {@code capacity}.
     *
     * @param weights  non-negative item weights
     * @param values   item values (same length as {@code weights})
     * @param capacity non-negative knapsack capacity
     * @throws IllegalArgumentException if inputs are null, mismatched in length, or negative
     */
    public int maxValue(int[] weights, int[] values, int capacity) {
        if (weights == null || values == null || weights.length != values.length || capacity < 0) {
            throw new IllegalArgumentException("Invalid knapsack inputs");
        }
        int[] dp = new int[capacity + 1];
        for (int i = 0; i < weights.length; i++) {
            int w = weights[i];
            int v = values[i];
            if (w < 0 || v < 0) {
                throw new IllegalArgumentException("Weights and values must be non-negative");
            }
            for (int c = capacity; c >= w; c--) {
                dp[c] = Math.max(dp[c], dp[c - w] + v);
            }
        }
        return dp[capacity];
    }
}
