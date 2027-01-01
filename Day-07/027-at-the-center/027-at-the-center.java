import java.util.Arrays;
import java.util.Scanner;

class Main {
    static class Person implements Comparable<Person> {
        int x, y;
        long distSq;

        Person(int x, int y) {
            this.x = x;
            this.y = y;
            this.distSq = (long) x * x + (long) y * y;
        }

        @Override
        public int compareTo(Person other) {
            return Long.compare(this.distSq, other.distSq);
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt();

            Person[] people = new Person[n];
            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                int y = sc.nextInt();
                people[i] = new Person(x, y);
            }

            if (!sc.hasNextInt()) return;
            int k = sc.nextInt();

            // Sort by squared distance from origin in ascending order
            Arrays.sort(people);

            // Output the K closest people
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < k && i < n; i++) {
                sb.append(people[i].x).append(" ").append(people[i].y).append("\n");
            }

            System.out.print(sb.toString());
        }
    }
}
