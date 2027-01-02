import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String firstLine = br.readLine();
            if (firstLine == null || firstLine.trim().isEmpty()) {
                return;
            }
            StringTokenizer st = new StringTokenizer(firstLine);

            int n = Integer.parseInt(st.nextToken());
            long[] arr = new long[n];

            int idx = 0;
            while (idx < n) {
                String line = br.readLine();
                if (line == null) break;
                st = new StringTokenizer(line);
                while (st.hasMoreTokens() && idx < n) {
                    arr[idx++] = Long.parseLong(st.nextToken());
                }
            }

            int MAX_BITS = 63;
            long[] c1E = new long[MAX_BITS];
            long[] c1O = new long[MAX_BITS];

            // Prefix indices are 0..N (total N+1 indices)
            // Index 0 is even and P[0] = 0 (has no set bits)
            long totalE = n / 2 + 1;
            long totalO = (n + 1) / 2;

            long pref = 0;
            for (int i = 1; i <= n; i++) {
                pref ^= arr[i - 1];

                long p = pref;
                if (i % 2 == 0) { // Even index
                    while (p != 0) {
                        int b = Long.numberOfTrailingZeros(p);
                        c1E[b]++;
                        p &= (p - 1); // Clear lowest set bit
                    }
                } else { // Odd index
                    while (p != 0) {
                        int b = Long.numberOfTrailingZeros(p);
                        c1O[b]++;
                        p &= (p - 1);
                    }
                }
            }

            BigInteger totalDiff = BigInteger.ZERO;

            for (int b = 0; b < MAX_BITS; b++) {
                long c0E = totalE - c1E[b];
                long c0O = totalO - c1O[b];

                // Difference in counts for bit b:
                // (c0E * c1E + c0O * c1O) - (c0E * c1O + c1E * c0O)
                long diff = (c0E - c0O) * (c1E[b] - c1O[b]);

                if (diff != 0) {
                    BigInteger bitContribution = BigInteger.valueOf(diff).shiftLeft(b);
                    totalDiff = totalDiff.add(bitContribution);
                }
            }

            System.out.println(totalDiff.abs());
        }
    }
}
