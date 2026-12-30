import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String firstLine = br.readLine();
            if (firstLine == null || firstLine.trim().isEmpty()) return;

            int boxes = Integer.parseInt(firstLine.trim());
            int required = boxes / 2;

            int[] freq = new int[10001];

            String line = br.readLine();
            StringTokenizer st = new StringTokenizer(line == null ? "" : line);
            int read = 0;
            while (read < boxes) {
                while (!st.hasMoreTokens()) {
                    line = br.readLine();
                    if (line == null) break;
                    st = new StringTokenizer(line);
                }
                if (!st.hasMoreTokens()) break;
                int label = Integer.parseInt(st.nextToken());
                freq[label]++;
                read++;
            }

            for (int label = 0; label <= 10000; label++) {
                if (freq[label] == required) {
                    System.out.println(label);
                    return;
                }
            }
        }
    }
}
