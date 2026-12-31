<!-- markdownlint-disable MD013 MD033 MD041 -->
<div align="center">

<a href="../README.md">
  <img src="../assets/day-06.svg" alt="UNSTOP 100 - Day 06 Dashboard" width="100%" />
</a>

<br /><br />

<p>
  <a href="../Day-05/README.md"><img src="https://img.shields.io/badge/Prev-Day_05-64748B?style=flat-square&labelColor=0F172A" alt="Previous Day 05" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="https://unstop.com/practice/100-days-of-code"><img src="https://img.shields.io/badge/Track-100_Day_Sprint-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Sprint" /></a>
  <img src="https://img.shields.io/badge/Status-1_%2F_4_Solved-38BDF8?style=flat-square&labelColor=0F172A" alt="1 of 4 Solved" />
</p>

</div>

> [!NOTE]
> **Day 06 Focus:** Running prefix maximums, array transformations, sorting, and greedy interval/selection problems (`Array`, `Sorting`).

---

## 🧩 Day 06 Problems

| # | Problem | Topics | Difficulty | Time | Space | Solution | Notes |
| :---: | :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| **20** | [**Convert it**](https://unstop.com/code/challenge-assessment/306079?moduleId=410) | `Prefix Sum` `Array` `Data structure and algorithm` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(N)` | `O(N)` | [`Java`](./020-convert-it/020-convert-it.java) | [`Notes`](./020-convert-it/README.md) |
| **21** | *Mary and Flowers* | `Array` `Sorting` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `—` | `—` | `Pending` | `—` |
| **22** | *Non-overlapping Intervals* | `Array` `Sorting` | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) | `—` | `—` | `Pending` | `—` |
| **23** | *Beer Purchase* | `Array` `Sorting` | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) | `—` | `—` | `Pending` | `—` |

---

## 💡 Quick Intuition Previews

<details open>
<summary><strong>20. Convert it</strong> — Single-pass running prefix maximum transformation</summary>

- Track `maxSoFar = Math.max(maxSoFar, arr[i])` while scanning left-to-right and update each entry via `arr[i] = arr[i] + maxSoFar`.
- Outputs all transformed integers in a single `O(N)` pass without recomputing prefix maxima per index.
- Full breakdown: [`020-convert-it/README.md`](./020-convert-it/README.md) · [`020-convert-it.java`](./020-convert-it/020-convert-it.java)

</details>

---

<div align="center">

[← Previous: Day 05](../Day-05/README.md) &nbsp;•&nbsp; [Root Dashboard](../README.md)

</div>
