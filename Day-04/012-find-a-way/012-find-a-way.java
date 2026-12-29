import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String line = br.readLine();
            if (line == null) return;

            int n = Integer.parseInt(line.trim());

            int[] left = new int[n + 1];
            int[] right = new int[n + 1];

            for (int i = 1; i <= n; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                left[i] = Integer.parseInt(st.nextToken());
                right[i] = Integer.parseInt(st.nextToken());
            }

            // Iterative preorder traversal to record node order
            List<Integer> order = new ArrayList<>(n);
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(1); // Tree is rooted at vertex 1

            while (!stack.isEmpty()) {
                int u = stack.pop();
                order.add(u);
                if (left[u] != -1) {
                    stack.push(left[u]);
                }
                if (right[u] != -1) {
                    stack.push(right[u]);
                }
            }

            int[] height = new int[n + 1];
            int maxDiameter = 0;

            // Process nodes bottom-up (reverse of preorder)
            for (int i = order.size() - 1; i >= 0; i--) {
                int u = order.get(i);

                int lh = (left[u] != -1) ? height[left[u]] + 1 : 0;
                int rh = (right[u] != -1) ? height[right[u]] + 1 : 0;

                height[u] = Math.max(lh, rh);
                maxDiameter = Math.max(maxDiameter, lh + rh);
            }

            System.out.println(maxDiameter);
        }
    }
}
