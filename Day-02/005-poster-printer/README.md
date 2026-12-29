<!-- markdownlint-disable MD013 MD033 MD041 -->
# 05. Poster Printer

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 02 • Problem 02

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_02-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 02 Dashboard" /></a>
  <a href="./005-poster-printer.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/301659?moduleId=406"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Poster Printer](https://unstop.com/code/challenge-assessment/301659?moduleId=406) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Frequency`, `Counting`, `Strings` |
| **Companies** | — |
| **Complexity** | Time: `O(N)` • Space: `O(1)` |
| **Solution File** | [`005-poster-printer.java`](./005-poster-printer.java) |

---

## 🧩 Problem Summary

A printing machine stamps adjacent pairs of initially white (`W`) sheets with `"BR"` or `"RB"`, overwriting any prior colors. Given a target sequence `s` of length `N` containing characters `W`, `R`, and `B`, determine if `s` can be printed.

### Input & Output Format

- **Input:** `T` test cases; each has length `N` followed by string `s`.
- **Output:** `"YES"` or `"NO"` per test case.

### Examples

- **Input:** `2` / `3`, `RBR` / `1`, `B` → **Output:** `YES`, `NO` *(`"B"` alone cannot be stamped without an `"R"`)*
- **Input:** `2` / `5`, `BRBBW` / `3`, `BRB` → **Output:** `YES`, `YES`

### Constraints

- $1 \le T \le 10^4$
- $1 \le N \le 10^5$

---

## 💡 Intuition & Approach

1. Characters `'W'` act as fixed boundaries separating independent non-white segments (since the last stamp inside a segment always leaves an `'R'` and a `'B'` together).
2. Any contiguous segment of `'R'` and `'B'` characters of length $\ge 2$ that contains **at least one `'R'` and at least one `'B'`** can always be constructed by repeatedly overwriting from the edges toward a final `"RB"` or `"BR"` anchor.
3. Conversely, any non-empty segment consisting solely of `'R'`s or solely of `'B'`s is impossible (`hasR != hasB`).
4. Scan `s` once (using a sentinel `'W'` at `i == s.length()`) to check `hasR == hasB` for every segment.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N)` per test case — Single linear pass over `s`.
- **Auxiliary Space:** `O(1)` — Only boolean flags (`possible`, `hasR`, `hasB`) beyond input/output strings.

---

## 💻 Java Solution

```java
import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            int t = Integer.parseInt(br.readLine().trim());
            StringBuilder out = new StringBuilder();

            while (t-- > 0) {
                br.readLine(); // N (not needed)
                String s = br.readLine().trim();

                boolean possible = true;
                boolean hasR = false, hasB = false;

                for (int i = 0; i <= s.length(); i++) {
                    char c = i < s.length() ? s.charAt(i) : 'W';

                    if (c == 'R') {
                        hasR = true;
                    } else if (c == 'B') {
                        hasB = true;
                    } else {
                        // a segment ends here; it must have both colors or be empty
                        if (hasR != hasB) possible = false;
                        hasR = false;
                        hasB = false;
                    }
                }
                out.append(possible ? "YES" : "NO").append('\n');
            }
            System.out.print(out);
        }
    }
}
```
