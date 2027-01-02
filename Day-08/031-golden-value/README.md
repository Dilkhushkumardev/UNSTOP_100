<!-- markdownlint-disable MD013 MD033 MD041 -->
# 31. Golden Value

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 08 • Problem 04

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_08-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 08 Dashboard" /></a>
  <a href="./031-golden-value.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/300865?moduleId=412"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Golden Value](https://unstop.com/code/challenge-assessment/300865?moduleId=412) |
| **Difficulty** | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) (`120 Points`) |
| **Topics** | `Subarray`, `Bit Manipulation`, `Recursion`, `Dynamic Programming`, `Array` |
| **Companies** | Amazon, Barclays, Flipkart |
| **Submission** | ✅ Accepted (`12 / 12` test cases passed) |
| **Complexity** | Time: `O(N log V)` • Space: `O(N)` |
| **Solution File** | [`031-golden-value.java`](./031-golden-value.java) |

---

## 🧩 Problem Summary

Given an integer array `Arr` of length `N`, define `SE` as the sum of bitwise XOR values of all **even-length** contiguous subarrays and `SO` as the sum of bitwise XOR values of all **odd-length** contiguous subarrays. Find and print the Golden Value $G = |SE - SO|$.

### Input & Output Format

- **Input:** First line contains integer `N` (array length). Second line contains `N` space-separated integers forming `Arr`.
- **Output:** Print a single integer representing $G = |SE - SO|$.

### Examples

- **Input:** `3` / `1 2 3` → **Output:** `2` *(Odd subarrays `[1], [2], [3], [1,2,3]` give XORs `1, 2, 3, 0` with `SO = 6`; even subarrays `[1,2], [2,3]` give XORs `3, 1` with `SE = 4`; `G = |4 - 6| = 2`)*
- **Input:** `2` / `8 10` → **Output:** `16` *(Odd subarrays `[8], [10]` sum to `SO = 18`; even subarray `[8,10]` has XOR `2` so `SE = 2`; `G = |2 - 18| = 16`)*

### Constraints

- $1 \le N \le 10^6$
- $1 \le \text{Arr}[i] \le 10^6$

---

## 💡 Intuition & Approach

1. Let prefix XOR `P[0] = 0` and `P[i] = Arr[0] ^ ... ^ Arr[i - 1]` for `1 <= i <= N`. Every subarray `Arr[l..r]` has XOR `P[r + 1] ^ P[l]` and length `(r + 1) - l`: it has **even length** iff indices `r + 1` and `l` share the same parity (both even or both odd), and **odd length** iff their parities differ.
2. Track for each bit `b` (`0 .. 62`) the count of `1`s among even prefix indices (`c1E[b]`) and odd prefix indices (`c1O[b]`) using `Long.numberOfTrailingZeros(p)` and `p &= (p - 1)`. Because `P[0] = 0` is at even index `0`, `totalE = n / 2 + 1` and `totalO = (n + 1) / 2`, so zero-bit counts follow directly: `c0E = totalE - c1E[b]` and `c0O = totalO - c1O[b]`.
3. For bit `b`, pairs where endpoint bits differ contribute `1 << b`. Subtracting odd-length contributing pairs from even-length contributing pairs simplifies algebraically to: `(c0E * c1E + c0O * c1O) - (c0E * c1O + c1E * c0O) = (c0E - c0O) * (c1E - c1O)`.
4. Accumulate `BigInteger.valueOf(diff).shiftLeft(b)` across all `63` bits so large 63-bit/multi-trillion sums never overflow, then print `totalDiff.abs()`.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N log V)` — Computes `N` prefix XORs and processes only active set bits via Brian Kernighan's trick (`p &= (p - 1)`), followed by a fixed `63`-bit aggregation pass.
- **Auxiliary Space:** `O(N)` — Stores the `long[N]` input array along with constant `63`-element prefix bit counters (`c1E`, `c1O`) and `BigInteger` accumulator.

---

## 💻 Java Solution

```java
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            String firstLine = br.readLine();
            if (firstLine == null || firstLine.trim().isEmpty()) {
                return;
            }
            StringTokenizer st = new StringTokenizer(firstLine);

            int n = Integer.parseInt(st.nextToken());
            long[] arr = new long[n];

            int idx = 0;
            while (idx < n) {
                String line = br.readLine();
                if (line == null) break;
                st = new StringTokenizer(line);
                while (st.hasMoreTokens() && idx < n) {
                    arr[idx++] = Long.parseLong(st.nextToken());
                }
            }

            int MAX_BITS = 63;
            long[] c1E = new long[MAX_BITS];
            long[] c1O = new long[MAX_BITS];

            // Prefix indices are 0..N (total N+1 indices)
            // Index 0 is even and P[0] = 0 (has no set bits)
            long totalE = n / 2 + 1;
            long totalO = (n + 1) / 2;

            long pref = 0;
            for (int i = 1; i <= n; i++) {
                pref ^= arr[i - 1];

                long p = pref;
                if (i % 2 == 0) { // Even index
                    while (p != 0) {
                        int b = Long.numberOfTrailingZeros(p);
                        c1E[b]++;
                        p &= (p - 1); // Clear lowest set bit
                    }
                } else { // Odd index
                    while (p != 0) {
                        int b = Long.numberOfTrailingZeros(p);
                        c1O[b]++;
                        p &= (p - 1);
                    }
                }
            }

            BigInteger totalDiff = BigInteger.ZERO;

            for (int b = 0; b < MAX_BITS; b++) {
                long c0E = totalE - c1E[b];
                long c0O = totalO - c1O[b];

                // Difference in counts for bit b:
                // (c0E * c1E + c0O * c1O) - (c0E * c1O + c1E * c0O)
                long diff = (c0E - c0O) * (c1E[b] - c1O[b]);

                if (diff != 0) {
                    BigInteger bitContribution = BigInteger.valueOf(diff).shiftLeft(b);
                    totalDiff = totalDiff.add(bitContribution);
                }
            }

            System.out.println(totalDiff.abs());
        }
    }
}
```
