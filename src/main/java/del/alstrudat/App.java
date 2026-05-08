package del.alstrudat;

import java.util.Scanner;

/**
 * ALSTRUDAT - Ways to Climb
 * Runner utama aplikasi
 */
public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int T = scanner.nextInt();

        for (int i = 0; i < T; i++) {
            int N = scanner.nextInt();
            long result = Program.waysToClimb(N);
            
            System.out.println(N + ": " + result + " cara");
        }

        scanner.close();
    }
}