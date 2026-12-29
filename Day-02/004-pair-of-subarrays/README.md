<!-- markdownlint-disable MD013 MD033 MD041 -->
# 04. Pair of Subarrays

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 02 • Problem 01

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_02-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 02 Dashboard" /></a>
  <a href="./004-pair-of-subarrays.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/305915?moduleId=406"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Pair of Subarrays](https://unstop.com/code/challenge-assessment/305915?moduleId=406) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Hashing`, `Hash Map`, `Brute Force` |
| **Companies** | — |
| **Complexity** | Time: `O(N²)` • Space: `O(N²)` |
| **Solution File** | [`004-pair-of-subarrays.java`](./004-pair-of-subarrays.java) |

---

## 🧩 Problem Summary

Given an array `A` of size `N`, count the number of unique pairs of **non-overlapping** subarrays `([L1, R1], [L2, R2])` (`1 <= L <= R <= N`) that have the **same sum**. Order of the two subarrays in a pair does not matter.

### Input & Output Format

- **Input:** First line contains integer `N`. Second line contains `N` space-separated integers of array `A`.
- **Output:** Print a single integer representing the number of valid pairs.

### Examples

- **Input:** `4` / `1 -1 2 -2` → **Output:** `2` *(`[1, -1]` & `[2, -2]` with sum `0`; `[1]` & `[-1, 2]` with sum `1`)*
- **Input:** `3` / `1 2 3` → **Output:** `1` *(`[1, 2]` & `[3]` with sum `3`)*

### Constraints

- $1 \le N \le 2000$
- $-10^9 \le A[i] \le 10^9$

---

## 💡 Intuition & Approach

1. Precompute 1-based prefix sums in a `long[]` array (since sums can reach $2000 \times 10^9 = 2 \times 10^{12}$, overflowing 32-bit `int`).
2. Sweep the split index `i` from `1` to `N`, representing the exact starting index of the second (right) subarray.
3. Before checking subarrays starting at `i`, insert all left subarrays ending at `i - 1` (`[l .. i-1]` for `1 <= l < i`) into `map`.
4. Then for every right subarray starting at `i` (`[i .. r]` for `i <= r <= N`), add `map.getOrDefault(sum, 0)` to `count`. Because `R1 < i == L2` holds uniquely for every unordered non-overlapping pair, each pair is counted once.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N²)` — Across `i = 1..N`, the two inner loops run `(i - 1) + (N - i + 1) = N` steps per `i`.
- **Auxiliary Space:** `O(N²)` — `HashMap<Long, Integer>` can store up to $N(N+1)/2$ distinct subarray sums.

---

## 💻 Java Solution

```java
import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            StreamTokenizer st = new StreamTokenizer(br);
            st.nextToken();
            int n = (int) st.nval;

            long[] prefix = new long[n + 1];
            for (int i = 1; i <= n; i++) {
                st.nextToken();
                prefix[i] = prefix[i - 1] + (long) st.nval;
            }

            HashMap<Long, Integer> map = new HashMap<>();
            long count = 0;

            // i = starting index of the second (right) subarray
            for (int i = 1; i <= n; i++) {
                // add all subarrays that end at i - 1
                for (int l = 1; l < i; l++) {
                    long sum = prefix[i - 1] - prefix[l - 1];
                    map.merge(sum, 1, Integer::sum);
                }
                // match all subarrays that start at i
                for (int r = i; r <= n; r++) {
                    long sum = prefix[r] - prefix[i - 1];
                    count += map.getOrDefault(sum, 0);
                }
            }

            System.out.println(count);
        }
    }
}
```
