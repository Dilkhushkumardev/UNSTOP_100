<!-- markdownlint-disable MD013 MD033 MD041 -->
<div align="center">

<a href="../README.md">
  <img src="../assets/day-02.svg" alt="UNSTOP 100 - Day 02 Dashboard" width="100%" />
</a>

<br /><br />

<p>
  <a href="../Day-01/README.md"><img src="https://img.shields.io/badge/Prev-Day_01-64748B?style=flat-square&labelColor=0F172A" alt="Previous Day 01" /></a>
  <a href="../README.md"><img src="https://img.shields.io/badge/Home-UNSTOP__100-2563EB?style=flat-square&labelColor=0F172A" alt="Home" /></a>
  <a href="../Day-03/README.md"><img src="https://img.shields.io/badge/Next-Day_03-38BDF8?style=flat-square&labelColor=0F172A" alt="Next Day 03" /></a>
  <img src="https://img.shields.io/badge/Status-4_%2F_4_Solved-22C55E?style=flat-square&labelColor=0F172A" alt="4 of 4 Solved" />
</p>

</div>

> [!NOTE]
> **Day 02 Focus:** Prefix sums with `HashMap` partition counting, string segment parity validation, running altitude prefix max, and a monotonic/running-sum stack (`Medium`).

---

## 🧩 Day 02 Problems

| # | Problem | Topics | Difficulty | Time | Space | Solution | Notes |
| :---: | :--- | :--- | :---: | :---: | :---: | :---: | :---: |
| **04** | [**Pair of Subarrays**](https://unstop.com/code/challenge-assessment/305915?moduleId=406) | `Hashing` `Brute Force` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(N²)` | `O(N²)` | [`Java`](./004-pair-of-subarrays/004-pair-of-subarrays.java) | [`Notes`](./004-pair-of-subarrays/README.md) |
| **05** | [**Poster Printer**](https://unstop.com/code/challenge-assessment/301659?moduleId=406) | `Strings` `Counting` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(N)` | `O(1)` | [`Java`](./005-poster-printer/005-poster-printer.java) | [`Notes`](./005-poster-printer/README.md) |
| **06** | [**City Biker**](https://unstop.com/code/challenge-assessment/250431?moduleId=406) | `Prefix Sum` `Array` | ![Easy](https://img.shields.io/badge/Easy-16A34A?style=flat-square) | `O(n)` | `O(1)` | [`Java`](./006-city-biker/006-city-biker.java) | [`Notes`](./006-city-biker/README.md) |
| **07** | [**Good Sum**](https://unstop.com/code/challenge-assessment/302515?moduleId=406) | `Stack` `Array` | ![Medium](https://img.shields.io/badge/Medium-D97706?style=flat-square) | `O(N)` | `O(N)` | [`Java`](./007-good-sum/007-good-sum.java) | [`Notes`](./007-good-sum/README.md) |

---

## 💡 Quick Intuition Previews

<details open>
<summary><strong>04. Pair of Subarrays</strong> — Split-index prefix sums with a frequency map</summary>

- Iterate split boundary `i` from `1..n`; insert all left subarray sums ending at `i - 1` into a `HashMap`, then query all right subarray sums starting at `i`.
- Every non-overlapping equal-sum pair `(L1..R1, L2..R2)` is counted once at `i = L2`.
- Full breakdown: [`004-pair-of-subarrays/README.md`](./004-pair-of-subarrays/README.md) · [`004-pair-of-subarrays.java`](./004-pair-of-subarrays/004-pair-of-subarrays.java)

</details>

<details>
<summary><strong>05. Poster Printer</strong> — Split on <code>'W'</code> and verify both <code>'R'</code> &amp; <code>'B'</code> exist</summary>

- Every non-`'W'` contiguous segment must contain at least one `'R'` and one `'B'` (since stamps are `"RB"` and `"BR"`).
- Any segment with only `'R'`s or only `'B'`s makes the target impossible.
- Full breakdown: [`005-poster-printer/README.md`](./005-poster-printer/README.md) · [`005-poster-printer.java`](./005-poster-printer/005-poster-printer.java)

</details>

<details>
<summary><strong>06. City Biker</strong> — Running altitude prefix maximum</summary>

- Start at `altitude = 0` and `highest = 0` (point `0` counts).
- Accumulate `gain[i]` left to right and update `highest = Math.max(highest, altitude)`.
- Full breakdown: [`006-city-biker/README.md`](./006-city-biker/README.md) · [`006-city-biker.java`](./006-city-biker/006-city-biker.java)

</details>

<details>
<summary><strong>07. Good Sum</strong> — Primitive array stack with running total</summary>

- Maintain the modified array on an `int[] stack` with running `long total`.
- When `x < 0`, pop elements while `top > 0 && removed < -x`, subtract from `total`, and push `-x`.
- Full breakdown: [`007-good-sum/README.md`](./007-good-sum/README.md) · [`007-good-sum.java`](./007-good-sum/007-good-sum.java)

</details>

---

<div align="center">

[← Previous: Day 01](../Day-01/README.md) &nbsp;•&nbsp; [Root Dashboard](../README.md) &nbsp;•&nbsp; [Next: Day 03 →](../Day-03/README.md)

</div>
