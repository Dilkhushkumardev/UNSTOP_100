import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            StreamTokenizer st = new StreamTokenizer(br);

            st.nextToken();
            int n = (int) st.nval;

            int[] stack = new int[n];
            int top = 0;      // number of elements in the stack
            long total = 0;   // sum of elements in the stack

            for (int i = 0; i < n; i++) {
                st.nextToken();
                int x = (int) st.nval;

                if (x < 0) {
                    int need = -x;
                    int removed = 0;

                    while (top > 0 && removed < need) {
                        int value = stack[--top];
                        removed += value;
                        total -= value;
                    }
                    x = need;
                }

                stack[top++] = x;
                total += x;
            }

            System.out.println(total);
        }
    }
}
