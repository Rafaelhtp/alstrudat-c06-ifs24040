package del.alstrudat;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextInt()) {
            int T = scanner.nextInt();

            for (int i = 0; i < T; i++) {
                int N = scanner.nextInt();
                long result = Program.waysToClimb(N);
                
                // Menggunakan print (bukan println) untuk mengontrol enter
                System.out.print(N + ": " + result + " cara");
                
                // Tambahkan enter (\n) HANYA JIKA bukan baris terakhir
                if (i < T - 1) {
                    System.out.print("\n");
                }
            }
        }

        scanner.close();
    }
}