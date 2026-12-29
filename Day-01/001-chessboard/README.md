<!-- markdownlint-disable MD013 MD033 MD041 -->
# 01. CHESSBOARD

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 01 • Problem 01

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_01-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 01 Dashboard" /></a>
  <a href="./001-chessboard.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250904?moduleId=372"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [CHESSBOARD](https://unstop.com/code/challenge-assessment/250904?moduleId=372) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `String`, `Array` |
| **Companies** | Facebook, MakeMyTrip, Citadel, Hike, Spotify |
| **Complexity** | Time: `O(1)` • Space: `O(1)` |
| **Solution File** | [`001-chessboard.java`](./001-chessboard.java) |

---

## 🧩 Problem Summary

<img src="https://d8it4huxumps7.cloudfront.net/uploads/courseDetails/628db68ec030d_picture_1.png" alt="Standard Chessboard Representation" />

Above is the standard representation of a chessboard. This could be imagined as a 2D cartesian plane, with the x-axis represented by the alphabets (`a`–`h`) and the y-axis by the numbers (`1`–`8`). Given coordinates in the form of a string `s`, print whether that cell is `White` or `Black`.

### Input & Output Format

- **Input:** First line contains a string `s`.
- **Output:** Print `White` or `Black`.

### Examples

- **Input:** `b2` → **Output:** `Black` *(self explanatory)*
- **Input:** `a1` → **Output:** `Black` *(`a1` is black in the diagram)*

### Constraints

- $|s| = 2$ (`'a' <= s[0] <= 'h'`, `'1' <= s[1] <= '8'`)

---

## 💡 Intuition & Approach

1. Map the column letter `'a'..'h'` to `1..8` using `col = colChar - 'a' + 1`, and convert the row digit `'1'..'8'` to `1..8` using `row = rowChar - '0'`.
2. Notice that `"a1"` maps to `(1, 1)` with sum `2` (even) and is `"Black"`. Every step horizontally or vertically shifts the coordinate sum by `1`, alternating the square color.
3. Therefore, if `(col + row) % 2 == 0`, return `"Black"`; otherwise return `"White"`.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(1)` — Two character lookups and constant-time arithmetic.
- **Auxiliary Space:** `O(1)` — Only primitive integer variables are used.

---

## 💻 Java Solution

```java
import java.util.Scanner;

class Main {

    public static String determineColor(String s) {
        char colChar = s.charAt(0); // 'a' to 'h'
        char rowChar = s.charAt(1); // '1' to '8'

        // Convert column letter to number: a=1, b=2, ..., h=8
        int col = colChar - 'a' + 1;
        // Convert row character to integer
        int row = rowChar - '0';

        // The sum parity decides the color
        int sum = col + row;

        if (sum % 2 == 0) {
            return "Black";
        } else {
            return "White";
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String s = scanner.nextLine().trim();
            System.out.println(determineColor(s));
        }
    }
}
```
