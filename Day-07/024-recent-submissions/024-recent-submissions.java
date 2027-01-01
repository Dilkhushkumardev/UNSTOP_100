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

            int left = 0;
            int maxQueueSize = 0;

            for (int right = 0; right < n; right++) {
                // Remove submissions made 5000 or more seconds before the current submission
                while (arr[right] - arr[left] >= 5000) {
                    left++;
                }

                // Current active queue size is (right - left + 1)
                int currentSize = right - left + 1;
                maxQueueSize = Math.max(maxQueueSize, currentSize);
            }

            System.out.println(maxQueueSize);
        }
    }
}
