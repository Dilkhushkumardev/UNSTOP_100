<!-- markdownlint-disable MD013 MD033 MD041 -->
# 29. Find Class_id

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 08 • Problem 02

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_08-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 08 Dashboard" /></a>
  <a href="./029-find-class-id.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/261859?moduleId=412"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Find Class_id](https://unstop.com/code/challenge-assessment/261859?moduleId=412) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Binary Search`, `Array` |
| **Companies** | eBay, Yatra.com, Ola |
| **Submission** | ✅ Accepted (`11 / 11` test cases passed) |
| **Complexity** | Time: `O(N)` • Space: `O(N)` |
| **Solution File** | [`029-find-class-id.java`](./029-find-class-id.java) |

---

## 🧩 Problem Summary

In a school, the student strength of each class is stored in a `0`-indexed array `arr`, where `arr[i]` denotes the number of students in class `class_id = i`. Print `X`, the `class_id` of the first class whose student count is greater than or equal to its adjacent previous class and adjacent next class (`arr[0] >= arr[1]` holds for the first element, and `arr[n - 1] >= arr[n - 2]` holds for the last element).

### Input & Output Format

- **Input:** The first line contains an integer `n` denoting the array size. The second line contains `n` space-separated integers representing `arr`.
- **Output:** Print a single integer representing the first valid peak `class_id` `X`.

### Examples

- **Input:** `n = 3`, `arr = [0, 1, 0]` → **Output:** `1` *(`arr[1] = 1` is greater than both neighbors `0` and `0`, giving `class_id = 1`)*
- **Input:** `n = 9`, `arr = [1, 2, 3, 4, 5, 5, 6, 7, 54]` → **Output:** `4` *(At index `4`, strength `5` is greater than previous `4` and equal to next `5`, making `4` the first valid `class_id`)*

### Constraints

- $3 \le \text{arr.length} \le 10^4$
- $0 \le \text{arr}[i] \le 10^6$
- `arr` is guaranteed to be a mountain array

---

## 💡 Intuition & Approach

1. Traverse left to right from index `i = 0` to `n - 1` so the very first qualifying local peak `class_id` is returned immediately—handling plateaus (adjacent equal strengths such as `5, 5` in Sample 1) without skipping an earlier valid index.
2. Safely evaluate neighbor bounds at both ends with short-circuit checks: `greaterOrEqualLeft = (i == 0) || (arr[i] >= arr[i - 1])` and `greaterOrEqualRight = (i == n - 1) || (arr[i] >= arr[i + 1])`.
3. Return `i` as soon as both `greaterOrEqualLeft` and `greaterOrEqualRight` hold (returning `-1` as a fallback if none exists).

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N)` — Performs a single linear pass across at most `N` elements with constant work per index.
- **Auxiliary Space:** `O(N)` — Stores the `N` input values in `int[] arr` (using only `O(1)` extra scalar variables inside `findPeakClassId`).

---

## 💻 Java Solution

```java
import java.util.Scanner;

class Main {

    public static int findPeakClassId(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            boolean greaterOrEqualLeft = (i == 0) || (arr[i] >= arr[i - 1]);
            boolean greaterOrEqualRight = (i == n - 1) || (arr[i] >= arr[i + 1]);

            if (greaterOrEqualLeft && greaterOrEqualRight) {
                return i;
            }
        }

        return -1; // Should not reach here for a valid mountain array
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (sc.hasNextInt()) {
                int n = sc.nextInt();
                int[] arr = new int[n];

                for (int i = 0; i < n; i++) {
                    arr[i] = sc.nextInt();
                }

                System.out.println(findPeakClassId(arr));
            }
        }
    }
}
```
