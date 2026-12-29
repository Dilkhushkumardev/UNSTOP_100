<!-- markdownlint-disable MD013 MD033 MD041 -->
# 10. Consistent Car Models

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 03 • Problem 03

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_03-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 03 Dashboard" /></a>
  <a href="./010-consistent-car-models.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250500?moduleId=407"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Consistent Car Models](https://unstop.com/code/challenge-assessment/250500?moduleId=407) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Hash Table`, `Ordered Set`, `Bit Manipulation`, `String`, `Array` |
| **Companies** | Cisco, Square, Accolite, Nagarro |
| **Complexity** | Time: `O(c + n · L)` • Space: `O(1)` |
| **Solution File** | [`010-consistent-car-models.java`](./010-consistent-car-models.java) |

---

## 🧩 Problem Summary

You are given a string `components` containing distinct allowed component characters and a collection of `n` car model strings (`models`). A model is **consistent** if every character appearing in that model is present in `components`. Count how many models are consistent.

### Input & Output Format

- **Input:** First line has string `components`; second line has integer `n`; third line has `n` space-separated strings (`models`).
- **Output:** Print the total count of consistent car models.

### Examples

- **Input:** `emta` / `6` / `etmb e et eam mtb akm` → **Output:** `3` *(Consistent: `e`, `et`, `eam`)*
- **Input:** `tam` / `5` / `maaat mttt mmaaa maka mbta` → **Output:** `3` *(Consistent: `maaat`, `mttt`, `mmaaa`)*

### Constraints

- $1 \le n \le 10^4$
- $1 \le \text{components.length} \le 26$ (all characters distinct)
- $1 \le \text{models}[i].\text{length} \le 100$

---

## 💡 Intuition & Approach

1. Build a fixed-size `boolean[256] allowed` lookup table and mark `allowed[ch] = true` for every character in `components` for `O(1)` membership queries without hashing overhead.
2. For each of the `n` models, check characters left to right; break early as soon as any character has `!allowed[ch]`.
3. Increment `consistentCount` whenever all characters pass the lookup check.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(c + n · L)` — `O(c)` to mark `components` of length `c`, plus `O(n · L)` across `n` models of max length `L`.
- **Auxiliary Space:** `O(1)` — Constant-size `boolean[256]` array regardless of input size.

---

## 💻 Java Solution

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNext()) return;
            String components = sc.next();

            // Mark allowed components
            boolean[] allowed = new boolean[256];
            for (int i = 0; i < components.length(); i++) {
                allowed[components.charAt(i)] = true;
            }

            int n = sc.nextInt();
            int consistentCount = 0;

            for (int i = 0; i < n; i++) {
                String model = sc.next();
                boolean isConsistent = true;

                for (int j = 0; j < model.length(); j++) {
                    if (!allowed[model.charAt(j)]) {
                        isConsistent = false;
                        break;
                    }
                }

                if (isConsistent) {
                    consistentCount++;
                }
            }

            System.out.println(consistentCount);
        }
    }
}
```
