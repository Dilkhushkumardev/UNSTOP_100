<!-- markdownlint-disable MD013 MD033 MD041 -->
# 21. Mary and Flowers

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 06 • Problem 02

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_06-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 06 Dashboard" /></a>
  <a href="./021-mary-and-flowers.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250137?moduleId=410"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Mary and Flowers](https://unstop.com/code/challenge-assessment/250137?moduleId=410) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Two Pointers`, `Binary Search`, `Sorting`, `Array` |
| **Companies** | Accolite, Wipro, Xome |
| **Submission** | ✅ Accepted (`12 / 12` test cases passed) |
| **Complexity** | Time: `O(N)` • Space: `O(N)` |
| **Solution File** | [`021-mary-and-flowers.java`](./021-mary-and-flowers.java) |

---

## 🧩 Problem Summary

Given `N` flower quantities arranged in **non-decreasing order** and a target total `t`, find the **zero-based indexes** `(i, j)` (`i < j`) of two flower positions whose counts add up to `t`. If multiple valid pairs exist, output the **first occurrence**.

### Input & Output Format

- **Input:** First line contains two integers `N` and `t`; second line contains `N` non-decreasing integers `a[0..N-1]`.
- **Output:** Print the two zero-based indexes `i` and `j` (`i < j`) separated by a space.

### Examples

- **Input:** `7 5` / `1 2 2 4 5 7 10` → **Output:** `0 3` *(Elements at indexes `0` and `3` sum to `1 + 4 = 5`)*
- **Input:** `5 2` / `1 1 2 3 4` → **Output:** `0 1` *(Elements at indexes `0` and `1` sum to `1 + 1 = 2`)*

### Constraints

- $2 \le N \le 10^4$
- $1 \le a[i] \le 10^3$
- $2 \le t \le 2 \times 10^3$

---

## 💡 Intuition & Approach

1. Because `a` is sorted in **non-decreasing order**, initialize two opposing pointers `left = 0` and `right = n - 1`.
2. While `left < right`, evaluate `sum = a[left] + a[right]`:
   - If `sum < t`, increment `left` to raise the sum.
   - If `sum > t`, decrement `right` to lower the sum.
   - If `sum == t`, advance `right` leftward while `right > left + 1 && a[right - 1] == a[right]` so duplicate values still yield the smallest valid second index (`first occurrence`), print `left + " " + right`, and return.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N)` — Each pointer moves monotonically toward the center at most `N` steps total across the main loop and duplicate scan.
- **Auxiliary Space:** `O(N)` — Stores the input array of size `N`.

---

## 💻 Java Solution

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            // Read N and target t
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt();
            int t = sc.nextInt();

            // Read the array elements
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int left = 0;
            int right = n - 1;

            // Two-pointer approach
            while (left < right) {
                int sum = a[left] + a[right];

                if (sum == t) {
                    // Handle duplicates to get the first occurrence (smallest second index)
                    while (right > left + 1 && a[right - 1] == a[right]) {
                        right--;
                    }
                    System.out.println(left + " " + right);
                    return;
                } else if (sum < t) {
                    left++;
                } else {
                    right--;
                }
            }
        }
    }
}
```
