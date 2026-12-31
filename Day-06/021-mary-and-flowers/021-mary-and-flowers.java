import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            // Read N and target t
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt();
            int t = sc.nextInt();

            // Read the array elements
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int left = 0;
            int right = n - 1;

            // Two-pointer approach
            while (left < right) {
                int sum = a[left] + a[right];

                if (sum == t) {
                    // Handle duplicates to get the first occurrence (smallest second index)
                    while (right > left + 1 && a[right - 1] == a[right]) {
                        right--;
                    }
                    System.out.println(left + " " + right);
                    return;
                } else if (sum < t) {
                    left++;
                } else {
                    right--;
                }
            }
        }
    }
}
