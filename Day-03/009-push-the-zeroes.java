import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt();

            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Pointer to track the position for the next non-zero element
            int nonZeroIndex = 0;

            for (int i = 0; i < n; i++) {
                if (arr[i] != 0) {
                    arr[nonZeroIndex] = arr[i];
                    nonZeroIndex++;
                }
            }

            // Fill the remaining positions with zeroes
            while (nonZeroIndex < n) {
                arr[nonZeroIndex] = 0;
                nonZeroIndex++;
            }

            // Print the resulting array
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                sb.append(arr[i]);
                if (i < n - 1) {
                    sb.append(" ");
                }
            }
            System.out.println(sb.toString());
        }
    }
}
