<!-- markdownlint-disable MD013 MD033 MD041 -->
# 08. Basketball Game

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 03 • Problem 01

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_03-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 03 Dashboard" /></a>
  <a href="./008-basketball-game.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250404?moduleId=407"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Basketball Game](https://unstop.com/code/challenge-assessment/250404?moduleId=407) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Array`, `Stack` |
| **Companies** | Facebook, Amazon, Microsoft, Qualcomm, Walmart |
| **Complexity** | Time: `O(n)` • Space: `O(n)` |
| **Solution File** | [`008-basketball-game.java`](./008-basketball-game.java) |

---

## 🧩 Problem Summary

Starting with an empty score record, process `n` string operations (`ops[i]`) sequentially:

- **Integer `x`:** Record a new round score `x`.
- **`+`:** Record a new score equal to the sum of the previous two valid scores.
- **`D`:** Record a new score equal to double the previous valid score.
- **`C`:** Invalidate and remove the previous valid score from the record.

Return the sum of all remaining scores after processing every operation.

### Input & Output Format

- **Input:** First line contains integer `n`; second line contains `n` space-separated operation strings.
- **Output:** Print the sum of all scores remaining in the record.

### Examples

- **Input:** `8` / `1 2 + C D 8 D +` → **Output:** `55` *(Record trace: `[1]` → `[1, 2]` → `[1, 2, 3]` → `[1, 2]` → `[1, 2, 4]` → `[1, 2, 4, 8]` → `[1, 2, 4, 8, 16]` → `[1, 2, 4, 8, 16, 24]`)*
- **Input:** `7` / `3 4 + D C D +` → **Output:** `49` *(Record trace: `[3]` → `[3, 4]` → `[3, 4, 7]` → `[3, 4, 7, 14]` → `[3, 4, 7]` → `[3, 4, 7, 14]` → `[3, 4, 7, 14, 21]`)*

### Constraints

- $1 \le \text{ops.length} \le 10^3$
- `ops[i]` is `"C"`, `"D"`, `"+"`, or an integer string in $[-3 \times 10^4, 3 \times 10^4]$
- `"+"` always has at least two prior valid scores; `"C"` and `"D"` always have at least one

---

## 💡 Intuition & Approach

1. Use an `ArrayList<Integer>` (`record`) as a stack supporting constant-time access to both the last element (`size - 1`) and second-to-last element (`size - 2`).
2. Iterate over the `n` operations:
   - `"C"` removes the tail element.
   - `"D"` appends `2 * record.get(size - 1)`.
   - `"+"` appends `record.get(size - 1) + record.get(size - 2)`.
   - Any numeric token parses cleanly with `Integer.parseInt(op)` and appends to `record`.
3. Sum all remaining elements in `record` and print `totalSum`.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(n)` — Each operation performs `O(1)` amortized work on `record`, followed by a linear pass to total remaining scores.
- **Auxiliary Space:** `O(n)` — At most `n` scores are stored simultaneously in `record`.

---

## 💻 Java Solution

```java
import java.util.*;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt();

            List<Integer> record = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                String op = sc.next();

                if (op.equals("C")) {
                    // Invalidate/remove the previous score
                    record.remove(record.size() - 1);
                } else if (op.equals("D")) {
                    // Double the previous score
                    int prev = record.get(record.size() - 1);
                    record.add(prev * 2);
                } else if (op.equals("+")) {
                    // Sum of the previous two scores
                    int last = record.get(record.size() - 1);
                    int secondLast = record.get(record.size() - 2);
                    record.add(last + secondLast);
                } else {
                    // Record a new integer score
                    record.add(Integer.parseInt(op));
                }
            }

            // Calculate the sum of all remaining scores
            int totalSum = 0;
            for (int score : record) {
                totalSum += score;
            }

            System.out.println(totalSum);
        }
    }
}
```
