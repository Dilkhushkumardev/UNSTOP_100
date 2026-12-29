import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String line = br.readLine();
            if (line == null || line.trim().isEmpty()) return;

            StringTokenizer st = new StringTokenizer(line);
            String s = st.nextToken();
            char ch = st.nextToken().charAt(0);

            int lastIdx = s.lastIndexOf(ch);

            if (lastIdx == -1) {
                System.out.println(s);
            } else {
                String prefix = s.substring(0, lastIdx);
                String suffix = new StringBuilder(s.substring(lastIdx)).reverse().toString();
                System.out.println(prefix + suffix);
            }
        }
    }
}
