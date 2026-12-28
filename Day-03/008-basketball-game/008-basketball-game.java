import java.util.*;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt();

            List<Integer> record = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                String op = sc.next();

                if (op.equals("C")) {
                    // Invalidate/remove the previous score
                    record.remove(record.size() - 1);
                } else if (op.equals("D")) {
                    // Double the previous score
                    int prev = record.get(record.size() - 1);
                    record.add(prev * 2);
                } else if (op.equals("+")) {
                    // Sum of the previous two scores
                    int last = record.get(record.size() - 1);
                    int secondLast = record.get(record.size() - 2);
                    record.add(last + secondLast);
                } else {
                    // Record a new integer score
                    record.add(Integer.parseInt(op));
                }
            }

            // Calculate the sum of all remaining scores
            int totalSum = 0;
            for (int score : record) {
                totalSum += score;
            }

            System.out.println(totalSum);
        }
    }
}
