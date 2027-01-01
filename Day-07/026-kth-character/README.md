<!-- markdownlint-disable MD013 MD033 MD041 -->
# 26. Kth Character

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 07 • Problem 03

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_07-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 07 Dashboard" /></a>
  <a href="./026-kth-character.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250173?moduleId=411"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Kth Character](https://unstop.com/code/challenge-assessment/250173?moduleId=411) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Math`, `Strings`, `Two Pointers` |
| **Companies** | Wipro, TCS, IHS |
| **Submission** | ✅ Accepted (`12 / 12` test cases passed) |
| **Complexity** | Time: `O(N)` • Space: `O(N)` |
| **Solution File** | [`026-kth-character.java`](./026-kth-character.java) |

---

## 🧩 Problem Summary

Jack has a string `s` of `n` lowercase Latin letters. If the string is reversed (first character moves to last, second to second-last, and so on), find and print the **k-th** (`1`-indexed) character in the reversed string without needing to construct it physically.

### Input & Output Format

- **Input:** First line contains two space-separated integers `n` and `k` (string length and `1`-based target position in the reversed string). Second line contains string `s` of length `n`.
- **Output:** Print a single character representing the `k`-th character of the reversed string.

### Examples

- **Input:** `5 2` / `abdfa` → **Output:** `f` *(Reversed `"afdba"`: `2`-nd character maps to `s.charAt(5 - 2) = s.charAt(3) = 'f'`)*
- **Input:** `4 4` / `bbxn` → **Output:** `b` *(Reversed `"nxbb"`: `4`-th character maps to `s.charAt(4 - 4) = s.charAt(0) = 'b'`)*

### Constraints

- $1 \le k \le n \le 10^6$
- `s` contains only lowercase Latin letters (`'a'`–`'z'`)

---

## 💡 Intuition & Approach

1. Reversing a string of length `n` maps index `0` to `n - 1`, index `1` to `n - 2`, and in general places original index `n - k` at `1`-based position `k`.
2. Read `n`, `k`, and `s` using `BufferedReader` for fast `O(N)` input ingestion (`N <= 10^6`).
3. Directly print `s.charAt(n - k)` in `O(1)` without allocating a reversed copy.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N)` — Reading the length-`n` input string takes linear time, followed by an `O(1)` character lookup at `n - k`.
- **Auxiliary Space:** `O(N)` — Stores the input string `s` of length `n` (`O(1)` extra working space beyond input storage).

---

## 💻 Java Solution

```java
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String firstLine = br.readLine();
            if (firstLine == null) return;

            StringTokenizer st = new StringTokenizer(firstLine);
            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());

            String secondLine = br.readLine();
            if (secondLine == null) return;
            String s = secondLine.trim();

            // The k-th character in the reversed string corresponds to
            // index (n - k) in the original 0-indexed string.
            System.out.println(s.charAt(n - k));
        }
    }
}
```
