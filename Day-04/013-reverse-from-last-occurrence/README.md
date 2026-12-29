<!-- markdownlint-disable MD013 MD033 MD041 -->
# 13. Reverse from Last Occurrence

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 04 • Problem 02

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_04-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 04 Dashboard" /></a>
  <a href="./013-reverse-from-last-occurrence.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250903?moduleId=408"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Reverse from Last Occurrence](https://unstop.com/code/challenge-assessment/250903?moduleId=408) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Two Pointers`, `Array`, `String`, `AD HOC` |
| **Companies** | TCS, Infosys, Wipro |
| **Submission** | ✅ Accepted (`10 / 10` test cases passed) |
| **Complexity** | Time: `O(n)` • Space: `O(n)` |
| **Solution File** | [`013-reverse-from-last-occurrence.java`](./013-reverse-from-last-occurrence.java) |

---

## 🧩 Problem Summary

Given a string `s` consisting only of lowercase English letters and a character `ch`, reverse the substring starting from the **last occurrence** of `ch` all the way to the end of `s`. If `ch` does not appear in `s`, leave `s` unchanged.

### Input & Output Format

- **Input:** First line contains string `s` and character `ch` separated by whitespace.
- **Output:** Print the transformed string.

### Examples

- **Input:** `abc c` → **Output:** `abc` *(Last occurrence of `'c'` is at index `2`, so reversing `"c"` leaves `"abc"` unchanged)*
- **Input:** `abxcced c` → **Output:** `abxcdec` *(Last index of `'c'` is `4`; reversing `"ced"` yields `"dec"`, forming `"abxcdec"`)*

### Constraints

- $1 \le |s| \le 10^5$
- `s` contains only lowercase English letters

---

## 💡 Intuition & Approach

1. Locate the rightmost index of `ch` using `int lastIdx = s.lastIndexOf(ch)`.
2. If `lastIdx == -1`, `ch` is absent from `s`, so print `s` directly.
3. Otherwise, preserve the unchanged prefix `s.substring(0, lastIdx)` and reverse only the suffix `s.substring(lastIdx)` using `StringBuilder.reverse()`.
4. Concatenate `prefix + suffix` and print the final string.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(n)` — Finding the last index via `lastIndexOf` and reversing the suffix both run in linear time in `n = s.length()`.
- **Auxiliary Space:** `O(n)` — Allocates the prefix/suffix substrings and `StringBuilder` buffer for the transformed output.

---

## 💻 Java Solution

```java
import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String line = br.readLine();
            if (line == null || line.trim().isEmpty()) return;

            StringTokenizer st = new StringTokenizer(line);
            String s = st.nextToken();
            char ch = st.nextToken().charAt(0);

            int lastIdx = s.lastIndexOf(ch);

            if (lastIdx == -1) {
                System.out.println(s);
            } else {
                String prefix = s.substring(0, lastIdx);
                String suffix = new StringBuilder(s.substring(lastIdx)).reverse().toString();
                System.out.println(prefix + suffix);
            }
        }
    }
}
```
