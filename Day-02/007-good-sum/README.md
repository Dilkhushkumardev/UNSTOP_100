<!-- markdownlint-disable MD013 MD033 MD041 -->
# 07. Good Sum

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 02 • Problem 04

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_02-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 02 Dashboard" /></a>
  <a href="./007-good-sum.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/302515?moduleId=406"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Good Sum](https://unstop.com/code/challenge-assessment/302515?moduleId=406) |
| **Difficulty** | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) (`120 Points`) |
| **Topics** | `Stack`, `Array` |
| **Companies** | Phonepay, Accenture |
| **Complexity** | Time: `O(N)` • Space: `O(N)` |
| **Solution File** | [`007-good-sum.java`](./007-good-sum.java) |

---

## 🧩 Problem Summary

Process an array `A` of size `N` from left to right. Whenever a negative element `X` is encountered:

- Remove the minimum number of consecutive elements immediately before `X` in the current modified array whose sum is $\ge |X|$ (or remove all preceding elements if their total sum is $< |X|$).
- Replace `X` with `|X|`.

Return the sum of all remaining elements after all operations complete.

### Input & Output Format

- **Input:** First line contains `N`; second line contains `N` array elements.
- **Output:** Print the final sum after all operations.

### Examples

- **Input:** `5` / `4 2 2 3 -6` → **Output:** `10` *(`-6` removes `{2, 2, 3}` with sum `7 >= 6`, leaving `[4, 6]`)*
- **Input:** `7` / `2 -1 3 4 -4 2 3` → **Output:** `13` *(`-1` removes `2`; `-4` removes `4`, leaving `[1, 3, 4, 2, 3]`)*

### Constraints

- $1 \le N \le 10^5$
- $-10^4 \le A[i] \le 10^4$

---

## 💡 Intuition & Approach

1. Because removals always happen from the right end of the currently processed prefix (immediately before `X`), a stack naturally models the modified array.
2. Notice every negative element pushed onto the stack is first converted to positive `|X|`, so all elements stored in the stack are non-negative—meaning popping more elements monotonically increases `removed`.
3. Maintain a primitive `int[] stack` and a running `long total`. When `x < 0`, pop values while `top > 0 && removed < -x`, subtract them from `total`, and push `-x`.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N)` — Amortized linear time because each element is pushed once and popped at most once.
- **Auxiliary Space:** `O(N)` — Primitive `int[] stack` of capacity `N`.

---

## 💻 Java Solution

```java
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            StreamTokenizer st = new StreamTokenizer(br);

            st.nextToken();
            int n = (int) st.nval;

            int[] stack = new int[n];
            int top = 0;      // number of elements in the stack
            long total = 0;   // sum of elements in the stack

            for (int i = 0; i < n; i++) {
                st.nextToken();
                int x = (int) st.nval;

                if (x < 0) {
                    int need = -x;
                    int removed = 0;

                    while (top > 0 && removed < need) {
                        int value = stack[--top];
                        removed += value;
                        total -= value;
                    }
                    x = need;
                }

                stack[top++] = x;
                total += x;
            }

            System.out.println(total);
        }
    }
}
```
