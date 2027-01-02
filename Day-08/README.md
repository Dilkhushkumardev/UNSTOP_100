<!-- markdownlint-disable MD013 MD033 MD041 -->
<div align="center">

<a href="../README.md">
  <img src="../assets/day-08.svg" alt="UNSTOP 100 - Day 08 Dashboard" width="100%" />
</a>

<br /><br />

<p>
  <a href="../Day-07/README.md"><img src="https://img.shields.io/badge/Prev-Day_07-64748B?style=flat-square&labelColor=0F172A" alt="Previous Day 07" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="https://unstop.com/practice/100-days-of-code"><img src="https://img.shields.io/badge/Track-100_Day_Sprint-818CF8?style=flat-square&labelColor=0F172A" alt="Unstop Sprint" /></a>
  <img src="https://img.shields.io/badge/Status-4_%2F_4_Solved-22C55E?style=flat-square&labelColor=0F172A" alt="4 of 4 Solved" />
</p>

</div>

> [!NOTE]
> **Day 08 Focus:** Bit-position cycle counting, first peak `class_id` lookup, balanced BST construction, and prefix-XOR parity aggregation (`Bit-Manipulation`, `Binary Search`, `Tree`, `Array`).

---

## 🧩 Day 08 Problems

| # | Problem | Topics | Difficulty | Time | Space | Solution | Notes |
| :---: | :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| **28** | [**Count set bits**](https://unstop.com/code/challenge-assessment/250206?moduleId=412) | `Math` `Bit-Manipulation` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(log N)` | `O(1)` | [`Java`](./028-count-set-bits/028-count-set-bits.java) | [`Notes`](./028-count-set-bits/README.md) |
| **29** | [**Find Class_id**](https://unstop.com/code/challenge-assessment/261859?moduleId=412) | `Binary Search` `Array` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(N)` | `O(N)` | [`Java`](./029-find-class-id/029-find-class-id.java) | [`Notes`](./029-find-class-id/README.md) |
| **30** | [**Rahul and Tree**](https://unstop.com/code/challenge-assessment/250181?moduleId=412) | `Tree` `BST` `Sorting` `Recursion` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(N log N)` | `O(N)` | [`Java`](./030-rahul-and-tree/030-rahul-and-tree.java) | [`Notes`](./030-rahul-and-tree/README.md) |
| **31** | [**Golden Value**](https://unstop.com/code/challenge-assessment/300865?moduleId=412) | `Subarray` `Bit Manipulation` `DP` `Array` | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) | `O(N log V)` | `O(N)` | [`Java`](./031-golden-value/031-golden-value.java) | [`Notes`](./031-golden-value/README.md) |

---

## 💡 Quick Intuition Previews

<details>
<summary><strong>28. Count set bits</strong> — Bit-position cycle counting in <code>O(log N)</code></summary>

- Count total set bits from `0` to `n` one bit position `factor = 2^i` at a time using repeating cycles of size `cycleLength = 2 * factor`.
- Add `fullCycles * factor` plus any remainder above `factor` (`Math.max(0, remainder - factor)`), doubling `factor` while `factor <= n`.
- Full breakdown: [`028-count-set-bits/README.md`](./028-count-set-bits/README.md) · [`028-count-set-bits.java`](./028-count-set-bits/028-count-set-bits.java)

</details>

<details>
<summary><strong>29. Find Class_id</strong> — First local peak index scan in <code>O(N)</code></summary>

- Scan left to right (`i = 0 .. n - 1`) to return the very first `class_id` whose student count is `>=` both adjacent neighbors (handling boundaries and equal adjacent plateaus without skipping earlier valid indices).
- Evaluate short-circuit conditions `(i == 0 || arr[i] >= arr[i - 1])` and `(i == n - 1 || arr[i] >= arr[i + 1])`.
- Full breakdown: [`029-find-class-id/README.md`](./029-find-class-id/README.md) · [`029-find-class-id.java`](./029-find-class-id/029-find-class-id.java)

</details>

<details>
<summary><strong>30. Rahul and Tree</strong> — Balanced BST construction &amp; pre-order output in <code>O(N log N)</code></summary>

- Sort `arr` in ascending order and recursively select `mid = low + (high - low + 1) / 2` (upper middle on even-length ranges) to build left/right subtrees whose depths differ by at most `1`.
- Print pre-order links (`left <- val -> right`) substituting `"."` whenever a child node is `null`.
- Full breakdown: [`030-rahul-and-tree/README.md`](./030-rahul-and-tree/README.md) · [`030-rahul-and-tree.java`](./030-rahul-and-tree/030-rahul-and-tree.java)

</details>

<details open>
<summary><strong>31. Golden Value</strong> — Parity-split prefix XOR bit contribution in <code>O(N log V)</code></summary>

- Split prefix XOR counts `P[0..N]` into even (`0, 2, ...`) and odd (`1, 3, ...`) indices so any bit `b`'s even-vs-odd subarray difference simplifies directly to `(c0E - c0O) * (c1E - c1O)`.
- Accumulate signed bit contributions `BigInteger.valueOf(diff).shiftLeft(b)` across all `63` bits using Brian Kernighan's trick (`p &= (p - 1)`), preventing overflow on huge arrays before printing `totalDiff.abs()`.
- Full breakdown: [`031-golden-value/README.md`](./031-golden-value/README.md) · [`031-golden-value.java`](./031-golden-value/031-golden-value.java)

</details>

---

<div align="center">

[← Previous: Day 07](../Day-07/README.md) &nbsp;•&nbsp; [Root Dashboard](../README.md)

</div>
