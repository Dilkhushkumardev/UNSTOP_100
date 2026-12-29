<!-- markdownlint-disable MD013 MD033 MD041 -->
# 06. City Biker

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 02 • Problem 03

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_02-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 02 Dashboard" /></a>
  <a href="./006-city-biker.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250431?moduleId=406"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [City Biker](https://unstop.com/code/challenge-assessment/250431?moduleId=406) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Prefix Sum`, `Array`, `Math` |
| **Companies** | Apple, Goldman Sachs, Xome, Arcesium |
| **Complexity** | Time: `O(n)` • Space: `O(1)` |
| **Solution File** | [`006-city-biker.java`](./006-city-biker.java) |

---

## 🧩 Problem Summary

A biker starts a trip at point `0` with altitude `0`. Given an integer array `gain` of length `n` where `gain[i]` is the net altitude change between points `i` and `i + 1`, find the **highest altitude** reached across all `n + 1` points.

### Input & Output Format

- **Input:** First line has integer `n`; second line has `n` space-separated integers (`gain`).
- **Output:** Print the highest altitude reached.

### Examples

- **Input:** `5` / `-5 5 1 5 -3` → **Output:** `6` *(Altitudes: `[0, -5, 0, 1, 6, 3]`)*
- **Input:** `4` / `0 0 0 0` → **Output:** `0`
- **Input:** `4` / `1 -3 5 7` → **Output:** `10` *(Altitudes: `[0, 1, -2, 3, 10]`)*

### Constraints

- $1 \le n \le 100$
- $-100 \le \text{gain}[i] \le 100$

---

## 💡 Intuition & Approach

1. Initialize both `altitude = 0` and `highest = 0` since the biker begins at `0` meters above sea level.
2. Read each `gain[i]` on the fly, add it to the running `altitude`, and update `highest = Math.max(highest, altitude)`.
3. Print `highest` after processing all `n` segments.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(n)` — Single pass reading and accumulating `n` gains.
- **Auxiliary Space:** `O(1)` — Uses only constant scalar variables without allocating an array.

---

## 💻 Java Solution

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int altitude = 0;
        int highest = 0; // point 0 counts too

        for (int i = 0; i < n; i++) {
            altitude += sc.nextInt();
            highest = Math.max(highest, altitude);
        }

        System.out.println(highest);
        sc.close();
    }
}
```
