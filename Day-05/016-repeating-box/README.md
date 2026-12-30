<!-- markdownlint-disable MD013 MD033 MD041 -->
# 16. Repeating Box

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 05 • Problem 01

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_05-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 05 Dashboard" /></a>
  <a href="./016-repeating-box.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250490?moduleId=409"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Repeating Box](https://unstop.com/code/challenge-assessment/250490?moduleId=409) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Hash Table`, `Array` |
| **Companies** | Google, Microsoft, Netflix, Capital One, Dropbox |
| **Submission** | ✅ Accepted (`11 / 11` test cases passed) |
| **Complexity** | Time: `O(n + U)` • Space: `O(U)` |
| **Solution File** | [`016-repeating-box.java`](./016-repeating-box.java) |

---

## 🧩 Problem Summary

Kritika has a collection of `2 * n` boxes with `n` unique labels. Among them, **one box label is repeated `n` times**. Identify and print the label of that repeated box.

### Input & Output Format

- **Input:** First line contains an integer `2 * n` representing the total number of boxes. Next line contains `2 * n` space-separated integers representing the label on each box.
- **Output:** Print a single integer representing the label of the box repeated `n` times.

### Examples

- **Input:** `6` / `6 5 1 5 5 7` → **Output:** `5` *(Total `6` boxes; label `5` appears `3` times)*
- **Input:** `4` / `0 1 1 2` → **Output:** `1` *(Total `4` boxes; label `1` appears `2` times)*

### Constraints

- $2 \le n \le 5000$
- $\text{number of boxes} = 2n$
- $0 \le \text{label}[i] \le 10^4$

---

## 💡 Intuition & Approach

1. Let `boxes = 2 * n`. The repeated box appears exactly `required = boxes / 2` ($= n$) times.
2. Since every label is a bounded non-negative integer ($0 \le \text{label}[i] \le 10^4$), we can count occurrences directly in a fixed `int[10001]` frequency array instead of allocating boxed `Integer` keys in a `HashMap`.
3. Read all `boxes` labels using `BufferedReader` and `StringTokenizer` (safely handling wrapped lines) and increment `freq[label]`.
4. Scan `label` from `0` to `10000` and print the label satisfying `freq[label] == required`.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(n + U)` — Reads `2n` box labels in `O(n)` time and checks `U = 10,001` frequency buckets once.
- **Auxiliary Space:** `O(U)` — Allocates a single fixed `int[10001]` frequency array.

---

## 💻 Java Solution

```java
import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String firstLine = br.readLine();
            if (firstLine == null || firstLine.trim().isEmpty()) return;

            int boxes = Integer.parseInt(firstLine.trim());
            int required = boxes / 2;

            int[] freq = new int[10001];

            String line = br.readLine();
            StringTokenizer st = new StringTokenizer(line == null ? "" : line);
            int read = 0;
            while (read < boxes) {
                while (!st.hasMoreTokens()) {
                    line = br.readLine();
                    if (line == null) break;
                    st = new StringTokenizer(line);
                }
                if (!st.hasMoreTokens()) break;
                int label = Integer.parseInt(st.nextToken());
                freq[label]++;
                read++;
            }

            for (int label = 0; label <= 10000; label++) {
                if (freq[label] == required) {
                    System.out.println(label);
                    return;
                }
            }
        }
    }
}
```
