<!-- markdownlint-disable MD013 MD033 MD041 -->
<div align="center">

<a href="../README.md">
  <img src="../assets/day-07.svg" alt="UNSTOP 100 - Day 07 Dashboard" width="100%" />
</a>

<br /><br />

<p>
  <a href="../Day-06/README.md"><img src="https://img.shields.io/badge/Prev-Day_06-64748B?style=flat-square&labelColor=0F172A" alt="Previous Day 06" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="https://unstop.com/practice/100-days-of-code"><img src="https://img.shields.io/badge/Track-100_Day_Sprint-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Sprint" /></a>
  <img src="https://img.shields.io/badge/Status-1_%2F_4_Solved-38BDF8?style=flat-square&labelColor=0F172A" alt="1 of 4 Solved" />
</p>

</div>

> [!NOTE]
> **Day 07 Focus:** Sliding-window queue tracking, array greedy partitioning, string indexing, and matrix/center problems (`Array`, `Strings`, `Sorting`).

---

## 🧩 Day 07 Problems

| # | Problem | Topics | Difficulty | Time | Space | Solution | Notes |
| :---: | :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| **24** | [**Recent Submissions**](https://unstop.com/code/challenge-assessment/250231?moduleId=411) | `Array` `Binary Search` `Queue` `Hash Map` `Hashing` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(N)` | `O(N)` | [`Java`](./024-recent-submissions/024-recent-submissions.java) | [`Notes`](./024-recent-submissions/README.md) |
| **25** | *Reena and Fruits* | `Array` `Sorting` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `—` | `—` | `Pending` | `—` |
| **26** | *Kth Character* | `Strings` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `—` | `—` | `Pending` | `—` |
| **27** | *At the center* | `Array` `Sorting` | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) | `—` | `—` | `Pending` | `—` |

---

## 💡 Quick Intuition Previews

<details open>
<summary><strong>24. Recent Submissions</strong> — Monotonic sliding window for active timestamps</summary>

- Maintain window bounds `left .. right` over strictly increasing timestamps `arr[]`.
- While `arr[right] - arr[left] >= 5000`, advance `left++` to expire older submissions, then track `Math.max(maxQueueSize, right - left + 1)`.
- Full breakdown: [`024-recent-submissions/README.md`](./024-recent-submissions/README.md) · [`024-recent-submissions.java`](./024-recent-submissions/024-recent-submissions.java)

</details>

---

<div align="center">

[← Previous: Day 06](../Day-06/README.md) &nbsp;•&nbsp; [Root Dashboard](../README.md)

</div>
