import java.util.Arrays;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt(); // Number of rows (intervals)
            int m = sc.nextInt(); // Always 2

            int[][] intervals = new int[n][m];
            for (int i = 0; i < n; i++) {
                intervals[i][0] = sc.nextInt();
                intervals[i][1] = sc.nextInt();
            }

            // Sort intervals by their end time in ascending order
            Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

            int removals = 0;
            int lastEnd = Integer.MIN_VALUE;

            for (int[] interval : intervals) {
                if (interval[0] < lastEnd) {
                    // Overlapping interval, remove it
                    removals++;
                } else {
                    // Non-overlapping, keep it and update lastEnd
                    lastEnd = interval[1];
                }
            }

            System.out.println(removals);
        }
    }
}
