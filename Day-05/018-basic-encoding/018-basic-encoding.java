import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String line = br.readLine();
            if (line == null || line.trim().isEmpty()) return;
            int q = Integer.parseInt(line.trim());

            // B is constrained to <= 10^5; use long because total count A can accumulate up to 10^10
            long[] freq = new long[100001];

            for (int i = 0; i < q; i++) {
                line = br.readLine();
                while (line != null && line.trim().isEmpty()) {
                    line = br.readLine();
                }
                if (line == null) break;

                StringTokenizer st = new StringTokenizer(line);
                int a = Integer.parseInt(st.nextToken()); // Count of occurrences
                int b = Integer.parseInt(st.nextToken()); // The number itself

                freq[b] += a;
            }

            long minFreq = Long.MAX_VALUE;
            long maxFreq = Long.MIN_VALUE;

            // First pass: find the minimum and maximum frequencies among numbers that appear at least once
            for (int b = 1; b <= 100000; b++) {
                if (freq[b] > 0) {
                    minFreq = Math.min(minFreq, freq[b]);
                    maxFreq = Math.max(maxFreq, freq[b]);
                }
            }

            // If all numbers have the same frequency (or no distinct frequencies), difference is 0
            if (minFreq == Long.MAX_VALUE || minFreq == maxFreq) {
                System.out.println(0);
                return;
            }

            int smallestForMinFreq = Integer.MAX_VALUE;
            int largestForMaxFreq = Integer.MIN_VALUE;

            // Second pass: apply tie-breaking rules
            for (int b = 1; b <= 100000; b++) {
                if (freq[b] == minFreq) {
                    smallestForMinFreq = Math.min(smallestForMinFreq, b);
                }
                if (freq[b] == maxFreq) {
                    largestForMaxFreq = Math.max(largestForMaxFreq, b);
                }
            }

            System.out.println(Math.abs(largestForMaxFreq - smallestForMinFreq));
        }
    }
}
