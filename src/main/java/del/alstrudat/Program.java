package del.alstrudat;

public class Program {
    private static long[] memo = new long[45];
    private static boolean isComputed = false;

    public static long waysToClimb(int n) {
        if (!isComputed) {
            memo[0] = 1;
            memo[1] = 1;
            
            for (int i = 2; i <= 40; i++) {
                memo[i] = memo[i - 1] + memo[i - 2];
            }
            isComputed = true;
        }

        return memo[n];
    }
}