<!-- markdownlint-disable MD013 MD033 MD041 -->
# 17. Chocolate Store

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 05 • Problem 02

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_05-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 05 Dashboard" /></a>
  <a href="./017-chocolate-store.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/307596?moduleId=409"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Chocolate Store](https://unstop.com/code/challenge-assessment/307596?moduleId=409) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `String`, `Array` |
| **Companies** | Salesforce, Intuit, Capgemini, Walmart |
| **Submission** | ✅ Accepted (`12 / 12` test cases passed) |
| **Complexity** | Time: `O(Q · L)` • Space: `O(Q · L)` |
| **Solution File** | [`017-chocolate-store.java`](./017-chocolate-store.java) |

---

## 🧩 Problem Summary

A chocolate shop initially has `0` chocolates and handles `Q` queries of two types:

- **Query `1 Y X`:** The owner adds `X` chocolates of type `Y` to stock.
- **Query `2 Y X`:** A customer wants to buy `X` chocolates of type `Y`. Output `X` if at least `X` chocolates of type `Y` are available; otherwise output the maximum number currently in stock, and decrease the store's stock accordingly.

### Input & Output Format

- **Input:** First line contains integer `Q` (number of queries). Each of the next `Q` lines describes a query (`1 chocolate quantity` or `2 chocolate quantity`).
- **Output:** For every Type `2` query, print on a new line the number of chocolates actually sold.

### Examples

- **Input:** `2` / `1 Bubaloo 5` / `2 Bubaloo 2` → **Output:** `2` *(Stock has `5`; sells `2`)*
- **Input:** `4` / `1 Tofee 4` / `1 Chupachoop 2` / `2 Tofee 3` / `2 Tofee 2` → **Output:** `3` / `1` *(`3` sold leaves `1` `Tofee`, so the second request sells only `1`)*

### Constraints

- $2 \le Q \le 5 \times 10^5$

---

## 💡 Intuition & Approach

1. Maintain an inventory dictionary `Map<String, Long> stock = new HashMap<>()` mapping each chocolate type to its remaining count (`long` avoids 32-bit overflow across large cumulative restocks).
2. For Type `1`, add `quantity` via `stock.getOrDefault(chocolate, 0L) + quantity`.
3. For Type `2`, look up `available = stock.getOrDefault(chocolate, 0L)`, compute `sold = Math.min(available, quantity)`, store `available - sold` back in `stock`, and append `sold` into a `StringBuilder`.
4. Flush all answers once at the end with `System.out.print(output.toString())` to stay fast within $5 \times 10^5$ queries.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(Q · L)` amortized — Each of the `Q` queries performs `O(L)` string hashing/lookup (where `L` is the chocolate name length, effectively `O(1)` per query for short names).
- **Auxiliary Space:** `O(Q · L)` worst case — Stores up to `U <= Q` distinct chocolate names and buffered output lines.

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

            int q = Integer.parseInt(firstLine.trim());

            // Stores chocolate type -> available quantity
            Map<String, Long> stock = new HashMap<>();
            StringBuilder output = new StringBuilder();

            for (int i = 0; i < q; i++) {
                String line = br.readLine();
                while (line != null && line.trim().isEmpty()) {
                    line = br.readLine();
                }
                if (line == null) break;

                StringTokenizer st = new StringTokenizer(line);
                int type = Integer.parseInt(st.nextToken());
                String chocolate = st.nextToken();
                long quantity = Long.parseLong(st.nextToken());

                if (type == 1) {
                    // Add chocolate to stock
                    stock.put(chocolate, stock.getOrDefault(chocolate, 0L) + quantity);
                } else if (type == 2) {
                    // Sell chocolate to customer
                    long available = stock.getOrDefault(chocolate, 0L);
                    long sold = Math.min(available, quantity);

                    output.append(sold).append("\n");
                    stock.put(chocolate, available - sold);
                }
            }

            System.out.print(output.toString());
        }
    }
}
```
