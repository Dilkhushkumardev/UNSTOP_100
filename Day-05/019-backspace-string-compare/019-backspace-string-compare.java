import java.io.*;

class Main {

    private static String process(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '#') {
                // Delete the last character if the text is not empty
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                }
            } else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String bob = br.readLine();
            String alice = br.readLine();

            if (bob == null || alice == null) return;

            bob = bob.trim();
            alice = alice.trim();

            String finalBob = process(bob);
            String finalAlice = process(alice);

            if (finalBob.equals(finalAlice)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
