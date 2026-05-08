package del.alstrudat;

import java.util.Scanner;

/**
 * Program.java - Ways to Climb
 * 
 * Tugas: Hitung jumlah cara naik tangga dengan langkah 1 atau 2 anak tangga.
 * Gunakan Dynamic Programming karena N maksimal 40.
 */
public class Program {

    /**
     * Fungsi ini menghitung jumlah cara naik tangga untuk N anak tangga.
     * 
     * @param n jumlah anak tangga (0 <= n <= 40)
     * @return jumlah cara naik tangga
     */
    public static long waysToClimb(int n) {
        // TODO: Implementasikan logika di sini
        
        // Hint Dynamic Programming:
        // dp[i] = dp[i-1] + dp[i-2]
        // dp[0] = 1
        // dp[1] = 1
        
        // Kamu boleh menggunakan:
        // - Array dp[]
        // - Hanya 2 variabel (space optimized)
        // - Atau memoization rekursi
        
        return 0; // Ganti dengan jawaban yang benar
    }

    /**
     * Method main untuk testing manual (opsional)
     * GitHub Actions akan menggunakan App.java sebagai entry point
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int T = scanner.nextInt();
        
        for (int i = 0; i < T; i++) {
            int N = scanner.nextInt();
            long result = waysToClimb(N);
            System.out.println(N + ": " + result + " cara");
        }
        
        scanner.close();
    }
}