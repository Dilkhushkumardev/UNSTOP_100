<!-- markdownlint-disable MD013 MD033 MD041 -->
# 22. Non-overlapping Intervals

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 06 • Problem 03

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_06-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 06 Dashboard" /></a>
  <a href="./022-non-overlapping-intervals.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250531?moduleId=410"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Non-overlapping Intervals](https://unstop.com/code/challenge-assessment/250531?moduleId=410) |
| **Difficulty** | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) (`120 Points`) |
| **Topics** | `Greedy`, `Sorting` |
| **Companies** | Tech Mahindra, Faceset, Byjus |
| **Submission** | ✅ Accepted (`12 / 12` test cases passed) |
| **Complexity** | Time: `O(n log n)` • Space: `O(n)` |
| **Solution File** | [`022-non-overlapping-intervals.java`](./022-non-overlapping-intervals.java) |

---

## 🧩 Problem Summary

Given an array of intervals where `intervals[i] = [start_i, end_i]`, return **the minimum number of intervals you need to remove to make the rest of the intervals non-overlapping**.

### Input & Output Format

- **Input:** First line contains integer `n` denoting the number of rows (intervals); second line contains integer `m` (always `2`). Next `n` lines each contain two space-separated integers denoting `start` and `end`.
- **Output:** Display the minimum number of intervals you need to remove to make the rest of the intervals non-overlapping.

### Examples

- **Input:** `3` / `2` / `1 2` / `1 2` / `1 2` → **Output:** `2` *(Remove two `[1, 2]` intervals so the remaining interval does not overlap)*
- **Input:** `1` / `2` / `2 3` → **Output:** `0` *(A single interval already has no overlaps)*

### Constraints

- $1 \le \text{intervals.length} \le 10^5$
- $\text{intervals}[i].\text{length} = 2$
- $-5 \times 10^4 \le \text{start}_i < \text{end}_i \le 5 \times 10^4$

---

## 💡 Intuition & Approach

1. Sort all intervals in **ascending order of their end time** (`Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]))`). Keeping whichever interval finishes earliest maximizes the remaining timeline available for later intervals.
2. Track `lastEnd = Integer.MIN_VALUE` and `removals = 0` while iterating through the sorted intervals:
   - If `interval[0] < lastEnd`, it overlaps with the previously kept interval (and ends no earlier than `lastEnd`), so removing the current interval (`removals++`) is always greedy-optimal.
   - Otherwise (`interval[0] >= lastEnd`, treating touching endpoints like `[1, 2]` and `[2, 3]` as non-overlapping), keep it and set `lastEnd = interval[1]`.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(n log n)` — Sorting the `n` intervals dominates runtime; the single greedy pass afterward runs in `O(n)`.
- **Auxiliary Space:** `O(n)` — Stores the `n x 2` intervals array (plus sorting buffer).

---

## 💻 Java Solution

```java
import java.util.Arrays;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt(); // Number of rows (intervals)
            int m = sc.nextInt(); // Always 2

            int[][] intervals = new int[n][m];
            for (int i = 0; i < n; i++) {
                intervals[i][0] = sc.nextInt();
                intervals[i][1] = sc.nextInt();
            }

            // Sort intervals by their end time in ascending order
            Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

            int removals = 0;
            int lastEnd = Integer.MIN_VALUE;

            for (int[] interval : intervals) {
                if (interval[0] < lastEnd) {
                    // Overlapping interval, remove it
                    removals++;
                } else {
                    // Non-overlapping, keep it and update lastEnd
                    lastEnd = interval[1];
                }
            }

            System.out.println(removals);
        }
    }
}
```
