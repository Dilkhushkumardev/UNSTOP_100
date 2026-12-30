<!-- markdownlint-disable MD013 MD033 MD041 -->
# 18. Basic Encoding

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 05 • Problem 03

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_05-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 05 Dashboard" /></a>
  <a href="./018-basic-encoding.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250902?moduleId=409"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Basic Encoding](https://unstop.com/code/challenge-assessment/250902?moduleId=409) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Hash Map`, `Math`, `Array`, `AD HOC` |
| **Companies** | Citrix, Zenefits, Arcesium, Codenation, Tech Mahindra |
| **Submission** | ✅ Accepted (`12 / 12` test cases passed) |
| **Complexity** | Time: `O(Q + M)` • Space: `O(M)` |
| **Solution File** | [`018-basic-encoding.java`](./018-basic-encoding.java) |

---

## 🧩 Problem Summary

You are given `Q` queries of the form `(A, B)`, meaning number `B` occurs `A` additional times. Among all numbers appearing at least once, compute the **absolute difference** between a number with the **highest total frequency** and a number with the **lowest total frequency**.

- If multiple numbers tie for the **lowest frequency**, pick the **smallest number**.
- If multiple numbers tie for the **highest frequency**, pick the **largest number**.
- If all occurring numbers share the same frequency (or only one number exists), output `0`.

### Input & Output Format

- **Input:** First line contains integer `Q` (number of queries). Each of the next `Q` lines contains two space-separated integers `A` and `B`.
- **Output:** Print a single integer — the absolute difference `|largestForMaxFreq - smallestForMinFreq|` (or `0` when all frequencies match).

### Examples

- **Input:** `1` / `2 1` → **Output:** `0` *(Only number `1` occurs, so the difference is `0`)*
- **Input:** `4` / `1 2` / `1 3` / `2 5` / `4 4` → **Output:** `2` *(`2` and `3` tie at lowest frequency `1` → pick smallest `2`; highest frequency `4` → pick `4`; `|4 - 2| = 2`)*

### Constraints

- $1 \le Q \le 10^5$
- $1 \le A, B \le 10^5$

---

## 💡 Intuition & Approach

1. Because multiple queries can reference the same value $B$ up to $Q \le 10^5$ times with count $A \le 10^5$, a number's total frequency can reach $10^{10}$ (exceeding 32-bit `int`). Store counts in `long[] freq = new long[100001]`.
2. **Accumulate:** For each query `(a, b)`, update `freq[b] += a`.
3. **Pass 1 (Min/Max Frequency):** Scan `b = 1..100000` over entries with `freq[b] > 0` to determine `minFreq` and `maxFreq`. If `minFreq == Long.MAX_VALUE || minFreq == maxFreq`, immediately print `0`.
4. **Pass 2 (Tie-Breaking):** Scan `b = 1..100000` to find `smallestForMinFreq = Math.min(..., b)` where `freq[b] == minFreq`, and `largestForMaxFreq = Math.max(..., b)` where `freq[b] == maxFreq`, then print `Math.abs(largestForMaxFreq - smallestForMinFreq)`.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(Q + M)` — Reads `Q` queries in `O(Q)` and executes two linear scans across bounded value range $M = 100{,}000$.
- **Auxiliary Space:** `O(M)` — Allocates a single fixed `long[100001]` frequency array.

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
            int q = Integer.parseInt(line.trim());

            // B is constrained to <= 10^5; use long because total count A can accumulate up to 10^10
            long[] freq = new long[100001];

            for (int i = 0; i < q; i++) {
                line = br.readLine();
                while (line != null && line.trim().isEmpty()) {
                    line = br.readLine();
                }
                if (line == null) break;

                StringTokenizer st = new StringTokenizer(line);
                int a = Integer.parseInt(st.nextToken()); // Count of occurrences
                int b = Integer.parseInt(st.nextToken()); // The number itself

                freq[b] += a;
            }

            long minFreq = Long.MAX_VALUE;
            long maxFreq = Long.MIN_VALUE;

            // First pass: find the minimum and maximum frequencies among numbers that appear at least once
            for (int b = 1; b <= 100000; b++) {
                if (freq[b] > 0) {
                    minFreq = Math.min(minFreq, freq[b]);
                    maxFreq = Math.max(maxFreq, freq[b]);
                }
            }

            // If all numbers have the same frequency (or no distinct frequencies), difference is 0
            if (minFreq == Long.MAX_VALUE || minFreq == maxFreq) {
                System.out.println(0);
                return;
            }

            int smallestForMinFreq = Integer.MAX_VALUE;
            int largestForMaxFreq = Integer.MIN_VALUE;

            // Second pass: apply tie-breaking rules
            for (int b = 1; b <= 100000; b++) {
                if (freq[b] == minFreq) {
                    smallestForMinFreq = Math.min(smallestForMinFreq, b);
                }
                if (freq[b] == maxFreq) {
                    largestForMaxFreq = Math.max(largestForMaxFreq, b);
                }
            }

            System.out.println(Math.abs(largestForMaxFreq - smallestForMinFreq));
        }
    }
}
```
