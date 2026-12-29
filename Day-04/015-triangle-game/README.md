<!-- markdownlint-disable MD013 MD033 MD041 -->
# 15. Triangle Game

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 04 • Problem 04

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_04-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 04 Dashboard" /></a>
  <a href="./015-triangle-game.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250178?moduleId=408"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Triangle Game](https://unstop.com/code/challenge-assessment/250178?moduleId=408) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Patterns`, `Combinatorics`, `Iterations`, `Pascal's Triangle`, `Mathematics` |
| **Companies** | Wipro |
| **Submission** | ✅ Accepted (`12 / 12` test cases passed) |
| **Complexity** | Time: `O(N)` • Space: `O(N)` |
| **Solution File** | [`015-triangle-game.java`](./015-triangle-game.java) |

---

## 🧩 Problem Summary

Observe the triangular number pattern (**Pascal's Triangle**, rows indexed starting from `0`) and determine the sequence of numbers in the **`N`-th row** from left to right:

```text
Row 0:          1
Row 1:        1   1
Row 2:      1   2   1
Row 3:    1   3   3   1
Row 4:  1   4   6   4   1
Row 5: 1  5  10  10   5  1
```

Given an integer `N`, print all elements of the `N`-th row separated by spaces.

### Input & Output Format

- **Input:** A single integer `N`, representing the `0`-based row index.
- **Output:** Print the `N + 1` elements of row `N` as space-separated integers.

### Examples

- **Input:** `3` → **Output:** `1 3 3 1` *(3rd row elements of Pascal's Triangle)*
- **Input:** `4` → **Output:** `1 4 6 4 1` *(4th row elements, 0-indexed)*

### Constraints

- $0 \le N \le 33$

---

## 💡 Intuition & Approach

1. Entry $k$ ($0 \le k \le N$) in row $N$ of Pascal's Triangle equals the binomial coefficient $\binom{N}{k}$.
2. Starting from $C(N, 0) = 1$, each consecutive coefficient follows the identity:

   $$C(N, k) = C(N, k - 1) \times \frac{N - k + 1}{k}$$

3. Computing `val = val * (n - k + 1) / k` in a `long` variable avoids building an $O(N^2)$ 2D DP table and prevents intermediate 32-bit `int` multiplication overflow up to $N = 33$ (where $C(33, 16) = 1{,}166{,}803{,}110$ and intermediate products reach $\approx 1.98 \times 10^{10}$).
4. Append each computed term cleanly with a `StringBuilder` and single spaces between adjacent entries.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N)` — Computes all `N + 1` row entries in a single loop with `O(1)` arithmetic per step.
- **Auxiliary Space:** `O(N)` — Buffers the formatted output row in `StringBuilder` (`O(1)` extra working variables).

---

## 💻 Java Solution

```java
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String line = br.readLine();
            if (line == null) return;

            int n = Integer.parseInt(line.trim());

            long val = 1; // C(n, 0)
            StringBuilder sb = new StringBuilder();

            for (int k = 0; k <= n; k++) {
                if (k > 0) {
                    val = val * (n - k + 1) / k;
                }
                sb.append(val);
                if (k < n) {
                    sb.append(" ");
                }
            }

            System.out.println(sb.toString());
        }
    }
}
```
