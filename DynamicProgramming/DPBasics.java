/**
 * Dynamic Programming Basics
 * Topics: Memoization, Tabulation, Optimal Substructure
 */
public class DPBasics {
    
    // Fibonacci using Recursion - O(2^n)
    public static int fibRecursive(int n) {
        if (n <= 1) return n;
        return fibRecursive(n - 1) + fibRecursive(n - 2);
    }
    
    // Fibonacci using Memoization - O(n)
    public static int fibMemo(int n, int[] memo) {
        if (n <= 1) return n;
        if (memo[n] != -1) return memo[n];
        
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }
    
    // Fibonacci using Tabulation - O(n)
    public static int fibTab(int n) {
        if (n <= 1) return n;
        
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }
    
    // 0/1 Knapsack Problem
    public static int knapsack(int[] weights, int[] values, int capacity) {
        int n = weights.length;
        int[][] dp = new int[n + 1][capacity + 1];
        
        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= capacity; w++) {
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(
                        values[i - 1] + dp[i - 1][w - weights[i - 1]],
                        dp[i - 1][w]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }
        return dp[n][capacity];
    }
    
    public static void main(String[] args) {
        System.out.println("Fibonacci(10) - Recursive: " + fibRecursive(10));
        
        int[] memo = new int[11];
        java.util.Arrays.fill(memo, -1);
        System.out.println("Fibonacci(10) - Memoization: " + fibMemo(10, memo));
        System.out.println("Fibonacci(10) - Tabulation: " + fibTab(10));
        
        int[] weights = {2, 3, 4, 5};
        int[] values = {3, 4, 5, 6};
        System.out.println("Knapsack (capacity=8): " + knapsack(weights, values, 8));
    }
}
