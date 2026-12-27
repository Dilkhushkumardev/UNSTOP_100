import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            StreamTokenizer st = new StreamTokenizer(br);
            st.nextToken();
            int n = (int) st.nval;

            long[] prefix = new long[n + 1];
            for (int i = 1; i <= n; i++) {
                st.nextToken();
                prefix[i] = prefix[i - 1] + (long) st.nval;
            }

            HashMap<Long, Integer> map = new HashMap<>();
            long count = 0;

            // i = starting index of the second (right) subarray
            for (int i = 1; i <= n; i++) {
                // add all subarrays that end at i - 1
                for (int l = 1; l < i; l++) {
                    long sum = prefix[i - 1] - prefix[l - 1];
                    map.merge(sum, 1, Integer::sum);
                }
                // match all subarrays that start at i
                for (int r = i; r <= n; r++) {
                    long sum = prefix[r] - prefix[i - 1];
                    count += map.getOrDefault(sum, 0);
                }
            }

            System.out.println(count);
        }
    }
}
