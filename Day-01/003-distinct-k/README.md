<!-- markdownlint-disable MD013 MD033 MD041 -->
# 03. Distinct K

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 01 • Problem 03

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_01-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 01 Dashboard" /></a>
  <a href="./003-distinct-k.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250739?moduleId=372"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Distinct K](https://unstop.com/code/challenge-assessment/250739?moduleId=372) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Array`, `Counting`, `Hash Map`, `Sorting`, `Strings` |
| **Companies** | Amazon |
| **Complexity** | Time: `O(N · L)` • Space: `O(N · L)` |
| **Solution File** | [`003-distinct-k.java`](./003-distinct-k.java) |

---

## 🧩 Problem Summary

Given a collection of `N` strings (some possibly duplicated) and an integer `k`, find the `k`-th unique string (appearing exactly once) in the original input order. Print `-1` if fewer than `k` unique strings exist.

### Input & Output Format

- **Input:** First line has `N`, next `N` lines contain strings, and the final line contains `k`.
- **Output:** The `k`-th distinct string, or `-1`.

### Examples

- **Input:** `6` / `d`, `b`, `c`, `b`, `c`, `a` / `2` → **Output:** `a` *(Distinct strings in order: `"d"`, `"a"`)*
- **Input:** `3` / `dac`, `ba`, `a` / `1` → **Output:** `dac` *(All 3 are unique; 1st is `"dac"`)*

### Constraints

- $1 \le N \le 10^3$
- $1 \le \text{String.length()} \le 10^3$

---

## 💡 Intuition & Approach

1. Store all `N` strings in an array `arr` to preserve their original order while building a frequency map `HashMap<String, Integer> freq`.
2. Iterate through `arr` from index `0` to `N - 1`, incrementing a `count` whenever `freq.get(s) == 1`.
3. As soon as `count == k`, print `s` and return; if the loop completes without reaching `k`, print `-1`.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N · L)` — Reading, hashing, and comparing `N` strings of average length `L`.
- **Auxiliary Space:** `O(N · L)` — Storing up to `N` strings in `arr` and `freq`.

---

## 💻 Java Solution

```java
import java.util.*;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            sc.nextLine(); // newline consume karo

            String[] arr = new String[n];
            Map<String, Integer> freq = new HashMap<>();

            // Step 1: Strings read karo aur frequency count karo
            for (int i = 0; i < n; i++) {
                String s = sc.nextLine().trim();
                arr[i] = s;
                freq.put(s, freq.getOrDefault(s, 0) + 1);
            }

            int k = sc.nextInt();

            // Step 2: Original order mein k-th distinct string find karo
            int count = 0;
            for (String s : arr) {
                if (freq.get(s) == 1) {
                    count++;
                    if (count == k) {
                        System.out.println(s);
                        return;
                    }
                }
            }

            // Agar k distinct strings nahi hain
            System.out.println(-1);
        }
    }
}
```
