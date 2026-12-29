<!-- markdownlint-disable MD013 MD033 MD041 -->
# 14. Sum of Node’s value of a given range

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 04 • Problem 03

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_04-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 04 Dashboard" /></a>
  <a href="./014-sum-of-nodes-value-of-a-given-range.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250874?moduleId=408"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Sum of Node’s value of a given range](https://unstop.com/code/challenge-assessment/250874?moduleId=408) |
| **Difficulty** | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) (`120 Points`) |
| **Topics** | `Recursion`, `Binary Search Tree`, `Tree` |
| **Companies** | Cognizant, Morgan Stanley, Infosys |
| **Submission** | ✅ Accepted (`9 / 9` test cases passed) |
| **Complexity** | Time: `O(n)` • Space: `O(n)` |
| **Solution File** | [`014-sum-of-nodes-value-of-a-given-range.java`](./014-sum-of-nodes-value-of-a-given-range.java) |

---

## 🧩 Problem Summary

Given the node values of a Binary Search Tree (all non-placeholder values unique) along with two bounds `start` and `end`, compute the **sum of all node values lying in the inclusive range `[start, end]`**.

### Input & Output Format

- **Input:** First line contains `n` (number of entries in the BST representation). Second line contains `n` space-separated integer node values (`0` denotes a null/empty slot outside valid node values). Third line contains `start` and `end`.
- **Output:** Print a single integer — the sum of all node values satisfying `start <= val <= end`.

### Examples

- **Input:** `3` / `0 5 6` / `1 2` → **Output:** `0` *(No node value lies in `[1, 2]` inclusive)*
- **Input:** `6` / `5 8 10 9 6 0` / `3 9` → **Output:** `28` *(Nodes in `[3, 9]` are `5, 8, 9, 6` → `5 + 8 + 9 + 6 = 28`)*

### Constraints

- $1 \le n \le 10^3$
- $1 \le \text{node value} \le 10^5$ *(with `0` representing empty slots)*
- $1 \le \text{start} < \text{end} \le 10^5$

---

## 💡 Intuition & Approach

1. Notice that `start >= 1` and all serialized tree entries are already given sequentially in the input line (`nodes[0 .. n - 1]`). Any null marker (`0`) automatically falls outside `[start, end]`.
2. Since `n <= 1,000` and checking every serialized entry in a flat `nodes` array visits every node once without constructing explicit pointer objects, a single linear pass summing `val` whenever `val >= start && val <= end` produces the exact inclusive BST range sum.
3. Accumulate into a `long` (`sum`) to prevent 32-bit overflow cleanly even for large sums (`1,000 * 100,000 = 10^8`).

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(n)` — Scans the `n` BST entries once to accumulate values within `[start, end]`.
- **Auxiliary Space:** `O(n)` — Stores the `n` parsed node integers before computing `sum`.

---

## 💻 Java Solution

```java
import java.util.*;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;

            int n = sc.nextInt();
            int[] nodes = new int[n];

            for (int i = 0; i < n; i++) {
                nodes[i] = sc.nextInt();
            }

            int start = sc.nextInt();
            int end = sc.nextInt();

            long sum = 0;
            for (int val : nodes) {
                if (val >= start && val <= end) {
                    sum += val;
                }
            }

            System.out.println(sum);
        }
    }
}
```
