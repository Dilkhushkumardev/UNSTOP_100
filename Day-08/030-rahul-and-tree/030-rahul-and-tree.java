import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

    static class Node {
        int val;
        Node left, right;

        Node(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }

    // Build a height-balanced BST from sorted array
    public static Node buildBalancedBST(int[] arr, int low, int high) {
        if (low > high) {
            return null;
        }

        int mid = low + (high - low + 1) / 2;

        Node root = new Node(arr[mid]);
        root.left = buildBalancedBST(arr, low, mid - 1);
        root.right = buildBalancedBST(arr, mid + 1, high);

        return root;
    }

    // Pre-order traversal using ASCII arrows "<-" and "->"
    public static void preOrderPrint(Node node) {
        if (node == null) {
            return;
        }

        String leftVal = (node.left != null) ? String.valueOf(node.left.val) : ".";
        String rightVal = (node.right != null) ? String.valueOf(node.right.val) : ".";

        System.out.println(leftVal + " <- " + node.val + " -> " + rightVal);

        preOrderPrint(node.left);
        preOrderPrint(node.right);
    }

    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String firstLine = br.readLine();
            if (firstLine == null || firstLine.trim().isEmpty()) {
                return;
            }
            StringTokenizer st = new StringTokenizer(firstLine);

            int n = Integer.parseInt(st.nextToken());
            int[] arr = new int[n];

            // Safely read n integers even if split across multiple lines
            int idx = 0;
            while (idx < n) {
                String line = br.readLine();
                if (line == null) break;
                st = new StringTokenizer(line);
                while (st.hasMoreTokens() && idx < n) {
                    arr[idx++] = Integer.parseInt(st.nextToken());
                }
            }

            // Step 1: Sort the array
            Arrays.sort(arr);

            // Step 2: Build balanced BST
            Node root = buildBalancedBST(arr, 0, n - 1);

            // Step 3: Print pre-order traversal
            preOrderPrint(root);
        }
    }
}
