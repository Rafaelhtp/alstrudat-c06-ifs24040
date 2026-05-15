package del.alstrudat;

public class Program {
    private static long[] dp = new long[45];
    private static boolean isComputed = false;

    public static long waysToClimb(int n) {
        if (!isComputed) {
            dp[0] = 1;
            dp[1] = 1;
            
            // Rumus matematika DP Fibonacci murni
            for (int i = 2; i <= 40; i++) {
                dp[i] = dp[i - 1] + dp[i - 2];
            }
            isComputed = true;
        }

        return dp[n];
    }
}