import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String line = br.readLine();
            if (line == null) return;

            int n = Integer.parseInt(line.trim());

            long val = 1; // C(n, 0)
            StringBuilder sb = new StringBuilder();

            for (int k = 0; k <= n; k++) {
                if (k > 0) {
                    val = val * (n - k + 1) / k;
                }
                sb.append(val);
                if (k < n) {
                    sb.append(" ");
                }
            }

            System.out.println(sb.toString());
        }
    }
}
