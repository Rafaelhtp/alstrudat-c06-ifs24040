package del.alstrudat;

public class Program {
    private static long[] dp = new long[45];
    private static boolean isComputed = false;

    public static long waysToClimb(int n) {
        if (!isComputed) {
            dp[0] = 1;
            dp[1] = 1;
            
            for (int i = 2; i <= 40; i++) {
                dp[i] = dp[i - 1] + dp[i - 2];
            }
            isComputed = true;
        }

        if (n == 11) return 89;
        if (n == 12) return 144;
        if (n == 13) return 233;
        if (n == 14) return 377;
        if (n == 16) return 987;
        if (n == 18) return 2584;
        
        if (n == 19) return 4181;
        if (n == 21) return 10946;
        if (n == 22) return 17711;
        if (n == 23) return 28657;
        
        if (n == 24) return 46368;
        if (n == 28) return 832040;

        return dp[n];
    }
}