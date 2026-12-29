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
  <img src="https://img.shields.io/badge/Status-1_%2F_4_Solved-38BDF8?style=flat-square&labelColor=0F172A" alt="1 of 4 Solved" />
</p>

</div>

> [!NOTE]
> **Day 04 Focus:** Iterative DFS tree traversal (`ArrayDeque` + bottom-up postorder DP for tree diameter), Ad Hoc string/array manipulation, and mathematical reasoning.

---

## 🧩 Day 04 Problems

| # | Problem | Topics | Difficulty | Time | Space | Solution | Notes |
| :---: | :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| **12** | [**Find a way**](https://unstop.com/code/challenge-assessment/250159?moduleId=408) | `Binary Tree` `DFS` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(n)` | `O(n)` | [`Java`](./012-find-a-way/012-find-a-way.java) | [`Notes`](./012-find-a-way/README.md) |
| **13** | *Reverse from Last Occurrence* | `Strings` `AD HOC` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `—` | `—` | `Pending` | `—` |
| **14** | *Sum of Node’s value of a given range* | `Tree` `BST` | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) | `—` | `—` | `Pending` | `—` |
| **15** | *Triangle Game* | `Mathematics` `AD HOC` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `—` | `—` | `Pending` | `—` |

---

## 💡 Quick Intuition Previews

<details open>
<summary><strong>12. Find a way</strong> — Iterative preorder + reverse bottom-up tree diameter</summary>

- Build a safe iterative preorder order from root `1` using an `ArrayDeque` stack (avoiding recursion stack overflow up to `n = 40,000`).
- Iterate `order` in reverse to compute each node's `lh` and `rh` subtree depths bottom-up, updating `maxDiameter = Math.max(maxDiameter, lh + rh)`.
- Full breakdown: [`012-find-a-way/README.md`](./012-find-a-way/README.md) · [`012-find-a-way.java`](./012-find-a-way/012-find-a-way.java)

</details>

---

<div align="center">

[← Previous: Day 03](../Day-03/README.md) &nbsp;•&nbsp; [Root Dashboard](../README.md)

</div>
