<!-- markdownlint-disable MD013 MD033 MD041 -->
# 09. Push the Zeroes

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 03 • Problem 02

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_03-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 03 Dashboard" /></a>
  <a href="./009-push-the-zeroes.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250721?moduleId=407"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Push the Zeroes](https://unstop.com/code/challenge-assessment/250721?moduleId=407) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Two Pointers`, `Array` |
| **Companies** | Infosys |
| **Complexity** | Time: `O(n)` • Space: `O(1)` *(in-place array)* |
| **Solution File** | [`009-push-the-zeroes.java`](./009-push-the-zeroes.java) |

---

## 🧩 Problem Summary

Given an integer array `arr` of length `n` containing numbers and zeroes, move all `0` values to the end of the array **while preserving the relative order** of every non-zero element, then print the modified array.

### Input & Output Format

- **Input:** First line contains integer `n`; second line contains `n` integers (`arr[i]`).
- **Output:** Print the space-separated elements after pushing all zeroes to the end.

### Examples

- **Input:** `4` / `0 0 0 1` → **Output:** `1 0 0 0`
- **Input:** `5` / `1 0 2 0 3` → **Output:** `1 2 3 0 0`

### Constraints

- $1 \le n \le 10^5$
- $-100 \le \text{arr}[i] \le 100$

---

## 💡 Intuition & Approach

1. Maintain a write pointer `nonZeroIndex = 0` indicating the next slot for a non-zero value.
2. Scan `i` from `0` to `n - 1`: whenever `arr[i] != 0`, write `arr[nonZeroIndex++] = arr[i]`. Because elements are visited left to right, the original relative order of non-zero entries is preserved.
3. Fill the remaining tail positions `[nonZeroIndex .. n - 1]` with `0` and print the space-delimited array using `StringBuilder`.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(n)` — One pass to compact non-zero values, one tail-zero fill pass, and one pass to format output.
- **Auxiliary Space:** `O(1)` — In-place rearrangement inside `arr` without allocating a secondary elements array.

---

## 💻 Java Solution

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt();

            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Pointer to track the position for the next non-zero element
            int nonZeroIndex = 0;

            for (int i = 0; i < n; i++) {
                if (arr[i] != 0) {
                    arr[nonZeroIndex] = arr[i];
                    nonZeroIndex++;
                }
            }

            // Fill the remaining positions with zeroes
            while (nonZeroIndex < n) {
                arr[nonZeroIndex] = 0;
                nonZeroIndex++;
            }

            // Print the resulting array
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                sb.append(arr[i]);
                if (i < n - 1) {
                    sb.append(" ");
                }
            }
            System.out.println(sb.toString());
        }
    }
}
```
