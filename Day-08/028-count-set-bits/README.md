<!-- markdownlint-disable MD013 MD033 MD041 -->
# 28. Count set bits

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 08 • Problem 01

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_08-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 08 Dashboard" /></a>
  <a href="./028-count-set-bits.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250206?moduleId=412"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Count set bits](https://unstop.com/code/challenge-assessment/250206?moduleId=412) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Math`, `Bit-Manipulation` |
| **Companies** | Amazon, Adobe |
| **Submission** | ✅ Accepted (`14 / 14` test cases passed) |
| **Complexity** | Time: `O(log N)` • Space: `O(1)` |
| **Solution File** | [`028-count-set-bits.java`](./028-count-set-bits.java) |

---

## 🧩 Problem Summary

Given an integer `N`, convert each integer from `1` to `N` into its binary form (`1`'s and `0`'s) and calculate the total number of occurrences of `'1'` (set bits) across all of those binary representations.

### Input & Output Format

- **Input:** A single integer `N`.
- **Output:** Print a single integer equal to the total count of `'1'` bits in the binary representations of all numbers from `1` to `N`.

### Examples

- **Input:** `4` → **Output:** `5` *(Binary representations: `1 -> 0001 (1)`, `2 -> 0010 (1)`, `3 -> 0011 (2)`, `4 -> 0100 (1)`; total `1 + 1 + 2 + 1 = 5`)*
- **Input:** `5` → **Output:** `7` *(Adds `5 -> 0101 (2)` to the previous count: `5 + 2 = 7`)*

### Constraints

- $0 < N \le 10^7$

---

## 💡 Intuition & Approach

1. Instead of looping over every number `1 .. N` (which takes `O(N log N)`), count the contribution of each binary bit position `i` independently (`factor = 2^i` for `factor = 1, 2, 4, ... <= n`).
2. Across the `n + 1` numbers `0 .. n`, bit `i` alternates in repeating cycles of length `cycleLength = 2 * factor`: the first `factor` entries have bit `i = 0`, and the next `factor` entries have bit `i = 1`.
3. Add `fullCycles * factor` for complete cycles (`fullCycles = (n + 1) / cycleLength`), and if `remainder = (n + 1) % cycleLength > factor`, add `remainder - factor` extra set bits from the partial cycle. Accumulate everything safely in `long`.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(log N)` — Doubles `factor` at each step until `factor > N`, performing constant arithmetic work per bit position (`floor(log2 N) + 1` iterations).
- **Auxiliary Space:** `O(1)` — Uses only constant scalar `long` variables.

---

## 💻 Java Solution

```java
import java.util.Scanner;

class Main {
    public static long countTotalSetBits(long n) {
        long totalSetBits = 0;
        long factor = 1; // Represents 2^i (1, 2, 4, 8, ...)

        while (factor <= n) {
            long cycleLength = factor * 2;

            // Total complete cycles from 0 to n
            long fullCycles = (n + 1) / cycleLength;
            totalSetBits += fullCycles * factor;

            // Remaining numbers in the incomplete cycle
            long remainder = (n + 1) % cycleLength;
            if (remainder > factor) {
                totalSetBits += remainder - factor;
            }

            factor *= 2; // Move to the next bit position
        }

        return totalSetBits;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (sc.hasNextLong()) {
                long n = sc.nextLong();
                System.out.println(countTotalSetBits(n));
            }
        }
    }
}
```
