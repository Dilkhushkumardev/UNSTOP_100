<!-- markdownlint-disable MD013 MD033 MD041 -->
# 23. Beer Purchase

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 06 • Problem 04

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_06-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 06 Dashboard" /></a>
  <a href="./023-beer-purchase.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/306969?moduleId=410"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Beer Purchase](https://unstop.com/code/challenge-assessment/306969?moduleId=410) |
| **Difficulty** | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) (`120 Points`) |
| **Topics** | `Binary Search`, `Math`, `Array` |
| **Companies** | Spotify, Intuit, Microsoft, Amazon |
| **Submission** | ✅ Accepted (`12 / 12` test cases passed) |
| **Complexity** | Time: `O(N log N)` • Space: `O(N)` |
| **Solution File** | [`023-beer-purchase.java`](./023-beer-purchase.java) |

---

## 🧩 Problem Summary

You have a daily budget of `X` coins and `N` shops, where shop `i` initially sells one bottle of beer for `A[i]` coins. You may buy at most one bottle per shop per day, and every shop's bottle price rises by **1 coin per day**. Find the **total number of beer bottles** you can buy before all shops exceed your daily budget.

### Input & Output Format

- **Input:** First line contains two space-separated integers `N` and `X` (number of shops and daily budget). Second line contains `N` space-separated integers representing Day 1 bottle prices.
- **Output:** Print the total number of beer bottles purchasable across all valid days.

### Examples

- **Input:** `5 9` / `10 20 30 40 50` → **Output:** `0` *(Every shop starts above daily budget `9` even on Day 1)*
- **Input:** `3 7` / `2 1 2` → **Output:** `11` *(Day 1: `3`, Day 2: `2`, Day 3: `2`, Days 4–7: `1` bottle/day → `11` total)*

### Constraints

- $1 \le N \le 2 \times 10^5$
- $1 \le X \le 10^9$
- $1 \le A[i] \le 10^9$

---

## 💡 Intuition & Approach

1. Because every shop's price grows uniformly by `+1` each day, ordering `a[]` ascending preserves optimality on every day—it is always best to pick the `k` cheapest shops (`a[0 .. k - 1]`).
2. Maintain a running sum `prefixSum` of the `k` cheapest Day-1 prices (`k = 1 .. N`):
   - On Day `d` (`1`-indexed), buying from all `k` cheapest shops costs `prefixSum + k * (d - 1)`.
   - If `prefixSum > x`, even Day 1 exceeds the daily budget, so `break` immediately.
   - Otherwise, those `k` shops stay within budget for `days = (x - prefixSum) / k + 1` total days; summing `days` over `k` counts total bottles across all days in one linear pass without simulating day-by-day.
3. Store `x`, `a[]`, `prefixSum`, and `totalBottles` as `long` to avoid 32-bit integer overflow when `X <= 10^9` and `N <= 2 * 10^5`.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N log N)` — Sorting `N` shop prices takes `O(N log N)`, followed by an `O(N)` prefix-sum accumulation pass.
- **Auxiliary Space:** `O(N)` — Stores the `long[] a` array of length `N`.

---

## 💻 Java Solution

```java
import java.util.Arrays;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt();
            long x = sc.nextLong();

            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }

            // Sort prices to always buy from the cheapest shops first
            Arrays.sort(a);

            long totalBottles = 0;
            long prefixSum = 0;

            for (int k = 1; k <= n; k++) {
                prefixSum += a[k - 1];

                // If even the k cheapest shops exceed budget on Day 1, stop
                if (prefixSum > x) {
                    break;
                }

                // Number of days we can buy from at least k shops
                long days = (x - prefixSum) / k + 1;
                totalBottles += days;
            }

            System.out.println(totalBottles);
        }
    }
}
```
