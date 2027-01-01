<!-- markdownlint-disable MD013 MD033 MD041 -->
# 27. At the center

> **Unstop 100-Day Coding Sprint (`#100DaysOfCode`)** • Day 07 • Problem 04

<p>
  <a href="../../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Day_07-Dashboard-38BDF8?style=flat-square&labelColor=0F172A" alt="Day 07 Dashboard" /></a>
  <a href="./027-at-the-center.java"><img src="https://img.shields.io/badge/Java_21-Solution-22C55E?style=flat-square&labelColor=0F172A" alt="Java Solution" /></a>
  <a href="https://unstop.com/code/challenge-assessment/295026?moduleId=411"><img src="https://img.shields.io/badge/Unstop-Problem_Page-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Problem" /></a>
</p>

| Metric | Details |
| :--- | :--- |
| **Problem** | [At the center](https://unstop.com/code/challenge-assessment/295026?moduleId=411) |
| **Difficulty** | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) (`120 Points`) |
| **Topics** | `Array`, `Sorting` |
| **Companies** | Accolite, Meesho |
| **Submission** | ✅ Accepted (`12 / 12` test cases passed) |
| **Complexity** | Time: `O(N log N)` • Space: `O(N)` |
| **Solution File** | [`027-at-the-center.java`](./027-at-the-center.java) |

---

## 🧩 Problem Summary

Alice is playing a game where she stands at the origin point `(0, 0)` on a 2D plane and wants to distribute `K` books to the `K` people closest to her (one book each). Given `N` people located at specific integer coordinates `(x, y)`, identify and output the coordinates of the `K` people nearest to Alice.

### Input & Output Format

- **Input:** First line contains integer `N` (number of people). Next `N` lines each contain two space-separated integers `x` and `y` representing a person's coordinates. Final line contains integer `K` (number of closest people).
- **Output:** Print the coordinates `(x y)` of the `K` people closest to Alice, one per line.

### Examples

- **Input:** `2` / `1 3` / `-1 1` / `1` → **Output:** `-1 1` *(Squared distances from `(0, 0)` are `1^2 + 3^2 = 10` and `(-1)^2 + 1^2 = 2`, so `-1 1` is closest)*
- **Input:** `3` / `1 1` / `2 2` / `3 3` / `1` → **Output:** `1 1` *(Squared distances are `2`, `8`, and `18`; for `K = 1`, `1 1` is nearest to the origin)*

### Constraints

- $0 \le K \le N \le 10^2$
- $-10^4 \le x, y \le 10^4$

---

## 💡 Intuition & Approach

1. The Euclidean distance between `(x, y)` and the origin `(0, 0)` is `sqrt(x^2 + y^2)`. Because square root is strictly increasing for non-negative values, sorting by **squared distance** `distSq = x^2 + y^2` yields the exact same ordering without floating-point overhead.
2. Cast to `long` when evaluating `(long) x * x + (long) y * y` inside `Person` so squared coordinates never overflow 32-bit `int` under larger bounds.
3. Wrap each point in `Person implements Comparable<Person>` comparing `Long.compare(this.distSq, other.distSq)`, sort all `N` people using `Arrays.sort(people)`, and append the first `K` coordinates to a `StringBuilder`.

---

## ⏱️ Complexity Analysis

- **Time Complexity:** `O(N log N)` — Sorting `N` `Person` entries via `Arrays.sort(people)` dominates runtime; reading `N` pairs and printing `K` coordinates each run in `O(N)` and `O(K)`.
- **Auxiliary Space:** `O(N)` — Stores the `Person[N]` coordinate/distance array plus sorting overhead.

---

## 💻 Java Solution

```java
import java.util.Arrays;
import java.util.Scanner;

class Main {
    static class Person implements Comparable<Person> {
        int x, y;
        long distSq;

        Person(int x, int y) {
            this.x = x;
            this.y = y;
            this.distSq = (long) x * x + (long) y * y;
        }

        @Override
        public int compareTo(Person other) {
            return Long.compare(this.distSq, other.distSq);
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNextInt()) return;
            int n = sc.nextInt();

            Person[] people = new Person[n];
            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                int y = sc.nextInt();
                people[i] = new Person(x, y);
            }

            if (!sc.hasNextInt()) return;
            int k = sc.nextInt();

            // Sort by squared distance from origin in ascending order
            Arrays.sort(people);

            // Output the K closest people
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < k && i < n; i++) {
                sb.append(people[i].x).append(" ").append(people[i].y).append("\n");
            }

            System.out.print(sb.toString());
        }
    }
}
```
