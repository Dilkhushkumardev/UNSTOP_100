import java.util.Arrays;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt(); // Total number of fruits (2N)

            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Sort the array in ascending order
            Arrays.sort(arr);

            long maxSum = 0;

            // Pair adjacent elements and add the minimum (even indices)
            for (int i = 0; i < n; i += 2) {
                maxSum += arr[i];
            }

            System.out.println(maxSum);
        }
    }
}
