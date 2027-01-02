import java.util.Scanner;

class Main {
    public static long countTotalSetBits(long n) {
        long totalSetBits = 0;
        long factor = 1; // Represents 2^i (1, 2, 4, 8, ...)

        while (factor <= n) {
            long cycleLength = factor * 2;

            // Total complete cycles from 0 to n
            long fullCycles = (n + 1) / cycleLength;
            totalSetBits += fullCycles * factor;

            // Remaining numbers in the incomplete cycle
            long remainder = (n + 1) % cycleLength;
            if (remainder > factor) {
                totalSetBits += remainder - factor;
            }

            factor *= 2; // Move to the next bit position
        }

        return totalSetBits;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (sc.hasNextLong()) {
                long n = sc.nextLong();
                System.out.println(countTotalSetBits(n));
            }
        }
    }
}
