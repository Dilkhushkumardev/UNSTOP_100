import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNext()) return;
            String a = sc.next();
            String b = sc.next();

            int n = a.length();
            int m = b.length();

            // Precompute prefix sums of '1's in b
            int[] prefixOnes = new int[m + 1];
            for (int i = 0; i < m; i++) {
                prefixOnes[i + 1] = prefixOnes[i] + (b.charAt(i) == '1' ? 1 : 0);
            }

            long totalDifferences = 0;
            int windowCount = m - n + 1;

            for (int j = 0; j < n; j++) {
                // Range of indices in b that align with a[j]
                int left = j;
                int right = j + windowCount - 1;

                int ones = prefixOnes[right + 1] - prefixOnes[left];
                int zeros = windowCount - ones;

                if (a.charAt(j) == '0') {
                    totalDifferences += ones;
                } else {
                    totalDifferences += zeros;
                }
            }

            System.out.println(totalDifferences);
        }
    }
}
