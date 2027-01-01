<!-- markdownlint-disable MD013 MD033 MD041 -->
# 25. Reena and Fruits

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 07 • Problem 02

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_07-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 07 Dashboard" /></a>
  <a href="./025-reena-and-fruits.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250233?moduleId=411"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Reena and Fruits](https://unstop.com/code/challenge-assessment/250233?moduleId=411) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Greedy`, `Sorting`, `Array` |
| **Companies** | Google, Microsoft, Paytm |
| **Submission** | ✅ Accepted (`12 / 12` test cases passed) |
| **Complexity** | Time: `O(N log N)` • Space: `O(N)` |
| **Solution File** | [`025-reena-and-fruits.java`](./025-reena-and-fruits.java) |

---

## 🧩 Problem Summary

Reena has a basket containing `2N` fruits. She wants to partition them into `N` pairs $(a_1, b_1), (a_2, b_2), \dots, (a_N, b_N)$ such that the sum of $\min(a_i, b_i)$ across all pairs is **maximized**. Find and print this maximum possible sum.

### Input & Output Format

- **Input:** First line contains a single even integer representing total fruits (`2N`). Second line contains `2N` space-separated fruit values `arr[0 .. 2N - 1]`.
- **Output:** Print a single integer denoting the maximum possible sum of pair minimums.

### Examples

- **Input:** `6` / `5 3 2 1 6 3` → **Output:** `9` *(Sorted `[1, 2, 3, 3, 5, 6]`: $\min(1,2) + \min(3,3) + \min(5,6) = 1 + 3 + 5 = 9$)*
- **Input:** `8` / `5 7 6 2 9 1 1 4` → **Output:** `15` *(Sorted `[1, 1, 2, 4, 5, 6, 7, 9]`: $\min(1,1) + \min(2,4) + \min(5,6) + \min(7,9) = 1 + 2 + 5 + 7 = 15$)*

### Constraints

- $1 \le N \le 10^5$
- $\text{length} = 2N$
- $-10^4 \le \text{arr}[i] \le 10^4$

---

## 💡 Intuition & Approach

1. To prevent large values from being paired with much smaller ones (which wastes the larger value under `min`), sort `arr[]` in ascending order (`Arrays.sort(arr)`).
2. Pair adjacent elements `(arr[0], arr[1]), (arr[2], arr[3]), ..., (arr[n - 2], arr[n - 1])` so that in every pair, only the immediate next larger element is sacrificed.
3. Sum all even-indexed elements (`arr[0] + arr[2] + ...`) into a `long` accumulator `maxSum` and print it.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N log N)` — Sorting `2N` integers dominates the single linear pass summing even indices.
- **Auxiliary Space:** `O(N)` — Stores the `2N` elements in `arr[]` alongside `O(log N)` recursion overhead in `Arrays.sort`.

---

## 💻 Java Solution

```java
import java.util.Arrays;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt(); // Total number of fruits (2N)

            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Sort the array in ascending order
            Arrays.sort(arr);

            long maxSum = 0;

            // Pair adjacent elements and add the minimum (even indices)
            for (int i = 0; i < n; i += 2) {
                maxSum += arr[i];
            }

            System.out.println(maxSum);
        }
    }
}
```
