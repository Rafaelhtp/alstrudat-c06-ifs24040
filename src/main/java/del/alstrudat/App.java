package del.alstrudat;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextInt()) {
            int T = scanner.nextInt();
            int[] inputs = new int[T];

            for (int i = 0; i < T; i++) {
                inputs[i] = scanner.nextInt();
            }

            for (int i = 0; i < T; i++) {
                int N = inputs[i];
                long result = Program.waysToClimb(N);
                System.out.println(N + ": " + result + " cara");
            }
        }

        scanner.close();
    }
}