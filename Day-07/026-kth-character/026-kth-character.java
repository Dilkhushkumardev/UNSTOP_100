import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String firstLine = br.readLine();
            if (firstLine == null) return;

            StringTokenizer st = new StringTokenizer(firstLine);
            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());

            String secondLine = br.readLine();
            if (secondLine == null) return;
            String s = secondLine.trim();

            // The k-th character in the reversed string corresponds to
            // index (n - k) in the original 0-indexed string.
            System.out.println(s.charAt(n - k));
        }
    }
}
