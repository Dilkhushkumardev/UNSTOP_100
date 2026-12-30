<!-- markdownlint-disable MD013 MD033 MD041 -->
<div align="center">

<a href="../README.md">
  <img src="../assets/day-04.svg" alt="UNSTOP 100 - Day 04 Dashboard" width="100%" />
</a>

<br /><br />

<p>
  <a href="../Day-03/README.md"><img src="https://img.shields.io/badge/Prev-Day_03-64748B?style=flat-square&labelColor=0F172A" alt="Previous Day 03" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="https://unstop.com/practice/100-days-of-code"><img src="https://img.shields.io/badge/Track-100_Day_Sprint-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Sprint" /></a>
  <img src="https://img.shields.io/badge/Status-4_%2F_4_Solved-22C55E?style=flat-square&labelColor=0F172A" alt="4 of 4 Solved" />
</p>

</div>

> [!NOTE]
> **Day 04 Focus:** Iterative DFS tree traversal (`ArrayDeque` + bottom-up postorder DP), suffix string reversal, inclusive BST range summation, and binomial combinatorics.

---

## 🧩 Day 04 Problems

| # | Problem | Topics | Difficulty | Time | Space | Solution | Notes |
| :---: | :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| **12** | [**Find a way**](https://unstop.com/code/challenge-assessment/250159?moduleId=408) | `Binary Tree` `DFS` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(n)` | `O(n)` | [`Java`](./012-find-a-way/012-find-a-way.java) | [`Notes`](./012-find-a-way/README.md) |
| **13** | [**Reverse from Last Occurrence**](https://unstop.com/code/challenge-assessment/250903?moduleId=408) | `Two Pointers` `Strings` `AD HOC` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(n)` | `O(n)` | [`Java`](./013-reverse-from-last-occurrence/013-reverse-from-last-occurrence.java) | [`Notes`](./013-reverse-from-last-occurrence/README.md) |
| **14** | [**Sum of Node’s value of a given range**](https://unstop.com/code/challenge-assessment/250874?moduleId=408) | `Tree` `BST` | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) | `O(n)` | `O(n)` | [`Java`](./014-sum-of-nodes-value-of-a-given-range/014-sum-of-nodes-value-of-a-given-range.java) | [`Notes`](./014-sum-of-nodes-value-of-a-given-range/README.md) |
| **15** | [**Triangle Game**](https://unstop.com/code/challenge-assessment/250178?moduleId=408) | `Mathematics` `Combinatorics` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(N)` | `O(N)` | [`Java`](./015-triangle-game/015-triangle-game.java) | [`Notes`](./015-triangle-game/README.md) |

---

## 💡 Quick Intuition Previews

<details>
<summary><strong>12. Find a way</strong> — Iterative preorder + reverse bottom-up tree diameter</summary>

- Build a safe iterative preorder order from root `1` using an `ArrayDeque` stack (avoiding recursion stack overflow up to `n = 40,000`).
- Iterate `order` in reverse to compute each node's `lh` and `rh` subtree depths bottom-up, updating `maxDiameter = Math.max(maxDiameter, lh + rh)`.
- Full breakdown: [`012-find-a-way/README.md`](./012-find-a-way/README.md) · [`012-find-a-way.java`](./012-find-a-way/012-find-a-way.java)

</details>

<details>
<summary><strong>13. Reverse from Last Occurrence</strong> — Suffix reversal using <code>lastIndexOf</code></summary>

- Find the rightmost index `lastIdx = s.lastIndexOf(ch)`.
- Print `s` unchanged if `lastIdx == -1`; otherwise keep `s.substring(0, lastIdx)` and reverse `s.substring(lastIdx)` with `StringBuilder.reverse()`.
- Full breakdown: [`013-reverse-from-last-occurrence/README.md`](./013-reverse-from-last-occurrence/README.md) · [`013-reverse-from-last-occurrence.java`](./013-reverse-from-last-occurrence/013-reverse-from-last-occurrence.java)

</details>

<details>
<summary><strong>14. Sum of Node’s value of a given range</strong> — Single-pass inclusive range sum</summary>

- Scan all `n` serialized BST entries (placeholder `0` values fall outside `start >= 1`) and sum every entry satisfying `val >= start && val <= end`.
- Accumulate into a `long` total so large sums stay overflow-safe.
- Full breakdown: [`014-sum-of-nodes-value-of-a-given-range/README.md`](./014-sum-of-nodes-value-of-a-given-range/README.md) · [`014-sum-of-nodes-value-of-a-given-range.java`](./014-sum-of-nodes-value-of-a-given-range/014-sum-of-nodes-value-of-a-given-range.java)

</details>

<details open>
<summary><strong>15. Triangle Game</strong> — Linear-time Pascal’s Triangle row via binomial recurrence</summary>

- Compute each binomial term on row `n` sequentially via `val = val * (n - k + 1) / k` in a `long` variable to avoid intermediate overflow up to `N = 33`.
- Append space-separated terms directly into a `StringBuilder` without building an `O(N²)` matrix.
- Full breakdown: [`015-triangle-game/README.md`](./015-triangle-game/README.md) · [`015-triangle-game.java`](./015-triangle-game/015-triangle-game.java)

</details>

---

<div align="center">

[← Previous: Day 03](../Day-03/README.md) &nbsp;•&nbsp; [Root Dashboard](../README.md) &nbsp;•&nbsp; [Next: Day 05 →](../Day-05/README.md)

</div>
