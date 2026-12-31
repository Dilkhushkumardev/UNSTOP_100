<!-- markdownlint-disable MD013 MD033 MD041 -->
# 20. Convert it

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 06 • Problem 01

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_06-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 06 Dashboard" /></a>
  <a href="./020-convert-it.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/306079?moduleId=410"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Convert it](https://unstop.com/code/challenge-assessment/306079?moduleId=410) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Prefix Sum`, `Array`, `Data structure and algorithm` |
| **Companies** | Wipro, Accenture |
| **Submission** | ✅ Accepted (`12 / 12` test cases passed) |
| **Complexity** | Time: `O(N)` • Space: `O(N)` |
| **Solution File** | [`020-convert-it.java`](./020-convert-it.java) |

---

## 🧩 Problem Summary

Given an integer array `A` of size `N`, modify every element `A[i]` by adding the **prefix maximum** encountered from index `0` up through index `i` (i.e., `A'[i] = A[i] + max_{0 <= j <= i} A[j]`). Print the resulting array.

### Input & Output Format

- **Input:** First line contains integer `N`; second line contains `N` space-separated integers `A[0..N-1]`.
- **Output:** Print the `N` modified elements separated by spaces.

### Examples

- **Input:** `1` / `12` → **Output:** `24` *(Maximum up to index `0` is `12`; `12 + 12 = 24`)*
- **Input:** `3` / `1 2 3` → **Output:** `2 4 6` *(Prefix maxima are `1, 2, 3`, giving `[1+1, 2+2, 3+3]`)*

### Constraints

- $1 \le N \le 100$
- $0 \le A[i] \le 10^4$

---

## 💡 Intuition & Approach

1. Maintain a running maximum `maxSoFar` initialized to `Integer.MIN_VALUE`.
2. Scan left-to-right from `i = 0` to `n - 1`:
   - First update `maxSoFar = Math.max(maxSoFar, arr[i])` so index `i` includes `arr[i]` itself before modifying `arr[i]`.
   - Set `arr[i] = arr[i] + maxSoFar`.
3. Print all elements space-separated on a single line.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N)` — Computes running prefix maxima and updates elements in a single linear pass over the array.
- **Auxiliary Space:** `O(N)` — Stores the `N` integers read from standard input (can also be processed on-the-fly in `O(1)` extra space).

---

## 💻 Java Solution

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            // Read the size of the array
            if (!scanner.hasNextInt()) return;
            int n = scanner.nextInt();

            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = scanner.nextInt();
            }

            // Variable to track the maximum value encountered so far
            int maxSoFar = Integer.MIN_VALUE;

            // Modify the array
            for (int i = 0; i < n; i++) {
                maxSoFar = Math.max(maxSoFar, arr[i]);
                arr[i] = arr[i] + maxSoFar;
            }

            // Print the modified array
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i]);
                if (i < n - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
```
