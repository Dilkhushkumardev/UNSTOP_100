<!-- markdownlint-disable MD013 MD033 MD041 -->
# 11. Sum of Different Bits

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 03 • Problem 04

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_03-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 03 Dashboard" /></a>
  <a href="./011-sum-of-different-bits.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250546?moduleId=407"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Sum of Different Bits](https://unstop.com/code/challenge-assessment/250546?moduleId=407) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `String`, `Prefix Sum`, `Sliding Window` |
| **Companies** | Google |
| **Complexity** | Time: `O(n + m)` • Space: `O(m)` |
| **Solution File** | [`011-sum-of-different-bits.java`](./011-sum-of-different-bits.java) |

---

## 🧩 Problem Summary

Given two binary strings `a` (length `n`) and `b` (length `m`, with $n \le m$), compute the total number of differing bits across all comparisons between `a` and every contiguous substring of `b` of length `n`.

### Input & Output Format

- **Input:** First line contains binary string `a`; second line contains binary string `b`.
- **Output:** Print a single integer representing the total sum of differing bits.

### Examples

- **Input:** `01` / `00111` → **Output:** `3` *(Substrings `'00'`, `'01'`, `'11'`, `'11'` differ by `1 + 0 + 1 + 1 = 3` bits)*
- **Input:** `101` / `11001` → **Output:** `4` *(Substrings `'110'`, `'100'`, `'001'` differ by `2 + 1 + 1 = 4` bits)*

### Constraints

- $1 \le a.\text{length} \le b.\text{length} \le 2 \times 10^5$

---

## 💡 Intuition & Approach

1. Comparing `a` against every length-`n` window naively takes $O(n \cdot (m - n + 1))$, which times out when $n, m \approx 10^5$.
2. Flip the summation order by character position `j` in `a`: across the `windowCount = m - n + 1` windows, `a[j]` aligns with every index in the contiguous slice `b[j .. j + windowCount - 1]`.
3. Build a prefix sum array `prefixOnes[i]` counting `'1'` bits in `b[0 .. i - 1]`:
   - In `O(1)` time per index `j`, compute `ones = prefixOnes[right + 1] - prefixOnes[left]` and `zeros = windowCount - ones`.
   - If `a[j] == '0'`, all `ones` matching positions in that range differ; if `a[j] == '1'`, all `zeros` positions differ. Accumulate into a `long` total.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(n + m)` — One `O(m)` pass to build `prefixOnes` followed by one `O(n)` pass over `a`.
- **Auxiliary Space:** `O(m)` — Stores the `prefixOnes` array of size `m + 1`.

---

## 💻 Java Solution

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNext()) return;
            String a = sc.next();
            String b = sc.next();

            int n = a.length();
            int m = b.length();

            // Precompute prefix sums of '1's in b
            int[] prefixOnes = new int[m + 1];
            for (int i = 0; i < m; i++) {
                prefixOnes[i + 1] = prefixOnes[i] + (b.charAt(i) == '1' ? 1 : 0);
            }

            long totalDifferences = 0;
            int windowCount = m - n + 1;

            for (int j = 0; j < n; j++) {
                // Range of indices in b that align with a[j]
                int left = j;
                int right = j + windowCount - 1;

                int ones = prefixOnes[right + 1] - prefixOnes[left];
                int zeros = windowCount - ones;

                if (a.charAt(j) == '0') {
                    totalDifferences += ones;
                } else {
                    totalDifferences += zeros;
                }
            }

            System.out.println(totalDifferences);
        }
    }
}
```
