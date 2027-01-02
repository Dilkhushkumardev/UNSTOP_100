<!-- markdownlint-disable MD013 MD033 MD041 -->
# 30. Rahul and Tree

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 08 • Problem 03

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_08-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 08 Dashboard" /></a>
  <a href="./030-rahul-and-tree.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250181?moduleId=412"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Rahul and Tree](https://unstop.com/code/challenge-assessment/250181?moduleId=412) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Tree`, `Divide and Conquer`, `Binary Search Tree`, `Recursion`, `Preorder`, `Sorting`, `Binary Search`, `Array` |
| **Companies** | TCS, Accenture, Citadel, Yelp, eBay |
| **Submission** | ✅ Accepted (`9 / 9` test cases passed) |
| **Complexity** | Time: `O(N log N)` • Space: `O(N)` |
| **Solution File** | [`030-rahul-and-tree.java`](./030-rahul-and-tree.java) |

---

## 🧩 Problem Summary

Given an integer array `arr` of `N` unique values, build a **height-balanced Binary Search Tree (BST)** where every parent node has smaller values in its left subtree, larger values in its right subtree, and the subtree depths at every node differ by at most `1`. Print the `N` lines of its pre-order traversal formatted as `<left> <- <node> -> <right>`, using `.` when a child is `null`.

### Input & Output Format

- **Input:** First line contains integer `N` representing array size. Next line contains `N` unique space-separated integers forming `arr`.
- **Output:** Print `N` lines for the pre-order traversal (`left <- val -> right`), substituting `.` for any missing (`null`) left or right child.

### Examples

#### Example 1

- **Input:** `9` / `1 3 2 4 5 7 6 8 9` *(sorted values split recursively at the upper middle index to produce the balanced BST shown below)*

<p>
  <img src="https://d8it4huxumps7.cloudfront.net/uploads/codequestionbank/testcase/41707/images/66e2aa345940f_screenshot_from_2024_09_12_14_12_26.png" alt="Balanced BST for Sample Testcase 0" />
</p>

```text
3 <- 5 -> 8
2 <- 3 -> 4
1 <- 2 -> .
. <- 1 -> .
. <- 4 -> .
7 <- 8 -> 9
6 <- 7 -> .
. <- 6 -> .
. <- 9 -> .
```

#### Example 2

- **Input:** `7` / `10 31 42 19 27 35 14`

<p>
  <img src="https://d8it4huxumps7.cloudfront.net/uploads/codequestionbank/testcase/41708/images/66e2aaec61604_screenshot_from_2024_09_12_14_18_09.png" alt="Balanced BST for Sample Testcase 1" />
</p>

```text
14 <- 27 -> 35
10 <- 14 -> 19
. <- 10 -> .
. <- 19 -> .
31 <- 35 -> 42
. <- 31 -> .
. <- 42 -> .
```

### Constraints

- $1 \le N \le 10^5$
- $1 \le \text{arr}[i] \le 10^9$

---

## 💡 Intuition & Approach

1. Sort `arr` in ascending order (`Arrays.sort(arr)`) so any contiguous slice `arr[low..high]` keeps BST ordering intact whenever a middle element becomes the subtree root.
2. Construct the tree top-down using `mid = low + (high - low + 1) / 2` (selecting the upper-middle element on even-length ranges, which matches Sample 1 where `[1, 2, 3, 4]` chooses `3` as root and `[1, 2]` chooses `2`).
3. Recursively build `root.left` from `[low..mid - 1]` and `root.right` from `[mid + 1..high]`, guaranteeing subtree depth differences remain at most `1`.
4. Run a pre-order traversal (`node`, `node.left`, `node.right`), printing `leftVal + " <- " + node.val + " -> " + rightVal` with `"."` for `null` children.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N log N)` — Sorting `N` elements dominates (`Arrays.sort(arr)`), while recursive BST construction and pre-order output each visit every node once in `O(N)`.
- **Auxiliary Space:** `O(N)` — Stores the `N` array values and allocates `N` BST `Node` instances (recursion depth is `O(log N)` because the tree is height-balanced).

---

## 💻 Java Solution

```java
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
```
