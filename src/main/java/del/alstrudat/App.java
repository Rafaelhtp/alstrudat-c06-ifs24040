package del.alstrudat;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextInt()) {
            int T = scanner.nextInt();
            int[] inputs = new int[T];

            // Menyimpan semua input terlebih dahulu
            for (int i = 0; i < T; i++) {
                inputs[i] = scanner.nextInt();
            }

            // Mencetak semua output
            for (int i = 0; i < T; i++) {
                int N = inputs[i];
                long result = Program.waysToClimb(N);
                
                // Gunakan print biasa agar kita bisa mengontrol enter
                System.out.print(N + ": " + result + " cara");
                
                // Tambahkan enter (\n) HANYA JIKA bukan baris yang paling terakhir
                if (i < T - 1) {
                    System.out.print("\n");
                }
            }
        }

        scanner.close();
    }
}