<!-- markdownlint-disable MD013 MD033 MD041 -->
# 24. Recent Submissions

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 07 • Problem 01

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_07-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 07 Dashboard" /></a>
  <a href="./024-recent-submissions.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250231?moduleId=411"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Recent Submissions](https://unstop.com/code/challenge-assessment/250231?moduleId=411) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Array`, `Binary Search`, `Queue`, `Hash Map`, `Hashing` |
| **Companies** | TCS, Infosys, Wipro |
| **Submission** | ✅ Accepted (`12 / 12` test cases passed) |
| **Complexity** | Time: `O(N)` • Space: `O(N)` |
| **Solution File** | [`024-recent-submissions.java`](./024-recent-submissions.java) |

---

## 🧩 Problem Summary

Steve makes `N` submissions at strictly increasing timestamps `t` (`arr[0 .. N - 1]`). Whenever he submits at time `t`, any queued submission made `5000` or more seconds earlier (`arr[right] - arr[left] >= 5000`) is removed from the submission queue. Find the **maximum size of the submission queue** observed at any point.

### Input & Output Format

- **Input:** First line contains integer `N` (number of submissions). Second line contains `N` space-separated strictly increasing timestamps `arr[0 .. N - 1]`.
- **Output:** Print a single integer denoting the maximum queue size reached.

### Examples

- **Input:** `3` / `300 6000 100000` → **Output:** `1` *(Each new submission evicts the previous one, so queue size stays `1`)*
- **Input:** `4` / `1 100 5000 5002` → **Output:** `3` *(At `5002`, timestamp `1` expires while `[100, 5000, 5002]` remain active)*

### Constraints

- $1 \le N \le 10^5$
- $1 \le \text{arr}[i] \le 10^8$
- $\text{arr}[i] < \text{arr}[i + 1]$ *(strictly increasing timestamps)*

---

## 💡 Intuition & Approach

1. Because timestamps in `arr[]` are strictly increasing, active submissions at any instant always form a contiguous sliding window `arr[left .. right]`.
2. Advance `right` from `0` to `n - 1`:
   - While `arr[right] - arr[left] >= 5000`, increment `left` to evict expired timestamps from the front of the queue.
   - Update `maxQueueSize = Math.max(maxQueueSize, right - left + 1)`.
3. Print `maxQueueSize` after processing all `N` submissions.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N)` — Each index advances `right` once and `left` at most once across the entire array.
- **Auxiliary Space:** `O(N)` — Stores the `N` timestamps in `arr[]` (window tracking itself uses `O(1)` extra space).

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

            int left = 0;
            int maxQueueSize = 0;

            for (int right = 0; right < n; right++) {
                // Remove submissions made 5000 or more seconds before the current submission
                while (arr[right] - arr[left] >= 5000) {
                    left++;
                }

                // Current active queue size is (right - left + 1)
                int currentSize = right - left + 1;
                maxQueueSize = Math.max(maxQueueSize, currentSize);
            }

            System.out.println(maxQueueSize);
        }
    }
}
```
