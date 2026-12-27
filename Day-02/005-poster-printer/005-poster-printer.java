import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            int t = Integer.parseInt(br.readLine().trim());
            StringBuilder out = new StringBuilder();

            while (t-- > 0) {
                br.readLine(); // N (not needed)
                String s = br.readLine().trim();

                boolean possible = true;
                boolean hasR = false, hasB = false;

                for (int i = 0; i <= s.length(); i++) {
                    char c = i < s.length() ? s.charAt(i) : 'W';

                    if (c == 'R') {
                        hasR = true;
                    } else if (c == 'B') {
                        hasB = true;
                    } else {
                        // a segment ends here; it must have both colors or be empty
                        if (hasR != hasB) possible = false;
                        hasR = false;
                        hasB = false;
                    }
                }
                out.append(possible ? "YES" : "NO").append('\n');
            }
            System.out.print(out);
        }
    }
}
