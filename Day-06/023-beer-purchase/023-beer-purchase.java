import java.util.Arrays;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt();
            long x = sc.nextLong();

            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }

            // Sort prices to always buy from the cheapest shops first
            Arrays.sort(a);

            long totalBottles = 0;
            long prefixSum = 0;

            for (int k = 1; k <= n; k++) {
                prefixSum += a[k - 1];

                // If even the k cheapest shops exceed budget on Day 1, stop
                if (prefixSum > x) {
                    break;
                }

                // Number of days we can buy from at least k shops
                long days = (x - prefixSum) / k + 1;
                totalBottles += days;
            }

            System.out.println(totalBottles);
        }
    }
}
