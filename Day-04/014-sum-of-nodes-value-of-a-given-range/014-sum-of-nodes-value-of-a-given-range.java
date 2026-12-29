import java.util.*;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;

            int n = sc.nextInt();
            int[] nodes = new int[n];

            for (int i = 0; i < n; i++) {
                nodes[i] = sc.nextInt();
            }

            int start = sc.nextInt();
            int end = sc.nextInt();

            long sum = 0;
            for (int val : nodes) {
                if (val >= start && val <= end) {
                    sum += val;
                }
            }

            System.out.println(sum);
        }
    }
}
