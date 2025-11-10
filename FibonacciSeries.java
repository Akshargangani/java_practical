import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Input: Number of terms\n");
        int n = scanner.nextInt();

        int p1 = 0, p2 = 1;

        System.out.print("Output: ");
        for (int i = 1; i <= n; ++i) {
            System.out.print(p1 + " ");

            int sum = p1 + p2;
            p1 = p2;
            p2 = sum;
        }
        
        System.out.println();
        scanner.close();
    }
}