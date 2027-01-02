import java.util.Scanner;

class Main {

    public static int findPeakClassId(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            boolean greaterOrEqualLeft = (i == 0) || (arr[i] >= arr[i - 1]);
            boolean greaterOrEqualRight = (i == n - 1) || (arr[i] >= arr[i + 1]);

            if (greaterOrEqualLeft && greaterOrEqualRight) {
                return i;
            }
        }

        return -1; // Should not reach here for a valid mountain array
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (sc.hasNextInt()) {
                int n = sc.nextInt();
                int[] arr = new int[n];

                for (int i = 0; i < n; i++) {
                    arr[i] = sc.nextInt();
                }

                System.out.println(findPeakClassId(arr));
            }
        }
    }
}
