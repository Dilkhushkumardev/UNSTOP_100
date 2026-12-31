import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            // Read the size of the array
            if (!scanner.hasNextInt()) return;
            int n = scanner.nextInt();

            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = scanner.nextInt();
            }

            // Variable to track the maximum value encountered so far
            int maxSoFar = Integer.MIN_VALUE;

            // Modify the array
            for (int i = 0; i < n; i++) {
                maxSoFar = Math.max(maxSoFar, arr[i]);
                arr[i] = arr[i] + maxSoFar;
            }

            // Print the modified array
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i]);
                if (i < n - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
