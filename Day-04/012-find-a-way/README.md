<!-- markdownlint-disable MD013 MD033 MD041 -->
# 12. Find a way

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 04 • Problem 01

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_04-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 04 Dashboard" /></a>
  <a href="./012-find-a-way.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250159?moduleId=408"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Find a way](https://unstop.com/code/challenge-assessment/250159?moduleId=408) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `DFS`, `Binary Tree`, `Tree`, `Graph` |
| **Companies** | Goldman Sachs, Amazon, OYO Rooms |
| **Submission** | ✅ Accepted (`11 / 11` test cases passed) |
| **Complexity** | Time: `O(n)` • Space: `O(n)` |
| **Solution File** | [`012-find-a-way.java`](./012-find-a-way.java) |

---

## 🧩 Problem Summary

Robert wants to organize a marathon across a city with `n` landmarks numbered `1` to `n`, connected by unit-length roads forming a **binary tree rooted at vertex `1`**. Find the **longest simple path** (the tree diameter, measured in number of edges) between any two landmarks.

### Input & Output Format

- **Input:** First line contains `n` (number of landmarks). Next `n` lines describe vertex `i` (`1 <= i <= n`) with two integers `l_i` and `r_i` representing its left and right child indices (`-1` if absent).
- **Output:** Print a single integer — the maximum marathon length (number of edges in the longest simple path).

### Examples

- **Input:** `5` / `2 3` / `-1 -1` / `4 5` / `-1 -1` / `-1 -1` → **Output:** `3` *(Longest path `2 - 1 - 3 - 4` has `3` edges)*
- **Input:** `7` / `5 3` / `-1 -1` / `-1 -1` / `-1 -1` / `7 2` / `-1 4` / `6 -1` → **Output:** `5` *(Longest path `3 - 1 - 5 - 7 - 6 - 4` has `5` edges)*

### Constraints

- $1 \le n \le 4 \times 10^4$
- $1 \le l_i, r_i \le n$ or $l_i, r_i = -1$

---

## 💡 Intuition & Approach

1. Any longest simple path (diameter) in a tree passes through a unique highest node `u` (the LCA of its endpoints) as the combination of the deepest downward path in `u`'s left subtree and the deepest downward path in `u`'s right subtree.
2. Because $n \le 4 \times 10^4$ can form a skewed chain of depth $40{,}000$, recursive DFS risks a `StackOverflowError` in Java.
3. Perform an **iterative preorder traversal** starting from root `1` using an `ArrayDeque` stack to record nodes in `order`.
4. Process `order` **in reverse** (bottom-up postorder): every child's `height` is already finalized before its parent `u`, so compute `lh` and `rh` (edge counts to deepest leaves), set `height[u] = Math.max(lh, rh)`, and update `maxDiameter = Math.max(maxDiameter, lh + rh)`.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(n)` — Each of the `n` vertices is pushed/popped once during iterative preorder and visited once in the reverse pass.
- **Auxiliary Space:** `O(n)` — Stores `left`, `right`, `height`, `order`, and the explicit `ArrayDeque` stack (avoiding JVM call-stack overflow).

---

## 💻 Java Solution

```java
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
```
