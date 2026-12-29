<!-- markdownlint-disable MD013 MD033 MD041 -->
# 02. Exchanging Gifts

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 01 • Problem 02

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_01-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 01 Dashboard" /></a>
  <a href="./002-exchanging-gifts.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/250196?moduleId=372"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [Exchanging Gifts](https://unstop.com/code/challenge-assessment/250196?moduleId=372) |
| **Difficulty** | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) (`100 Points`) |
| **Topics** | `Hash Table`, `Graph`, `Hashing`, `Array` |
| **Companies** | Amazon, jp morgan |
| **Complexity** | Time: `O(n + m)` • Space: `O(n)` |
| **Solution File** | [`002-exchanging-gifts.java`](./002-exchanging-gifts.java) |

---

## 🧩 Problem Summary

The royal family exchanges gifts at Christmas, where the youngest member receives gifts from everyone else but doesn't give any gifts. Given the data for all exchanged gifts among `n` family members, identify the youngest member—or print `-1` if no such member exists.

> A family member does not give more than one gift to the same member.

### Input & Output Format

- **Input:** First line has `n` and `m` (members and gift pairs). Next `m` lines each have `a_i b_i` (`a_i` gave a gift to `b_i`).
- **Output:** Print the youngest member's number, or `-1`.

### Examples

- **Input:** `2 1` / `1 2` → **Output:** `2` *(Member `2` received from `1` and gave none)*
- **Input:** `3 2` / `1 3` / `2 3` → **Output:** `3` *(Member `3` received from `1` and `2` and gave none)*

### Constraints

- $1 \le n \le 10^4$
- $0 \le m \le 10^5$
- $1 \le a_i, b_i \le n$

---

## 💡 Intuition & Approach

1. Model each gift exchange `giver -> receiver` as a directed edge in a graph of `n` nodes (`1..n`).
2. Maintain two arrays of size `n + 1`: `given[i]` (out-degree) and `received[i]` (in-degree).
3. Since no member gives more than one gift to the same person, the youngest member must have `received[i] == n - 1` (received from every other member) and `given[i] == 0` (gave no gifts).
4. Scan `1..n` and return the matching member, or `-1` if none exists.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(n + m)` — One pass over the `m` edges and one pass over `n` members.
- **Auxiliary Space:** `O(n)` — Two integer arrays `given` and `received` of size `n + 1`.

---

## 💻 Java Solution

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] given = new int[n + 1];
        int[] received = new int[n + 1];

        for (int i = 0; i < m; i++) {
            int giver = sc.nextInt();
            int receiver = sc.nextInt();
            given[giver]++;
            received[receiver]++;
        }

        int youngest = -1;
        for (int i = 1; i <= n; i++) {
            if (received[i] == n - 1 && given[i] == 0) {
                youngest = i;
                break;
            }
        }

        System.out.println(youngest);
        sc.close();
    }
}
```
